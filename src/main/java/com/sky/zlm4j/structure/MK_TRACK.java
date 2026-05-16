package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFrameOutCallBack;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_TRACK {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    // 使用 long 存储指针，避免 MemorySegment 对象
    private final long ptr;
    private MK_TRACK(long ptr) {
        this.ptr = ptr;
    }
    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }
    public static MK_TRACK of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_TRACK(ptr.address());
    }


    /**
     * 创建track对象
     * @param codecId 编码类型，参考 MKCodecXXX 常量
     * @param args 视频或音频参数
     * @return track对象
     */
    public static MK_TRACK mk_track_create(int codecId, CodecArgs args) throws Throwable {
        MemorySegment argsSegment = args != null ? args.getPointer(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_track_create.invokeExact(codecId, argsSegment);
        return of(result);
    }

    /**
     * 减引用track对象
     */
    public void mk_track_unref() throws Throwable {
        mk_track_unref.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 引用track对象
     * @return 新的track引用对象
     */
    public MK_TRACK mk_track_ref() throws Throwable {
        MemorySegment result = (MemorySegment) mk_track_ref.invokeExact(MemorySegment.ofAddress(ptr));
        return of(result);
    }

    /**
     * 获取track编码codec类型
     */
    public int mk_track_codec_id() throws Throwable {
        return (int) mk_track_codec_id.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取编码codec名称
     */
    public String mk_track_codec_name() throws Throwable {
        MemorySegment result = (MemorySegment) mk_track_codec_name.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取比特率信息
     */
    public int mk_track_bit_rate() throws Throwable {
        return (int) mk_track_bit_rate.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取轨道是否已就绪
     * @return 1: 已就绪，0：未就绪
     */
    public int mk_track_ready() throws Throwable {
        return (int) mk_track_ready.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取累计帧数
     */
    public long mk_track_frames() throws Throwable {
        return (long) mk_track_frames.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取时间，单位毫秒
     */
    public long mk_track_duration() throws Throwable {
        return (long) mk_track_duration.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 监听frame输出事件
     * @param cb frame输出回调
     * @param userData 用户数据指针
     * @return tag，用于取消监听
     */
    public MemorySegment mk_track_add_delegate(IMKFrameOutCallBack  cb, MemorySegment userData) throws Throwable {
        return (MemorySegment) mk_track_add_delegate.invokeExact(MemorySegment.ofAddress(ptr), cb.toUpcall(SHARED_ARENA), userData);
    }

    /**
     * 取消frame输出事件监听
     * @param tag addDelegate返回值
     */
    public void mk_track_del_delegate(MemorySegment tag) throws Throwable {
        mk_track_del_delegate.invokeExact(MemorySegment.ofAddress(ptr), tag);
    }

    /**
     * 输入frame到track
     * @param frame frame对象
     */
    public void mk_track_input_frame(MK_FRAME frame) throws Throwable {
        mk_track_input_frame.invokeExact(MemorySegment.ofAddress(ptr), frame.getPointer());
    }

    /**
     * track是否为视频
     * @return 1: 视频，0: 音频
     */
    public int mk_track_is_video() throws Throwable {
        return (int) mk_track_is_video.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取视频宽度
     */
    public int mk_track_video_width() throws Throwable {
        return (int) mk_track_video_width.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取视频高度
     */
    public int mk_track_video_height() throws Throwable {
        return (int) mk_track_video_height.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取视频帧率
     */
    public int mk_track_video_fps() throws Throwable {
        return (int) mk_track_video_fps.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取视频累计关键帧数
     */
    public long mk_track_video_key_frames() throws Throwable {
        return (long) mk_track_video_key_frames.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取视频GOP关键帧间隔
     */
    public int mk_track_video_gop_size() throws Throwable {
        return (int) mk_track_video_gop_size.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取视频累计关键帧间隔(毫秒)
     */
    public int mk_track_video_gop_interval_ms() throws Throwable {
        return (int) mk_track_video_gop_interval_ms.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取音频采样率
     */
    public int mk_track_audio_sample_rate() throws Throwable {
        return (int) mk_track_audio_sample_rate.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取音频通道数
     */
    public int mk_track_audio_channel() throws Throwable {
        return (int) mk_track_audio_channel.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取音频位数，一般为16bit
     */
    public int mk_track_audio_sample_bit() throws Throwable {
        return (int) mk_track_audio_sample_bit.invokeExact(MemorySegment.ofAddress(ptr));
    }

}