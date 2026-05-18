package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 录制器工具类
 * 用于 HLS/MP4 录制
 * 注意：FLV 录制请使用 MK_FLV_RECORDER
 */
public class MK_RECORDER extends  Struct<MK_RECORDER>{
    // 录制类型常量
    public static final int RECORD_TYPE_HLS_TS = 0;      // hls-ts 切片
    public static final int RECORD_TYPE_MP4 = 1;         // MP4 文件
    public static final int RECORD_TYPE_HLS_FMP4 = 2;    // hls-fmp4 切片
    public static final int RECORD_TYPE_HTTP_FMP4 = 3;   // http-fmp4
    public static final int RECORD_TYPE_HTTP_TS = 4;     // http-ts

    private MK_RECORDER(long ptr) {
        super(ptr);
    }

    public static MK_RECORDER of(MemorySegment ptr) {
        return of(ptr, MK_RECORDER::new);
    }

    public static MK_RECORDER of(long ptr) {
        return of(ptr, MK_RECORDER::new);
    }

    // ==================== 录制状态查询 ====================

    /**
     * 获取录制状态
     * @param type 录制类型: 0=hls, 1=MP4
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 录制状态, 0:未录制, 1:正在录制
     */
    public static int isRecording(int type, String vhost, String app, String stream) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;

        return (int) mk_recorder_is_recording.invokeExact(type, vhostSegment, appSegment, streamSegment);
    }

    /**
     * 获取录制状态（使用默认虚拟主机）
     * @param type 录制类型
     * @param app 应用名
     * @param stream 流id
     * @return 录制状态
     */
    public static int isRecording(int type, String app, String stream) throws Throwable {
        return isRecording(type, "__defaultVhost__", app, stream);
    }

    /**
     * 检查是否正在录制 HLS
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return true 如果正在录制
     */
    public static boolean isRecordingHls(String vhost, String app, String stream) throws Throwable {
        return isRecording(RECORD_TYPE_HLS_TS, vhost, app, stream) == 1;
    }

    /**
     * 检查是否正在录制 MP4
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return true 如果正在录制
     */
    public static boolean isRecordingMp4(String vhost, String app, String stream) throws Throwable {
        return isRecording(RECORD_TYPE_MP4, vhost, app, stream) == 1;
    }

    // ==================== 录制控制 ====================

    /**
     * 开始录制
     * @param type 录制类型: 0=hls-ts, 1=MP4, 2=hls-fmp4, 3=http-fmp4, 4=http-ts
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param customizedPath 录像文件保存自定义目录，默认为空或null则自动生成
     * @param maxSecond mp4录制最大切片时间，单位秒，置0则采用配置文件配置
     * @return 1代表成功，0代表失败
     */
    public static int start(int type, String vhost, String app, String stream,
                            String customizedPath, long maxSecond) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        MemorySegment pathSegment = customizedPath != null ? SHARED_ARENA.allocateFrom(customizedPath) : MemorySegment.NULL;

        return (int) mk_recorder_start.invokeExact(type, vhostSegment, appSegment, streamSegment, pathSegment, maxSecond);
    }

    /**
     * 开始录制（使用默认配置）
     * @param type 录制类型
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1代表成功，0代表失败
     */
    public static int start(int type, String vhost, String app, String stream) throws Throwable {
        return start(type, vhost, app, stream, null, 0);
    }

    /**
     * 开始录制（使用默认虚拟主机）
     * @param type 录制类型
     * @param app 应用名
     * @param stream 流id
     * @return 1代表成功，0代表失败
     */
    public static int start(int type, String app, String stream) throws Throwable {
        return start(type, "__defaultVhost__", app, stream, null, 0);
    }

    /**
     * 开始录制（指定自定义路径）
     * @param type 录制类型
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param customizedPath 自定义保存路径
     * @return 1代表成功，0代表失败
     */
    public static int startWithPath(int type, String vhost, String app, String stream, String customizedPath) throws Throwable {
        return start(type, vhost, app, stream, customizedPath, 0);
    }

    /**
     * 开始录制 MP4
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param customizedPath 自定义保存路径
     * @param maxSecond 最大切片时间（秒）
     * @return 1代表成功，0代表失败
     */
    public static int startMp4(String vhost, String app, String stream, String customizedPath, long maxSecond) throws Throwable {
        return start(RECORD_TYPE_MP4, vhost, app, stream, customizedPath, maxSecond);
    }

    /**
     * 开始录制 MP4（使用默认配置）
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1代表成功，0代表失败
     */
    public static int startMp4(String vhost, String app, String stream) throws Throwable {
        return startMp4(vhost, app, stream, null, 0);
    }

    /**
     * 开始录制 HLS (TS)
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1代表成功，0代表失败
     */
    public static int startHlsTs(String vhost, String app, String stream) throws Throwable {
        return start(RECORD_TYPE_HLS_TS, vhost, app, stream, null, 0);
    }

    /**
     * 开始录制 HLS (FMP4)
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1代表成功，0代表失败
     */
    public static int startHlsFmp4(String vhost, String app, String stream) throws Throwable {
        return start(RECORD_TYPE_HLS_FMP4, vhost, app, stream, null, 0);
    }

    /**
     * 停止录制
     * @param type 录制类型: 0=hls-ts, 1=MP4, 2=hls-fmp4, 3=http-fmp4, 4=http-ts
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1:成功，0：失败
     */
    public static int stop(int type, String vhost, String app, String stream) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;

        return (int) mk_recorder_stop.invokeExact(type, vhostSegment, appSegment, streamSegment);
    }

    /**
     * 停止录制（使用默认虚拟主机）
     * @param type 录制类型
     * @param app 应用名
     * @param stream 流id
     * @return 1:成功，0：失败
     */
    public static int stop(int type, String app, String stream) throws Throwable {
        return stop(type, "__defaultVhost__", app, stream);
    }

    /**
     * 停止 MP4 录制
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1:成功，0：失败
     */
    public static int stopMp4(String vhost, String app, String stream) throws Throwable {
        return stop(RECORD_TYPE_MP4, vhost, app, stream);
    }

    /**
     * 停止 HLS 录制
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1:成功，0：失败
     */
    public static int stopHls(String vhost, String app, String stream) throws Throwable {
        return stop(RECORD_TYPE_HLS_TS, vhost, app, stream);
    }

    // ==================== 事件录制 ====================

    /**
     * 开始事件视频录制（回溯录制）
     * 从指定时间点回溯 back_ms 毫秒，然后录制 forward_ms 毫秒
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param path 录像文件保存相对路径，包括名称
     * @param backMs 回溯录制时长（毫秒）
     * @param forwardMs 后续录制时长（毫秒）
     * @return 1:成功，0：失败
     */
    public static int startTask(String vhost, String app, String stream,
                                String path, long backMs, long forwardMs) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        MemorySegment pathSegment = path != null ? SHARED_ARENA.allocateFrom(path) : MemorySegment.NULL;

        return (int) mk_recorder_start_task.invokeExact(vhostSegment, appSegment, streamSegment,
                pathSegment, backMs, forwardMs);
    }

    /**
     * 开始事件视频录制（使用默认虚拟主机）
     * @param app 应用名
     * @param stream 流id
     * @param path 录像文件保存路径
     * @param backMs 回溯时长（毫秒）
     * @param forwardMs 后续录制时长（毫秒）
     * @return 1:成功，0：失败
     */
    public static int startTask(String app, String stream, String path, long backMs, long forwardMs) throws Throwable {
        return startTask("__defaultVhost__", app, stream, path, backMs, forwardMs);
    }

    /**
     * 开始事件录制（回溯10秒，录制30秒）
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param path 录像文件保存路径
     * @return 1:成功，0：失败
     */
    public static int startEventRecording(String vhost, String app, String stream, String path) throws Throwable {
        return startTask(vhost, app, stream, path, 10000, 30000);
    }

    // ==================== MP4 文件加载（点播） ====================

    /**
     * 加载 MP4 文件作为点播源
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param filePath 文件路径
     * @param fileRepeat 循环解复用（1:循环，0:不循环）
     */
    public static void loadMp4File(String vhost, String app, String stream,
                                   String filePath, int fileRepeat) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        MemorySegment filePathSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;

        mk_load_mp4_file.invokeExact(vhostSegment, appSegment, streamSegment, filePathSegment, fileRepeat);
    }

    /**
     * 加载 MP4 文件作为点播源（使用默认虚拟主机）
     * @param app 应用名
     * @param stream 流id
     * @param filePath 文件路径
     * @param fileRepeat 循环解复用
     */
    public static void loadMp4File(String app, String stream, String filePath, int fileRepeat) throws Throwable {
        loadMp4File("__defaultVhost__", app, stream, filePath, fileRepeat);
    }

    /**
     * 加载 MP4 文件作为点播源（带配置）
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param filePath 文件路径
     * @param fileRepeat 循环解复用
     * @param ini 配置对象
     */
    public static void loadMp4File(String vhost, String app, String stream,
                                   String filePath, int fileRepeat, MK_INI ini) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        MemorySegment filePathSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;
        MemorySegment iniSegment = ini != null ? ini.getPointer() : MemorySegment.NULL;

        mk_load_mp4_file2.invokeExact(vhostSegment, appSegment, streamSegment, filePathSegment, fileRepeat, iniSegment);
    }

    /**
     * 加载 MP4 文件并循环播放
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param filePath 文件路径
     */
    public static void loadMp4FileLoop(String vhost, String app, String stream, String filePath) throws Throwable {
        loadMp4File(vhost, app, stream, filePath, 1);
    }

    /**
     * 加载 MP4 文件播放一次
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param filePath 文件路径
     */
    public static void loadMp4FileOnce(String vhost, String app, String stream, String filePath) throws Throwable {
        loadMp4File(vhost, app, stream, filePath, 0);
    }

    // ==================== 辅助方法 ====================

    /**
     * 获取录制类型名称
     * @param type 录制类型
     * @return 类型名称
     */
    public static String getTypeName(int type) {
        switch (type) {
            case RECORD_TYPE_HLS_TS: return "HLS-TS";
            case RECORD_TYPE_MP4: return "MP4";
            case RECORD_TYPE_HLS_FMP4: return "HLS-FMP4";
            case RECORD_TYPE_HTTP_FMP4: return "HTTP-FMP4";
            case RECORD_TYPE_HTTP_TS: return "HTTP-TS";
            default: return "Unknown";
        }
    }
}