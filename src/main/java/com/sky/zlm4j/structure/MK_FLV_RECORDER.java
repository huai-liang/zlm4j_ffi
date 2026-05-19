package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_FLV_RECORDER extends  Struct<MK_FLV_RECORDER> {
    private MK_FLV_RECORDER(long ptr) {
        super(ptr);
    }

    public static MK_FLV_RECORDER of(MemorySegment ptr) {
        return of(ptr, MK_FLV_RECORDER::new);
    }

    public static MK_FLV_RECORDER of(long ptr) {
        return of(ptr, MK_FLV_RECORDER::new);
    }

    // ==================== 创建与销毁 ====================

    /**
     * 创建FLV录制器
     * @return FLV录制器对象
     */
    public static MK_FLV_RECORDER mk_flv_recorder_create()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_flv_recorder_create.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 释放FLV录制器
     */
    public void mk_flv_recorder_release()  {
        try {
            mk_flv_recorder_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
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
    public int mk_flv_recorder_start(String vhost, String app, String stream, String filePath)  {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        MemorySegment filePathSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;

        try {
            return (int) mk_flv_recorder_start.invokeExact(
                    MemorySegment.ofAddress(ptr), vhostSegment, appSegment, streamSegment, filePathSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }




    /**
     * 检查是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}