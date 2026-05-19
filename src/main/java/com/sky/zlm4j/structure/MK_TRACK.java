package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFrameOutCallBack;
import com.sky.zlm4j.core.ZLMediaKit;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_TRACK extends  Struct<MK_TRACK>{
    private MK_TRACK(long ptr) {
        super(ptr);
    }

    public static MK_TRACK of(MemorySegment ptr) {
        return of(ptr, MK_TRACK::new);
    }

    public static MK_TRACK of(long ptr) {
        return of(ptr, MK_TRACK::new);
    }
    /**
     * 创建track对象
     * @param codecId 编码类型，参考 MKCodecXXX 常量
     * @param args 视频或音频参数
     * @return track对象
     */
    public static MK_TRACK mk_track_create(int codecId, CodecArgs args) {
        MemorySegment argsSegment = args != null ? args.getPointer(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result ;
        try {
            result = (MemorySegment) ZLMediaKit.mk_track_create.invokeExact(codecId, argsSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 减引用track对象
     */
    public void mk_track_unref()  {
        try {
            mk_track_unref.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 引用track对象
     * @return 新的track引用对象
     */
    public MK_TRACK mk_track_ref() {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_track_ref.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 获取track编码codec类型
     */
    public int mk_track_codec_id()  {
        try {
            return (int) mk_track_codec_id.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取编码codec名称
     */
    public String mk_track_codec_name() {
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_track_codec_name.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return readCString(result);
    }

    /**
     * 获取比特率信息
     */
    public int mk_track_bit_rate() {
        try {
            return (int) mk_track_bit_rate.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取轨道是否已就绪
     * @return 1: 已就绪，0：未就绪
     */
    public int mk_track_ready() {
        try {
            return (int) mk_track_ready.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取累计帧数
     */
    public long mk_track_frames() {
        try {
            return (long) mk_track_frames.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取时间，单位毫秒
     */
    public long mk_track_duration() {
        try {
            return (long) mk_track_duration.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 监听frame输出事件
     * @param cb frame输出回调
     * @param userData 用户数据指针
     * @return tag，用于取消监听
     */
    public MemorySegment mk_track_add_delegate(IMKFrameOutCallBack  cb, MemorySegment userData) {
        try {
            return (MemorySegment) mk_track_add_delegate.invokeExact(MemorySegment.ofAddress(ptr), cb.toUpcall(SHARED_ARENA), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 取消frame输出事件监听
     * @param tag addDelegate返回值
     */
    public void mk_track_del_delegate(MemorySegment tag) {
        try {
            mk_track_del_delegate.invokeExact(MemorySegment.ofAddress(ptr), tag);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入frame到track
     * @param frame frame对象
     */
    public void mk_track_input_frame(MK_FRAME frame) {
        try {
            mk_track_input_frame.invokeExact(MemorySegment.ofAddress(ptr), frame.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * track是否为视频
     * @return 1: 视频，0: 音频
     */
    public int mk_track_is_video() {
        try {
            return (int) mk_track_is_video.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取视频宽度
     */
    public int mk_track_video_width() {
        try {
            return (int) mk_track_video_width.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取视频高度
     */
    public int mk_track_video_height() {
        try {
            return (int) mk_track_video_height.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取视频帧率
     */
    public int mk_track_video_fps() {
        try {
            return (int) mk_track_video_fps.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取视频累计关键帧数
     */
    public long mk_track_video_key_frames() {
        try {
            return (long) mk_track_video_key_frames.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取视频GOP关键帧间隔
     */
    public int mk_track_video_gop_size() {
        try {
            return (int) mk_track_video_gop_size.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取视频累计关键帧间隔(毫秒)
     */
    public int mk_track_video_gop_interval_ms() {
        try {
            return (int) mk_track_video_gop_interval_ms.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取音频采样率
     */
    public int mk_track_audio_sample_rate() {
        try {
            return (int) mk_track_audio_sample_rate.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取音频通道数
     */
    public int mk_track_audio_channel() {
        try {
            return (int) mk_track_audio_channel.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取音频位数，一般为16bit
     */
    public int mk_track_audio_sample_bit() {
        try {
            return (int) mk_track_audio_sample_bit.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

}