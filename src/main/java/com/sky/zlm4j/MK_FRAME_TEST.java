package com.sky.zlm4j;

import com.sky.zlm4j.structure.*;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.ZLM_API.*;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_FRAME_TEST {

    public static void main(String[] args) throws Throwable {
        // 1. 初始化环境
        MK_CONFIG.mk_env_init(8, 1, 1, null, 0, 0, null, 0, null, null);
        // 2. 配置服务器
        MK_INI mkIni = MK_INI.mk_ini_default();
        mkIni.mk_ini_set_option("general.mediaServerId", "TestServer");
        mkIni.mk_ini_set_option_int("general.streamNoneReaderDelayMS", 3000);
        mkIni.mk_ini_set_option_int("general.maxStreamWaitMS", 3000);
        mkIni.mk_ini_set_option_int("protocol.enable_rtsp", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_rtmp", 1);
        mkIni.mk_ini_set_option_int("protocol.enable_hls", 0);
        mkIni.mk_ini_set_option_int("protocol.enable_mp4", 0);
        // 3. 设置事件回调
        MK_EVENTS mkEvents = new MK_EVENTS();
        mkEvents.on_mk_media_changed = (regist, sender) -> {
            MK_MEDIA_SOURCE mkMediaSource = MK_MEDIA_SOURCE.of(sender);
            System.out.println("状态: " + (regist==1 ? "注册" : "注销"));
            System.out.println("app: " +  mkMediaSource.mk_media_source_get_app());
            System.out.println("vhost: " +  mkMediaSource.mk_media_source_get_vhost());
            System.out.println("stream: " +  mkMediaSource.mk_media_source_get_stream());
            System.out.println("schema: " +mkMediaSource.mk_media_source_get_schema());
        };


        mkEvents.on_mk_media_no_reader = sender -> {
            System.out.println("=== 无人观看，流将关闭 ===");
            mk_media_source_close.invoke(sender, 1);
        };
        mkEvents.mk_events_listen();
        // 4. 启动服务器
        mk_http_server_start(7788, false);
        mk_rtsp_server_start(554, false);
        mk_rtmp_server_start(1935, false);
        System.out.println("服务器启动完成，RTMP端口:1935，RTSP端口:554");

        // 5. 配置媒体选项
        MK_INI option = MK_INI.mk_ini_create();
        option.mk_ini_set_option_int("enable_mp4", 0);
        option.mk_ini_set_option_int("enable_audio", 0);
        option.mk_ini_set_option_int("enable_hls", 0);
        option.mk_ini_set_option_int("enable_rtsp", 1);
        option.mk_ini_set_option_int("enable_rtmp", 1);
        option.mk_ini_set_option_int("auto_close", 0);

        // 6. 创建媒体流
        MK_MEDIA mkMedia = MK_MEDIA.mk_media_create2(
                "__defaultVhost__", "live", "test_stream", 0, option
        );
        option.mk_ini_release();

        // 7. 创建视频track (H264, 640x480, 25fps)
        CodecArgs videoArgs = new CodecArgs.Builder()
                .video(640, 480, 25)
                .build();

        MK_TRACK track = MK_TRACK.mk_track_create(0, videoArgs);
        mkMedia.mk_media_init_track(track);
        mkMedia.mk_media_init_complete();

        System.out.println("流创建完成: rtmp://127.0.0.1:1935/live/test_stream");
        System.out.println("开始发送测试帧...");

        // 8. 发送测试帧（使用Arena管理内存）
        Thread sendThread = new Thread(() -> {
            try (Arena arena = Arena.ofConfined()) {
                int frameCount = 0;
                boolean isKeyFrame = true;

                while (frameCount < 300) { // 发送300帧，约12秒(25fps)
                    // 模拟H264 NAL单元数据
                    byte[] h264Data;
                    long timestamp = frameCount * 40; // 25fps = 40ms间隔

                    if (isKeyFrame) {
                        // 关键帧 - 包含 SPS + PPS + IDR
                        h264Data = createKeyFrameData();
                        System.out.printf("发送关键帧 #%d, size=%d bytes, pts=%dms%n",
                                frameCount, h264Data.length, timestamp);
                    } else {
                        // P帧数据
                        h264Data = createPFrameData();
                        if (frameCount % 30 == 0) {
                            System.out.printf("发送P帧 #%d, size=%d bytes, pts=%dms%n",
                                    frameCount, h264Data.length, timestamp);
                        }
                    }

                    // 将byte[]转换为MemorySegment
                    MemorySegment dataSegment = arena.allocate(ValueLayout.JAVA_BYTE, h264Data.length);
                    dataSegment.copyFrom(MemorySegment.ofArray(h264Data));

                    // 创建帧对象并输入
//                    try (MK_FRAME frame = MK_FRAME.mk_frame_create(
//                            0,  // codecId: 0 = PT_H264
//                            timestamp,  // dts
//                            timestamp,  // pts
//                            dataSegment, // 数据内存段
//                            h264Data.length,  // 数据长度
//                            null,  // 释放回调
//                            null   // 用户数据
//                    )) {
//                        mkMedia.mk_media_input_frame(frame);
//                    }

                    frameCount++;
                    isKeyFrame = (frameCount % 75 == 0); // 每3秒一个关键帧

                    Thread.sleep(40); // 模拟25fps
                }

                System.out.println("测试帧发送完成，流将保持运行30秒...");
                Thread.sleep(30000); // 保持运行30秒

            } catch (Exception e) {
                System.err.println("发送帧时出错: " + e.getMessage());
                e.printStackTrace();
            } finally {
                // 释放资源
                mkMedia.mk_media_release();
                System.out.println("流已释放");
            }
        });

        sendThread.start();

        // 9. 保持主线程运行
        System.out.println("\n=== 使用方法 ===");
        System.out.println("1. 使用VLC播放: rtmp://127.0.0.1:1935/live/test_stream");
        System.out.println("2. 使用FFplay: ffplay rtmp://127.0.0.1:1935/live/test_stream");
        System.out.println("3. 按回车键停止程序\n");

        System.in.read();

        System.out.println("正在停止...");
        sendThread.interrupt();
        System.exit(0);
    }

    /**
     * 创建关键帧数据（SPS + PPS + IDR）
     * 这是一个简化的H264起始码 + 模拟数据
     */
    private static byte[] createKeyFrameData() {
        // H264 NAL单元起始码
        byte[] startCode = {0x00, 0x00, 0x00, 0x01};

        // SPS (简化版，分辨率640x480)
        byte[] sps = {
                0x67, 0x42, 0x00, 0x1E, (byte)0xAA, 0x34, (byte)0x80, 0x10,
                0x00, 0x00, 0x03, (byte)0xE0, 0x00, 0x00, (byte)0xEA, 0x60,
                0x01, (byte)0xE2, (byte)0x80
        };

        // PPS
        byte[] pps = {
                0x68, (byte)0xCE, 0x3C, (byte)0x80
        };

        // IDR帧数据（模拟）
        byte[] idr = new byte[2048]; // 2KB模拟数据
        for (int i = 0; i < idr.length; i++) {
            idr[i] = (byte)(i % 256);
        }
        idr[0] = 0x65; // IDR帧NAL类型标识

        // 计算总大小
        int totalSize = startCode.length + sps.length +
                startCode.length + pps.length +
                startCode.length + idr.length;
        byte[] result = new byte[totalSize];
        int pos = 0;

        // 复制SPS
        System.arraycopy(startCode, 0, result, pos, startCode.length);
        pos += startCode.length;
        System.arraycopy(sps, 0, result, pos, sps.length);
        pos += sps.length;

        // 复制PPS
        System.arraycopy(startCode, 0, result, pos, startCode.length);
        pos += startCode.length;
        System.arraycopy(pps, 0, result, pos, pps.length);
        pos += pps.length;

        // 复制IDR
        System.arraycopy(startCode, 0, result, pos, startCode.length);
        pos += startCode.length;
        System.arraycopy(idr, 0, result, pos, idr.length);

        return result;
    }

    /**
     * 创建P帧数据
     */
    private static byte[] createPFrameData() {
        byte[] startCode = {0x00, 0x00, 0x00, 0x01};
        byte[] pFrame = new byte[1024]; // 1KB模拟P帧

        // 填充模拟数据
        for (int i = 0; i < pFrame.length; i++) {
            pFrame[i] = (byte)((i % 256) * (Math.random() > 0.5 ? 1 : 0));
        }
        pFrame[0] = 0x61; // P帧NAL类型标识

        byte[] result = new byte[startCode.length + pFrame.length];
        System.arraycopy(startCode, 0, result, 0, startCode.length);
        System.arraycopy(pFrame, 0, result, startCode.length, pFrame.length);

        return result;
    }
}