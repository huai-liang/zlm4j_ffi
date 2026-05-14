package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.MK_FRAME;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_TRACK {

    private final MemorySegment ptr;
    private final Arena sharedArena;
    private MemorySegment delegateTag; // 存储委托回调的tag

    private MK_TRACK(MemorySegment ptr, Arena sharedArena) {
        this.ptr = ptr;
        this.sharedArena = sharedArena;
    }

    /**
     * 创建track对象引用
     *
     * @param codec_id 请参考MKCodecXXX 常量定义
     * @param args     视频或音频参数
     * @return track对象引用
     */
    public static MK_TRACK mk_track_create(int codec_id, CodecArgs args) {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_track_create.invoke(
                    codec_id, args.getPointer(arena)
            );
            return new MK_TRACK(ptr, arena);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create track", e);
        }
    }

    /**
     * 减引用track对象
     */
    public void unref() {
        try {
            mk_track_unref.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to unref track", e);
        }
    }

    /**
     * 引用track对象，增加引用计数
     *
     * @return 新的track引用对象
     */
    public MK_TRACK ref() {
        try {
            MemorySegment newPtr = (MemorySegment) mk_track_ref.invoke(ptr);
            return new MK_TRACK(newPtr, Arena.ofShared());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to ref track", e);
        }
    }

    /**
     * 获取track编码codec类型，请参考MKCodecXXX定义
     */
    public int getCodecId() {
        try {
            return (int) mk_track_codec_id.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get codec id", e);
        }
    }

    /**
     * 获取编码codec名称
     */
    public String getCodecName() {
        try {
            MemorySegment nameSegment = (MemorySegment) mk_track_codec_name.invoke(ptr);
            return nameSegment.getString(0);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get codec name", e);
        }
    }

    /**
     * 获取比特率信息
     */
    public int getBitRate() {
        try {
            return (int) mk_track_bit_rate.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get bit rate", e);
        }
    }

    /**
     * 获取轨道是否已就绪
     *
     * @return 1: 已就绪，0：未就绪
     */
    public int isReady() {
        try {
            return (int) mk_track_ready.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get ready status", e);
        }
    }

    /**
     * 获取累计帧数
     */
    public long getFrames() {
        try {
            return (long) mk_track_frames.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get frames count", e);
        }
    }

    /**
     * 获取时间，单位毫秒
     */
    public long getDuration() {
        try {
            return (long) mk_track_duration.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get duration", e);
        }
    }

    /**
     * 监听frame输出事件
     *
     * @param cb        frame输出回调
     * @param userData  frame输出回调用户指针参数
     */
//    public void addDelegate(OnMkFrameOut cb, Object userData) {
//        addDelegate(cb, userData, null);
//    }

    /**
     * 监听frame输出事件（带用户数据释放回调）
     *
     * @param cb        frame输出回调
     * @param userData  frame输出回调用户指针参数
     * @param freeFunc  用户数据释放回调
     */
//    public void addDelegate(OnMkFrameOut cb, Object userData, OnUserDataFree freeFunc) {
//        try {
//            // 创建用户数据持有者
//            UserDataHolder holder = new UserDataHolder(userData, freeFunc);
//            MemorySegment holderPtr = sharedArena.allocate(holder);
//
//            delegateTag = (MemorySegment) mk_track_add_delegate2.invoke(
//                    ptr,
//                    cb.getDowncallHandle().address(),
//                    holderPtr,
//                    freeFunc != null ? freeFunc.getDowncallHandle().address() : 0L
//            );
//
//            // 存储holder引用防止GC
//            sharedArena.allocateFrom(holder);
//        } catch (Throwable e) {
//            throw new IllegalStateException("Failed to add delegate", e);
//        }
//    }

    /**
     * 取消frame输出事件监听
     *
     * @param tag mk_track_add_delegate返回值
     */
    public void delDelegate(MemorySegment tag) {
        try {
            mk_track_del_delegate.invoke(ptr, tag);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to delete delegate", e);
        }
    }

    /**
     * 取消当前注册的frame输出事件监听
     */
    public void removeCurrentDelegate() {
        if (delegateTag != null) {
            delDelegate(delegateTag);
            delegateTag = null;
        }
    }

    /**
     * 输入frame到track，通常你不需要调用此api
     */
    public void inputFrame(MK_FRAME frame) {
        try {
            mk_track_input_frame.invoke(ptr, frame.getPointer());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to input frame", e);
        }
    }

    /**
     * track是否为视频
     *
     * @return 1: 视频，0: 音频
     */
    public int isVideo() {
        try {
            return (int) mk_track_is_video.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to check if video", e);
        }
    }

    /**
     * 获取视频宽度
     */
    public int getVideoWidth() {
        try {
            return (int) mk_track_video_width.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get video width", e);
        }
    }

    /**
     * 获取视频高度
     */
    public int getVideoHeight() {
        try {
            return (int) mk_track_video_height.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get video height", e);
        }
    }

    /**
     * 获取视频帧率
     */
    public int getVideoFps() {
        try {
            return (int) mk_track_video_fps.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get video fps", e);
        }
    }

    /**
     * 获取视频累计关键帧数
     */
    public long getVideoKeyFrames() {
        try {
            return (long) mk_track_video_key_frames.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get video key frames", e);
        }
    }

    /**
     * 获取视频GOP关键帧间隔
     */
    public int getVideoGopSize() {
        try {
            return (int) mk_track_video_gop_size.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get video gop size", e);
        }
    }

    /**
     * 获取视频累计关键帧间隔(毫秒)
     */
    public int getVideoGopIntervalMs() {
        try {
            return (int) mk_track_video_gop_interval_ms.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get video gop interval", e);
        }
    }

    /**
     * 获取音频采样率
     */
    public int getAudioSampleRate() {
        try {
            return (int) mk_track_audio_sample_rate.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get audio sample rate", e);
        }
    }

    /**
     * 获取音频通道数
     */
    public int getAudioChannel() {
        try {
            return (int) mk_track_audio_channel.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get audio channel", e);
        }
    }

    /**
     * 获取音频位数，一般为16bit
     */
    public int getAudioSampleBit() {
        try {
            return (int) mk_track_audio_sample_bit.invoke(ptr);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to get audio sample bit", e);
        }
    }

    /**
     * 获取原始指针
     */
    public MemorySegment getPointer() {
        return ptr;
    }

    /**
     * 关闭并释放资源
     */
    public void close() {
        if (delegateTag != null) {
            removeCurrentDelegate();
        }
        unref();
        if (sharedArena != null) {
            sharedArena.close();
        }
    }

    // ==================== 回调接口定义 ====================

    /**
     * 输出frame回调接口
     */
    @FunctionalInterface
    public interface OnMkFrameOut {
        void onFrameOut(MemorySegment userData, MK_FRAME frame);
    }

    /**
     * 用户数据释放回调接口
     */
    @FunctionalInterface
    public interface OnUserDataFree {
        void onUserDataFree(MemorySegment userData);
    }

    /**
     * 用户数据持有者，用于在回调中传递Java对象
     */
    private static class UserDataHolder {
        final Object userData;
        final OnUserDataFree freeFunc;

        UserDataHolder(Object userData, OnUserDataFree freeFunc) {
            this.userData = userData;
            this.freeFunc = freeFunc;
        }
    }
}