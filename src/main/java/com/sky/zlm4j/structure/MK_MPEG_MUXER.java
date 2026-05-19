package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKMpegMuxerFrameCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * MPEG-PS/TS 打包器
 */
public class MK_MPEG_MUXER extends  Struct<MK_MPEG_MUXER> {
    private MK_MPEG_MUXER(long ptr) {
        super(ptr);
    }

    public static MK_MPEG_MUXER of(MemorySegment ptr) {
        return of(ptr, MK_MPEG_MUXER::new);
    }

    public static MK_MPEG_MUXER of(long ptr) {
        return of(ptr, MK_MPEG_MUXER::new);
    }


    /**
     * 创建MPEG-PS/TS打包器
     * @param cb 打包回调函数
     * @param userData 回调用户数据指针
     * @param isPs 是否是PS（false则为TS）
     * @return 打包器对象
     */
    public static MK_MPEG_MUXER mk_mpeg_muxer_create(IMKMpegMuxerFrameCallBack cb, MemorySegment userData, int isPs)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_mpeg_muxer_create.invokeExact(cbSegment, userData, isPs);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 删除MPEG-PS/TS打包器
     */
    public void mk_mpeg_muxer_release()  {
        try {
            mk_mpeg_muxer_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 添加音视频track
     * @param track track对象
     */
    public void mk_mpeg_muxer_init_track(MK_TRACK track)  {
        try {
            mk_mpeg_muxer_init_track.invokeExact(MemorySegment.ofAddress(ptr), track.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 初始化track完毕后调用此函数
     * 在单track(只有音频或视频)时，需要调用此函数加快流生成速度
     */
    public void mk_mpeg_muxer_init_complete()  {
        try {
            mk_mpeg_muxer_init_complete.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入frame对象
     * @param frame 帧对象
     * @return 1代表成功，0失败
     */
    public int mk_mpeg_muxer_input_frame(MK_FRAME frame)  {
        try {
            return (int) mk_mpeg_muxer_input_frame.invokeExact(MemorySegment.ofAddress(ptr), frame.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isValid() {
        return ptr != 0;
    }
}