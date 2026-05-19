package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_MEDIA extends  Struct<MK_MEDIA>{

    private MK_MEDIA(long ptr) {
        super(ptr);
    }

    public static MK_MEDIA of(MemorySegment ptr) {
        return of(ptr, MK_MEDIA::new);
    }

    public static MK_MEDIA of(long ptr) {
        return of(ptr, MK_MEDIA::new);
    }

    /**
     * 创建一个媒体源
     *
     * @param vhost       虚拟主机名，一般为__defaultVhost__
     * @param app         应用名，推荐为live
     * @param stream      流id，例如camera
     * @param duration    时长(单位秒)，直播则为0
     * @param hls_enabled 是否生成hls
     * @param mp4_enabled 是否生成mp4
     * @return 对象指针
     */
    public static MK_MEDIA mk_media_create(String vhost, String app, String stream, float duration, int hls_enabled, int mp4_enabled) {
        try( Arena arena = Arena.ofConfined();) {
            MemorySegment ptr = (MemorySegment) mk_media_create.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    duration,
                    hls_enabled,
                    mp4_enabled
            );
            return new MK_MEDIA(ptr.address());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create media", e);
        }
    }

    /**
     * 创建一个媒体源
     *
     * @param vhost    虚拟主机名，一般为__defaultVhost__
     * @param app      应用名，推荐为live
     * @param stream   流id，例如camera
     * @param duration 时长(单位秒)，直播则为0
     * @param option   ProtocolOption相关配置
     * @return 对象指针
     */
    public static MK_MEDIA mk_media_create2(String vhost, String app, String stream, float duration, MK_INI option) {
        try( Arena arena = Arena.ofConfined();) {
            MemorySegment ptr = (MemorySegment) mk_media_create2.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    duration,
                    option.getPointer()
            );
            return new MK_MEDIA(ptr.address());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create media", e);
        }
    }

    /**
     * 销毁媒体源
     */
    public void mk_media_release()  {
        try {
            mk_media_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 添加音视频track
     *
     * @param track mk_track对象，音视频轨道
     */
    public void mk_media_init_track(MK_TRACK track)  {
        try {
            mk_media_init_track.invokeExact(MemorySegment.ofAddress(ptr), track.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 添加视频轨道（已废弃，请改用mk_media_init_track）
     */
    public int mk_media_init_video(int codec_id, int width, int height, float fps, int bit_rate)  {
        try {
            return (int) mk_media_init_video.invokeExact(MemorySegment.ofAddress(ptr), codec_id, width, height, fps, bit_rate);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 添加音频轨道（已废弃，请改用mk_media_init_track）
     */
    public int mk_media_init_audio(int codec_id, int sample_rate, int channels, int sample_bit)  {
        try {
            return (int) mk_media_init_audio.invokeExact(MemorySegment.ofAddress(ptr), codec_id, sample_rate, channels, sample_bit);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 初始化完成（单track时加快流生成速度）
     */
    public void mk_media_init_complete()  {
        try {
            mk_media_init_complete.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入frame对象
     *
     * @param frame 帧对象
     * @return 1成功，0失败
     */
    public int mk_media_input_frame(MK_FRAME frame)  {
        try {
            return (int) mk_media_input_frame.invokeExact(MemorySegment.ofAddress(ptr), frame.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入单帧H264视频（已废弃，请改用mk_media_input_frame）
     */
    public int mk_media_input_h264(MemorySegment data, int len, long dts, long pts)  {
        try {
            return (int) mk_media_input_h264.invokeExact(MemorySegment.ofAddress(ptr), data, len, dts, pts);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入单帧H265视频（已废弃，请改用mk_media_input_frame）
     */
    public int mk_media_input_h265(MemorySegment data, int len, long dts, long pts)  {
        try {
            return (int) mk_media_input_h265.invokeExact(MemorySegment.ofAddress(ptr), data, len, dts, pts);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入YUV视频数据
     */
    public void mk_media_input_yuv(MemorySegment[] yuv, int[] linesize, long cts)  {
        try {
            mk_media_input_yuv.invokeExact(MemorySegment.ofAddress(ptr), yuv, linesize, cts);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入单帧AAC音频（已废弃，请改用mk_media_input_frame）
     */
    public int mk_media_input_aac(MemorySegment data, int len, long dts, MemorySegment adts)  {
        try {
            return (int) mk_media_input_aac.invokeExact(MemorySegment.ofAddress(ptr), data, len, dts, adts);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入单帧PCM音频（需要ENABLE_FAAC编译）
     */
    public int mk_media_input_pcm(MemorySegment data, int len, long pts)  {
        try {
            return (int) mk_media_input_pcm.invokeExact(MemorySegment.ofAddress(ptr), data, len, pts);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 输入单帧OPUS/G711音频（已废弃，请改用mk_media_input_frame）
     */
    public int mk_media_input_audio(MemorySegment data, int len, long dts)  {
        try {
            return (int) mk_media_input_audio.invokeExact(MemorySegment.ofAddress(ptr), data, len, dts);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 监听MediaSource.close()事件
     */
    public void mk_media_set_on_close(IMKMediaCloseCallBack cb, MemorySegment userData)  {
        try {
            mk_media_set_on_close.invokeExact(MemorySegment.ofAddress(ptr), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void mk_media_set_on_close2(IMKMediaCloseCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        try {
            mk_media_set_on_close2.invokeExact(MemorySegment.ofAddress(ptr), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 监听播放器seek请求事件
     */
    public void mk_media_set_on_seek(IMKSeekEventCallBack cb, MemorySegment userData)  {
        try {
            mk_media_set_on_seek.invokeExact(MemorySegment.ofAddress(ptr), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void mk_media_set_on_seek2(IMKSeekEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        try {
            mk_media_set_on_seek2.invokeExact(ptr, cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 监听播放器pause请求事件
     */
    public void mk_media_set_on_pause(IMKPauseEventCallBack cb, MemorySegment userData)  {
        try {
            mk_media_set_on_pause.invokeExact(MemorySegment.ofAddress(ptr), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void mk_media_set_on_pause2(IMKPauseEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        try {
            mk_media_set_on_pause2.invokeExact(MemorySegment.ofAddress(ptr), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 监听播放器speed请求事件
     */
    public void mk_media_set_on_speed(IMKSpeedEventCallBack cb, MemorySegment userData)  {
        try {
            mk_media_set_on_speed.invokeExact(MemorySegment.ofAddress(ptr), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void mk_media_set_on_speed2(IMKSpeedEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        try {
            mk_media_set_on_speed2.invokeExact(MemorySegment.ofAddress(ptr), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取总的观看人数
     */
    public int mk_media_total_reader_count()  {
        try {
            return (int) mk_media_total_reader_count.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 设置MediaSource注册或注销事件回调函数
     */
    public void mk_media_set_on_regist(IMKSourceRegisterEventCallBack cb, MemorySegment userData)  {
        try {
            mk_media_set_on_regist.invokeExact(MemorySegment.ofAddress(ptr), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void mk_media_set_on_regist2(IMKSourceRegisterEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        try {
            mk_media_set_on_regist2.invokeExact(MemorySegment.ofAddress(ptr), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 开始发送一路ps-rtp流
     */
    public void mk_media_start_send_rtp(String dstUrl, short dstPort, String ssrc, int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData)  {
        Arena arena = Arena.ofConfined();
            try {
                mk_media_start_send_rtp.invokeExact(MemorySegment.ofAddress(ptr),
                        writeCString(arena, dstUrl),
                        dstPort,
                        writeCString(arena, ssrc),
                        conType,
                        cb,
                        userData);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            } finally {
                arena.close();
            }
    }

    public void mk_media_start_send_rtp2(String dstUrl, short dstPort, String ssrc, int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        Arena arena = Arena.ofConfined();
            try {
                mk_media_start_send_rtp2.invokeExact(MemorySegment.ofAddress(ptr),
                        writeCString(arena, dstUrl),
                        dstPort,
                        writeCString(arena, ssrc),
                        conType,
                        cb,
                        userData,
                        userDataFree);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            } finally {
                arena.close();
            }
    }

    public void mk_media_start_send_rtp3(String dstUrl, short dstPort, String ssrc, int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb, MemorySegment userData)  {
        Arena arena = Arena.ofConfined();
            try {
                mk_media_start_send_rtp3.invokeExact(MemorySegment.ofAddress(ptr),
                        writeCString(arena, dstUrl),
                        dstPort,
                        writeCString(arena, ssrc),
                        conType,
                        options.getPointer(),
                        cb,
                        userData);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            } finally {
                arena.close();
            }
    }

    public void mk_media_start_send_rtp4(String dstUrl, short dstPort, String ssrc, int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        Arena arena = Arena.ofConfined();
        try {

            mk_media_start_send_rtp4.invokeExact(MemorySegment.ofAddress(ptr),
                    writeCString(arena, dstUrl),
                    dstPort,
                    writeCString(arena, ssrc),
                    conType,
                    options.getPointer(),
                    cb,
                    userData,
                    userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        } finally {
            arena.close();
        }
    }

    /**
     * 停止某路或全部ps-rtp发送
     *
     * @param ssrc rtp的ssrc，如果为null或空字符串，则停止所有rtp推流
     */
    public void mk_media_stop_send_rtp(String ssrc)  {
        try {
            mk_media_stop_send_rtp.invokeExact(MemorySegment.ofAddress(ptr), ssrc != null ? ssrc : "");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取所属线程
     */
    public MK_THREAD mk_media_get_owner_thread()  {
        MemorySegment threadPtr = null;
        try {
            threadPtr = (MemorySegment) ZLMediaKit.mk_media_get_owner_thread.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return MK_THREAD.of(threadPtr);
    }


}