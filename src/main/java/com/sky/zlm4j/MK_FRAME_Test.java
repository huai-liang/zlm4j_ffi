package com.sky.zlm4j;

import com.sky.zlm4j.callback.IMKStreamChangeCallBack;
import com.sky.zlm4j.structure.*;

import java.io.FileInputStream;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.ArrayList;
import java.util.List;

import static com.sky.zlm4j.Util.ZLM_API.*;

public class MK_FRAME_Test {

    private static final String H264_FILE = "C:\\Users\\sky\\Desktop\\zlm4j\\src\\main\\java\\com\\sky\\zlm4j\\test.h264";

    public static void main(String[] args) throws Exception {

        // 1. 解析文件，获取所有 NAL 单元
        List<byte[]> nalUnits = parseH264File(H264_FILE);
        System.out.println("共解析到 " + nalUnits.size() + " 个 NAL 单元");

        if (nalUnits.isEmpty()) {
            System.err.println("文件中没有找到有效的 NAL 单元");
            return;
        }

        // 2. 提取 SPS、PPS 和 IDR 帧信息
        byte[] sps = null;
        byte[] pps = null;
        int idrCount = 0;
        for (byte[] nal : nalUnits) {
            if (nal.length < 5) continue;
            int nalType = nal[4] & 0x1F;
            if (nalType == 7) { // SPS
                sps = nal;
                System.out.println("找到 SPS，长度: " + sps.length);
            } else if (nalType == 8) { // PPS
                pps = nal;
                System.out.println("找到 PPS，长度: " + pps.length);
            } else if (nalType == 5) { // IDR 关键帧
                idrCount++;
            }
        }

        System.out.println("关键帧(IDR)数量: " + idrCount);

        if (sps == null || pps == null) {
            System.err.println("警告: 缺少 SPS 或 PPS，可能无法正常解码");
        }

        // 3. 初始化服务器
        MK_CONFIG.mk_env_init(8, 1, 1, null, 0, 0, null, 0, null, null);

        // 4. 启动服务器
        MK_INI mkIni = MK_INI.mk_ini_default();
        mkIni.mk_ini_set_option("general.mediaServerId", "JMediaServer");
        mkIni.mk_ini_set_option_int("protocol.auto_close", 0);
        mkIni.mk_ini_set_option_int("general.streamNoneReaderDelayMS", 30000);
        mkIni.mk_ini_set_option_int("general.log_level", 0);

        mkIni.mk_ini_set_option_int("protocol.enable_rtmp", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_rtsp", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_hls", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_mp4", 0);

        MK_EVENTS mkEvents = new MK_EVENTS();
        mkEvents.on_mk_media_changed = IMKStreamChangeCallBack.of((regist, mkMediaSource) -> {
            System.out.println("状态: " + (regist == 1 ? "注册" : "注销") +
                    ", schema: " + mkMediaSource.mk_media_source_get_schema());
        });

        mkEvents.mk_events_listen();

        mk_http_server_start(7788, false);
        mk_rtsp_server_start(554, false);
        mk_rtmp_server_start(1935, false);
        mk_rtc_server_start(8000);
        System.out.println("\n✅ 服务器启动完成");

        // 5. 创建媒体流
        MK_INI option = MK_INI.mk_ini_create();
        option.mk_ini_set_option_int("enable_audio", 0);
        option.mk_ini_set_option_int("enable_rtmp", 1);
        option.mk_ini_set_option_int("enable_rtsp", 1);
        option.mk_ini_set_option_int("enable_hls", 1);
        option.mk_ini_set_option_int("auto_close", 0);

        MK_MEDIA media = MK_MEDIA.mk_media_create2(
                "__defaultVhost__", "live", "test_stream", 0, option);
        option.mk_ini_release();

        // 6. 添加视频轨道
        CodecArgs videoArgs = new CodecArgs.Builder()
                .video(1920, 1080, 60)
                .build();
        MK_TRACK track = MK_TRACK.mk_track_create(0, videoArgs);
        media.mk_media_init_track(track);
        media.mk_media_init_complete();

        // 7. 推流循环 - 修复卡顿问题
        final int FRAME_DURATION_90K = 1500; // 60fps

        // 关键修复: 计算原始视频的实际帧率和总时长
        long baseTimestamp = System.currentTimeMillis();
        long dts = 0;
        int frameCount = 0;
        int successCount = 0;

        // 先发送 SPS 和 PPS（如果有的话）
        try (Arena arena = Arena.ofConfined()) {
            // 发送 SPS
            if (sps != null) {
                MemorySegment spsSegment = arena.allocate(sps.length);
                spsSegment.copyFrom(MemorySegment.ofArray(sps));
                MK_FRAME spsFrame = MK_FRAME.mk_frame_create(0, 0, 0, spsSegment, sps.length, null, null);
                media.mk_media_input_frame(spsFrame);
                System.out.println("已发送 SPS");
            }

            // 发送 PPS
            if (pps != null) {
                MemorySegment ppsSegment = arena.allocate(pps.length);
                ppsSegment.copyFrom(MemorySegment.ofArray(pps));
                MK_FRAME ppsFrame = MK_FRAME.mk_frame_create(0, 0, 0, ppsSegment, pps.length, null, null);
                media.mk_media_input_frame(ppsFrame);
                System.out.println("已发送 PPS");
            }

            // 发送视频帧
            for (byte[] frameData : nalUnits) {
                if (frameData.length < 5) continue;

                int nalType = frameData[4] & 0x1F;

                // 跳过 SPS/PPS，只发送视频帧
                if (nalType == 7 || nalType == 8) {
                    continue;
                }

                // 判断是否是关键帧 (IDR)
                int frameType = (nalType == 5) ? 1 : 0;

                // 直接发送 NAL 单元（保留起始码）
                MemorySegment dataSegment = arena.allocate(frameData.length);
                dataSegment.copyFrom(MemorySegment.ofArray(frameData));

                // 使用正确的时间戳
                MK_FRAME mkFrame = MK_FRAME.mk_frame_create(frameType, dts, dts, dataSegment, frameData.length, null, null);
                int ret = media.mk_media_input_frame(mkFrame);

                if (ret == 1) {
                    successCount++;
                    if (frameType == 1) {
                        System.out.println("发送关键帧 IDR, dts=" + dts);
                    }
                } else if (frameCount > 0) {
                    System.err.println("推流失败，帧索引: " + frameCount + ", ret=" + ret);
                }

                frameCount++;
                dts += FRAME_DURATION_90K;

                // 关键修复: 基于实际时间控制帧率，而不是固定休眠
                long expectedTime = baseTimestamp + (frameCount * 16); // 60fps = 16.67ms
                long sleepTime = expectedTime - System.currentTimeMillis();
                if (sleepTime > 0) {
                    Thread.sleep(sleepTime);
                } else if (sleepTime < -10) {
                    // 如果落后太多，重置基准时间
                    baseTimestamp = System.currentTimeMillis();
                    System.out.println("时间戳重置，跳帧: " + (-sleepTime) + "ms");
                }
            }
        }

        System.out.println("\n推流完成，共推送 " + frameCount + " 帧，成功 " + successCount + " 帧");
        System.out.println("播放地址:");
        System.out.println("  RTMP: rtmp://localhost:1935/live/test_stream");
        System.out.println("  RTSP: rtsp://localhost:554/live/test_stream");

        System.out.println("等待 30 秒后退出...");
        Thread.sleep(30000);

        media.mk_media_release();
        mk_stop_all_server();
        System.out.println("程序退出");
    }

    /**
     * 解析 H.264 文件，提取所有 NAL 单元（保留 00 00 00 01 起始码）
     */
    private static List<byte[]> parseH264File(String filePath) throws Exception {
        List<byte[]> nalUnits = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath)) {
            byte[] allData = fis.readAllBytes();

            int start = 0;
            int i = 0;

            while (i <= allData.length - 4) {
                // 查找 4 字节起始码 00 00 00 01
                if (allData[i] == 0x00 && allData[i+1] == 0x00 &&
                        allData[i+2] == 0x00 && allData[i+3] == 0x01) {

                    // 不是第一个起始码，提取上一个 NAL 单元（包含起始码）
                    if (start != i) {
                        byte[] nal = new byte[i - start];
                        System.arraycopy(allData, start, nal, 0, nal.length);
                        if (nal.length > 0) {
                            nalUnits.add(nal);
                        }
                    }

                    // start 指向当前起始码的位置（保留起始码）
                    start = i;
                    // 跳过已处理的起始码
                    i += 4;
                    continue;
                }
                i++;
            }

            // 添加最后一个 NAL 单元（包含起始码）
            if (start < allData.length) {
                byte[] nal = new byte[allData.length - start];
                System.arraycopy(allData, start, nal, 0, nal.length);
                if (nal.length > 0) {
                    nalUnits.add(nal);
                }
            }
        }

        return nalUnits;
    }
}