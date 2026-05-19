package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFrameMergerCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 帧合并器
 * 用于将多个帧合并成完整帧
 */
public class MK_FRAME_MERGER extends  Struct<MK_FRAME_MERGER>{
    private MK_FRAME_MERGER(long ptr) {
        super(ptr);
    }

    public static MK_FRAME_MERGER of(MemorySegment ptr) {
        return of(ptr, MK_FRAME_MERGER::new);
    }

    public static MK_FRAME_MERGER of(long ptr) {
        return of(ptr, MK_FRAME_MERGER::new);
    }

    /**
     * 创建帧合并器
     * @param type 起始头类型: 0=none, 1=h264_prefix/AnnexB(0x00 00 00 01), 2=mp4_nal_size(avcC)
     * @return 帧合并器
     */
    public static MK_FRAME_MERGER mk_frame_merger_create(int type)  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_frame_merger_create.invokeExact(type);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁帧合并器
     */
    public void mk_frame_merger_release()  {
        try {
            mk_frame_merger_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 清空merger对象缓冲，方便复用
     */
    public void mk_frame_merger_clear()  {
        try {
            mk_frame_merger_clear.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入frame到merger对象并合并
     * @param frame 帧数据
     * @param cb 帧合并回调函数
     * @param userData 帧合并回调函数用户数据指针
     */
    public void mk_frame_merger_input(MK_FRAME frame, IMKFrameMergerCallBack  cb, MemorySegment userData)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_frame_merger_input.invokeExact(MemorySegment.ofAddress(ptr), frame.getPointer(), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 强制flush merger对象缓冲
     * 调用此api前需要确保先调用input函数并且回调参数有效
     */
    public void mk_frame_merger_flush()  {
        try {
            mk_frame_merger_flush.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isValid() {
        return ptr != 0;
    }
}