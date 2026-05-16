package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKMpegMuxerFrameCallBack;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * MPEG-PS/TS 打包器
 */
public class MK_MPEG_MUXER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_MPEG_MUXER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_MPEG_MUXER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_MPEG_MUXER(ptr.address());
    }

    public static MK_MPEG_MUXER of(long ptr) {
        return ptr == 0 ? null : new MK_MPEG_MUXER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    /**
     * 创建MPEG-PS/TS打包器
     * @param cb 打包回调函数
     * @param userData 回调用户数据指针
     * @param isPs 是否是PS（false则为TS）
     * @return 打包器对象
     */
    public static MK_MPEG_MUXER create(IMKMpegMuxerFrameCallBack cb, MemorySegment userData, int isPs) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_mpeg_muxer_create.invokeExact(cbSegment, userData, isPs);
        return of(result);
    }

    /**
     * 删除MPEG-PS/TS打包器
     */
    public void release() throws Throwable {
        mk_mpeg_muxer_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 添加音视频track
     * @param track track对象
     */
    public void initTrack(MK_TRACK track) throws Throwable {
        mk_mpeg_muxer_init_track.invokeExact(MemorySegment.ofAddress(ptr), track.getPointer());
    }

    /**
     * 初始化track完毕后调用此函数
     * 在单track(只有音频或视频)时，需要调用此函数加快流生成速度
     */
    public void initComplete() throws Throwable {
        mk_mpeg_muxer_init_complete.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 输入frame对象
     * @param frame 帧对象
     * @return 1代表成功，0失败
     */
    public int inputFrame(MK_FRAME frame) throws Throwable {
        return (int) mk_mpeg_muxer_input_frame.invokeExact(MemorySegment.ofAddress(ptr), frame.getPointer());
    }

    public boolean isValid() {
        return ptr != 0;
    }
}