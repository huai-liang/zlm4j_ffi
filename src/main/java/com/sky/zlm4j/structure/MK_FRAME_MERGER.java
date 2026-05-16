package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFrameMergerCallBack;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 帧合并器
 * 用于将多个帧合并成完整帧
 */
public class MK_FRAME_MERGER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    // 起始头类型常量
    public static final int TYPE_NONE = 0;           // none
    public static final int TYPE_H264_PREFIX = 1;    // h264_prefix/AnnexB(0x00 00 00 01)
    public static final int TYPE_MP4_NAL_SIZE = 2;   // mp4_nal_size(avcC)

    private MK_FRAME_MERGER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_FRAME_MERGER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_FRAME_MERGER(ptr.address());
    }

    public static MK_FRAME_MERGER of(long ptr) {
        return ptr == 0 ? null : new MK_FRAME_MERGER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    /**
     * 创建帧合并器
     * @param type 起始头类型: 0=none, 1=h264_prefix/AnnexB(0x00 00 00 01), 2=mp4_nal_size(avcC)
     * @return 帧合并器
     */
    public static MK_FRAME_MERGER create(int type) throws Throwable {
        MemorySegment result = (MemorySegment) mk_frame_merger_create.invokeExact(type);
        return of(result);
    }

    /**
     * 销毁帧合并器
     */
    public void release() throws Throwable {
        mk_frame_merger_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 清空merger对象缓冲，方便复用
     */
    public void clear() throws Throwable {
        mk_frame_merger_clear.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 输入frame到merger对象并合并
     * @param frame 帧数据
     * @param cb 帧合并回调函数
     * @param userData 帧合并回调函数用户数据指针
     */
    public void input(MK_FRAME frame, IMKFrameMergerCallBack  cb, MemorySegment userData) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_frame_merger_input.invokeExact(MemorySegment.ofAddress(ptr), frame.getPointer(), cbSegment, userData);
    }

    /**
     * 强制flush merger对象缓冲
     * 调用此api前需要确保先调用input函数并且回调参数有效
     */
    public void flush() throws Throwable {
        mk_frame_merger_flush.invokeExact(MemorySegment.ofAddress(ptr));
    }

    public boolean isValid() {
        return ptr != 0;
    }
}