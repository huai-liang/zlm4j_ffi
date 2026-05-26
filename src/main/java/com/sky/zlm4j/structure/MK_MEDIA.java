package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public record MK_MEDIA(MemorySegment segment) implements SegmentHolder {

    /**
     * 销毁媒体源
     */
    public  void mk_media_release() {
        try {
            mk_media_release.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 添加音视频track
     */
    public  void mk_media_init_track( MK_TRACK track) {
        try {
            mk_media_init_track.invokeExact(segment, track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_init_track]: " + e.getMessage(), e);
        }
    }

    /**
     * 初始化完成（单track时加快流生成速度）
     */
    public  void mk_media_init_complete() {
        try {
            mk_media_init_complete.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_init_complete]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入frame对象
     * @return 1成功，0失败
     */
    public  int mk_media_input_frame( MK_FRAME frame) {
        try {
            return (int) mk_media_input_frame.invokeExact(segment, frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_input_frame]: " + e.getMessage(), e);
        }
    }
    /**
     * 输入frame对象
     * @return 1成功，0失败
     */
    public  int mk_media_input_frame3( MemorySegment frame) {
        try {
            return (int) mk_media_input_frame.invokeExact(segment, frame);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_input_frame]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入YUV视频数据
     */
    public  void mk_media_input_yuv( MemorySegment[] yuv, int[] linesize, long cts) {
        try {
            mk_media_input_yuv.invokeExact(segment, yuv, linesize, cts);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_input_yuv]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听MediaSource.close()事件
     */
    public  void mk_media_set_on_close(IMKMediaCloseCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_close.invokeExact(segment, cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_close]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听MediaSource.close()事件（带释放回调）
     */
    public  void mk_media_set_on_close2( IMKMediaCloseCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_close2.invokeExact(segment, cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_close2]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器seek请求事件
     */
    public  void mk_media_set_on_seek(IMKSeekEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_seek.invokeExact(segment, cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_seek]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器seek请求事件（带释放回调）
     */
    public  void mk_media_set_on_seek2( IMKSeekEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_seek2.invokeExact(segment, cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_seek2]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器pause请求事件
     */
    public  void mk_media_set_on_pause(IMKPauseEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_pause.invokeExact(segment, cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_pause]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器pause请求事件（带释放回调）
     */
    public  void mk_media_set_on_pause2( IMKPauseEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_pause2.invokeExact(segment, cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_pause2]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器speed请求事件
     */
    public  void mk_media_set_on_speed(IMKSpeedEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_speed.invokeExact(segment, cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_speed]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器speed请求事件（带释放回调）
     */
    public  void mk_media_set_on_speed2( IMKSpeedEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_speed2.invokeExact(segment, cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_speed2]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取总的观看人数
     */
    public  int mk_media_total_reader_count() {
        try {
            return (int) mk_media_total_reader_count.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_total_reader_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置MediaSource注册或注销事件回调函数
     */
    public  void mk_media_set_on_regist( IMKSourceRegisterEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_regist.invokeExact(segment, cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_regist]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置MediaSource注册或注销事件回调函数（带释放回调）
     */
    public  void mk_media_set_on_regist2( IMKSourceRegisterEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_regist2.invokeExact(segment, cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_regist2]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始发送一路ps-rtp流
     */
    public  void mk_media_start_send_rtp( String dstUrl, short dstPort, String ssrc,
                                          int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData, Arena arena) {
        try {
            mk_media_start_send_rtp.invokeExact(segment,
                    writeCString(arena, dstUrl),
                    dstPort,
                    writeCString(arena, ssrc),
                    conType,
                    cb,
                    userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_start_send_rtp]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始发送一路ps-rtp流（带释放回调）
     */
    public  void mk_media_start_send_rtp2( String dstUrl, short dstPort, String ssrc,
                                           int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData,
                                           IMKFreeUserDataCallBack userDataFree, Arena arena) {
        try {
            mk_media_start_send_rtp2.invokeExact(segment,
                    writeCString(arena, dstUrl),
                    dstPort,
                    writeCString(arena, ssrc),
                    conType,
                    cb,
                    userData,
                    userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_start_send_rtp2]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始发送一路ps-rtp流（带配置）
     */
    public  void mk_media_start_send_rtp3( String dstUrl, short dstPort, String ssrc,
                                           int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb,
                                           MemorySegment userData, Arena arena) {
        try {
            mk_media_start_send_rtp3.invokeExact(segment,
                    writeCString(arena, dstUrl),
                    dstPort,
                    writeCString(arena, ssrc),
                    conType,
                    options.getMemorySegment(),
                    cb,
                    userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_start_send_rtp3]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始发送一路ps-rtp流（带配置和释放回调）
     */
    public  void mk_media_start_send_rtp4( String dstUrl, short dstPort, String ssrc,
                                           int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb,
                                           MemorySegment userData, IMKFreeUserDataCallBack userDataFree, Arena arena) {
        try {
            mk_media_start_send_rtp4.invokeExact(segment,
                    writeCString(arena, dstUrl),
                    dstPort,
                    writeCString(arena, ssrc),
                    conType,
                    options.getMemorySegment(),
                    cb,
                    userData,
                    userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_start_send_rtp4]: " + e.getMessage(), e);
        }
    }

    /**
     * 停止某路或全部ps-rtp发送
     * @param ssrc rtp的ssrc，如果为null或空字符串，则停止所有rtp推流
     */
    public  void mk_media_stop_send_rtp( String ssrc) {
        try {
            mk_media_stop_send_rtp.invokeExact(segment, ssrc != null ? ssrc : "");
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_stop_send_rtp]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取所属线程
     */
    public  MK_THREAD mk_media_get_owner_thread(MK_MEDIA media) {
        MemorySegment threadPtr;
        try {
            threadPtr = (MemorySegment) ZLMediaKit.mk_media_get_owner_thread.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_get_owner_thread]: " + e.getMessage(), e);
        }
        return new MK_THREAD(threadPtr);
    }
}
