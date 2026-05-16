package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_FLV_RECORDER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_FLV_RECORDER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_FLV_RECORDER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_FLV_RECORDER(ptr.address());
    }

    public static MK_FLV_RECORDER of(long ptr) {
        return ptr == 0 ? null : new MK_FLV_RECORDER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建与销毁 ====================

    /**
     * 创建FLV录制器
     * @return FLV录制器对象
     */
    public static MK_FLV_RECORDER create() throws Throwable {
        MemorySegment result = (MemorySegment) mk_flv_recorder_create.invokeExact();
        return of(result);
    }

    /**
     * 释放FLV录制器
     */
    public void release() throws Throwable {
        mk_flv_recorder_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 录制控制 ====================

    /**
     * 开始录制FLV
     * @param vhost 虚拟主机，一般为 __defaultVhost__
     * @param app 绑定的RtmpMediaSource的app名
     * @param stream 绑定的RtmpMediaSource的stream名
     * @param filePath 文件存放地址
     * @return 0:开始成功，-1:失败（打开文件失败或该RtmpMediaSource不存在）
     */
    public int start(String vhost, String app, String stream, String filePath) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        MemorySegment filePathSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;

        return (int) mk_flv_recorder_start.invokeExact(
                MemorySegment.ofAddress(ptr), vhostSegment, appSegment, streamSegment, filePathSegment);
    }

    /**
     * 开始录制FLV（使用默认vhost）
     * @param app 绑定的RtmpMediaSource的app名
     * @param stream 绑定的RtmpMediaSource的stream名
     * @param filePath 文件存放地址
     * @return 0:开始成功，-1:失败
     */
    public int start(String app, String stream, String filePath) throws Throwable {
        return start("__defaultVhost__", app, stream, filePath);
    }

    // ==================== 便捷方法 ====================

    /**
     * 检查是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}