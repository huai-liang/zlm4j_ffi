package com.sky.zlm4j.core;


import com.sky.zlm4j.callback.*;
import com.sky.zlm4j.config.CodecArgs;
import com.sky.zlm4j.structure.*;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.utf8Length;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public final class ZLMApi {

    private static final Arena CALLBACK_ARENA = Arena.ofShared();

    //================================================MK_TRACK========================================
    /**
     * 创建track对象
     * @param codecId 编码类型，参考 MKCodecXXX 常量
     * @param args 视频或音频参数
     * @return track对象
     */
    public static MK_TRACK mk_track_create(int codecId, CodecArgs args) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_track_create(codecId, args, arena);
        }
    }

    static MK_TRACK mk_track_create(int codecId, CodecArgs args,Arena arena) {
        MemorySegment result;
        try {
            MemorySegment argsSegment = MemorySegment.NULL;
            if (args != null) {
                argsSegment = arena.allocate(CodecArgs.byteSize());
                args.writeTo(argsSegment);
            }
            result = (MemorySegment) mk_track_create.invokeExact(codecId, argsSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_create]: " + e.getMessage(), e);
        }
        return new MK_TRACK(result);
    }

    /**
     * 减引用track对象
     */
    public static void mk_track_unref(MK_TRACK track) {
        try {
            mk_track_unref.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_unref]: " + e.getMessage(), e);
        }
    }

    /**
     * 引用track对象
     * @return 新的track引用对象
     */
    public static MK_TRACK mk_track_ref(MK_TRACK track) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_track_ref.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_ref]: " + e.getMessage(), e);
        }
        return new MK_TRACK(result);
    }

    /**
     * 获取track编码codec类型
     */
    public static int mk_track_codec_id(MK_TRACK track) {
        try {
            return (int) mk_track_codec_id.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_codec_id]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取编码codec名称
     */
    public static String mk_track_codec_name(MK_TRACK track) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_track_codec_name.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_codec_name]: " + e.getMessage(), e);
        }
        return readCString(result);
    }

    /**
     * 获取比特率信息
     */
    public static int mk_track_bit_rate(MK_TRACK track) {
        try {
            return (int) mk_track_bit_rate.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_bit_rate]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取轨道是否已就绪
     * @return 1: 已就绪，0：未就绪
     */
    public static int mk_track_ready(MK_TRACK track) {
        try {
            return (int) mk_track_ready.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_ready]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取累计帧数
     */
    public static long mk_track_frames(MK_TRACK track) {
        try {
            return (long) mk_track_frames.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_frames]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取时间，单位毫秒
     */
    public static long mk_track_duration(MK_TRACK track) {
        try {
            return (long) mk_track_duration.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_duration]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听frame输出事件
     * @param cb frame输出回调
     * @param userData 用户数据指针
     * @return tag，用于取消监听
     */
    public static MemorySegment mk_track_add_delegate(MK_TRACK track, IMKFrameOutCallBack cb, MemorySegment userData) {
        return mk_track_add_delegate(track, cb, userData, CALLBACK_ARENA);
    }

    static MemorySegment mk_track_add_delegate(MK_TRACK track, IMKFrameOutCallBack cb, MemorySegment userData, Arena arena) {
        try {
            return (MemorySegment) mk_track_add_delegate.invokeExact(track.getMemorySegment(), cb.toUpcall(arena), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_add_delegate]: " + e.getMessage(), e);
        }
    }

    /**
     * 取消frame输出事件监听
     * @param tag addDelegate返回值
     */
    public static void mk_track_del_delegate(MK_TRACK track, MemorySegment tag) {
        try {
            mk_track_del_delegate.invokeExact(track.getMemorySegment(), tag);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_del_delegate]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入frame到track
     * @param frame frame对象
     */
    public static void mk_track_input_frame(MK_TRACK track, MK_FRAME frame) {
        try {
            mk_track_input_frame.invokeExact(track.getMemorySegment(), frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_input_frame]: " + e.getMessage(), e);
        }
    }

    /**
     * track是否为视频
     * @return 1: 视频，0: 音频
     */
    public static int mk_track_is_video(MK_TRACK track) {
        try {
            return (int) mk_track_is_video.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_is_video]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取视频宽度
     */
    public static int mk_track_video_width(MK_TRACK track) {
        try {
            return (int) mk_track_video_width.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_video_width]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取视频高度
     */
    public static int mk_track_video_height(MK_TRACK track) {
        try {
            return (int) mk_track_video_height.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_video_height]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取视频帧率
     */
    public static int mk_track_video_fps(MK_TRACK track) {
        try {
            return (int) mk_track_video_fps.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_video_fps]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取视频累计关键帧数
     */
    public static long mk_track_video_key_frames(MK_TRACK track) {
        try {
            return (long) mk_track_video_key_frames.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_video_key_frames]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取视频GOP关键帧间隔
     */
    public static int mk_track_video_gop_size(MK_TRACK track) {
        try {
            return (int) mk_track_video_gop_size.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_video_gop_size]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取视频累计关键帧间隔(毫秒)
     */
    public static int mk_track_video_gop_interval_ms(MK_TRACK track) {
        try {
            return (int) mk_track_video_gop_interval_ms.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_video_gop_interval_ms]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取音频采样率
     */
    public static int mk_track_audio_sample_rate(MK_TRACK track) {
        try {
            return (int) mk_track_audio_sample_rate.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_audio_sample_rate]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取音频通道数
     */
    public static int mk_track_audio_channel(MK_TRACK track) {
        try {
            return (int) mk_track_audio_channel.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_audio_channel]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取音频位数，一般为16bit
     */
    public static int mk_track_audio_sample_bit(MK_TRACK track) {
        try {
            return (int) mk_track_audio_sample_bit.invokeExact(track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_track_audio_sample_bit]: " + e.getMessage(), e);
        }
    }


    //===============================================MK_TIMER==============================================
    /**
     * 销毁和取消定时器
     */
    public static void mk_timer_release(MK_TIMER ptr) {
        try {
            mk_timer_release.invokeExact(ptr.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_timer_release]: " + e.getMessage(), e);
        }
    }


    //=================================================MK_THREAD_POOL===========================================
    /**
     * 创建线程池
     * @param name 线程池名称，方便调试
     * @param nThread 线程个数，0时为cpu个数
     * @param priority 线程优先级: 0=LOWEST, 1=LOW, 2=NORMAL, 3=HIGH, 4=HIGHEST
     * @return 线程池对象
     */
    public static MK_THREAD_POOL mk_thread_pool_create(String name, long nThread, int priority) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_thread_pool_create(name, nThread, priority, arena);
        }
    }

    static MK_THREAD_POOL mk_thread_pool_create(String name, long nThread, int priority, Arena arena) {
        MemorySegment nameSegment = writeCString(arena, name);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_thread_pool_create.invokeExact(nameSegment, nThread, priority);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_thread_pool_create]: " + e.getMessage(), e);
        }
        return new MK_THREAD_POOL(result);
    }

    /**
     * 销毁线程池
     * @return 0:成功
     */
    public static int mk_thread_pool_release(MK_THREAD_POOL mk_thread_pool) {
        try {
            return (int) mk_thread_pool_release.invokeExact(mk_thread_pool.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_thread_pool_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_THREAD====================================
    /**
     * 获取tcp会话对象所在事件线程
     * @param session tcp会话对象
     * @return 对象所在事件线程
     */
    public static MK_THREAD mk_thread_from_tcp_session(MK_TCP_SESSION session) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_thread_from_tcp_session.invokeExact(session.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_thread_from_tcp_session]: " + e.getMessage(), e);
        }
        return new MK_THREAD(result);
    }

    /**
     * 获取tcp客户端对象所在事件线程
     * @param client tcp客户端
     * @return 对象所在事件线程
     */
    public static MK_THREAD mk_thread_from_tcp_client(MK_TCP_CLIENT client) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_thread_from_tcp_client.invokeExact(client.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_thread_from_tcp_client]: " + e.getMessage(), e);
        }
        return new MK_THREAD(result);
    }

    /**
     * 根据负载均衡算法，从事件线程池中随机获取一个事件线程
     * 如果在事件线程内执行此函数将返回本事件线程
     * @return 事件线程
     */
    public static MK_THREAD mk_thread_from_pool() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_thread_from_pool.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException("[mk_thread_from_pool]: " + e.getMessage(), e);
        }
        return new MK_THREAD(result);
    }

    /**
     * 根据负载均衡算法，从后台线程池中随机获取一个线程
     * 后台线程用于dns解析、mp4点播时的文件解复用
     * @return 后台线程
     */
    public static MK_THREAD mk_thread_from_pool_work() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_thread_from_pool_work.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException("[mk_thread_from_pool_work]: " + e.getMessage(), e);
        }
        return new MK_THREAD(result);
    }

    /**
     * 切换到事件线程并异步执行
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public static void mk_async_do(MK_THREAD mk_thread, IMKAsyncCallBack cb, MemorySegment userData) {
        mk_async_do(mk_thread, cb, userData, CALLBACK_ARENA);
    }

    static void mk_async_do(MK_THREAD mk_thread, IMKAsyncCallBack cb, MemorySegment userData, Arena arena) {
        try {
            mk_async_do.invokeExact(mk_thread.getMemorySegment(), cb.toUpcall(arena), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_async_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 切换到事件线程并延时执行
     * @param ms 延时时间，单位毫秒
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public static void mk_async_do_delay(MK_THREAD mk_thread, long ms, IMKAsyncCallBack cb, MemorySegment userData) {
        mk_async_do_delay(mk_thread, ms, cb, userData, CALLBACK_ARENA);
    }

    static void mk_async_do_delay(MK_THREAD mk_thread, long ms, IMKAsyncCallBack cb, MemorySegment userData, Arena arena) {
        try {
            mk_async_do_delay.invokeExact(mk_thread.getMemorySegment(), ms, cb.toUpcall(arena), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_async_do_delay]: " + e.getMessage(), e);
        }
    }

    /**
     * 切换到事件线程并同步执行
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public static void mk_sync_do(MK_THREAD mk_thread, IMKAsyncCallBack cb, MemorySegment userData) {
        mk_sync_do(mk_thread, cb, userData, CALLBACK_ARENA);
    }

    static void mk_sync_do(MK_THREAD mk_thread, IMKAsyncCallBack cb, MemorySegment userData, Arena arena) {
        try {
            mk_sync_do.invokeExact(mk_thread.getMemorySegment(), cb.toUpcall(arena), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sync_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 创建定时器
     * @param delayMs 执行延时，单位毫秒
     * @param cb 回调函数，返回下一次触发延时(单位毫秒)，返回0则不再重复
     * @param userData 用户数据指针
     * @return 定时器对象
     */
    public static MK_TIMER mk_timer_create(MK_THREAD mk_thread, long delayMs, IMKTimerCallBack cb, MemorySegment userData) {
        return mk_timer_create(mk_thread, delayMs, cb, userData, CALLBACK_ARENA);
    }

    static MK_TIMER mk_timer_create(MK_THREAD mk_thread, long delayMs, IMKTimerCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_timer_create.invokeExact(
                    mk_thread.getMemorySegment(), delayMs, cb.toUpcall(arena), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_timer_create]: " + e.getMessage(), e);
        }
        return new MK_TIMER(result);
    }

    /**
     * 从线程池获取一个线程
     * @param pool 线程池
     * @return 线程
     */
    public static MK_THREAD mk_thread_from_thread_pool(MK_THREAD_POOL pool) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_thread_from_thread_pool.invokeExact(pool.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_thread_from_thread_pool]: " + e.getMessage(), e);
        }
        return new MK_THREAD(result);
    }


    //==============================================MK_TCP_SESSION_REF====================================
    /**
     * 删除强引用
     */
    public static void mk_tcp_session_ref_release(MK_TCP_SESSION_REF sessionRef) {
        try {
            mk_tcp_session_ref_release.invokeExact(sessionRef.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_ref_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 根据强引用获取MK_TCP_SESSION对象
     */
    public static MK_TCP_SESSION mk_tcp_session_from_ref(MK_TCP_SESSION_REF sessionRef) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_tcp_session_from_ref.invokeExact(sessionRef.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_from_ref]: " + e.getMessage(), e);
        }
        return new MK_TCP_SESSION(result);
    }


    //==============================================MK_TCP_SESSION====================================
    /**
     * 获取对端IP地址
     * @param sockInfo Socket信息对象
     * @param buf 缓冲区
     * @return IP地址字符串
     */
    public static String mk_sock_info_peer_ip(MK_SOCK_INFO sockInfo, char[] buf) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_sock_info_peer_ip(sockInfo, buf, arena);
        }
    }

    static String mk_sock_info_peer_ip(MK_SOCK_INFO sockInfo, char[] buf,Arena arena) {
        if (buf == null) {
            return null;
        }
        MemorySegment bufSegment = arena.allocate(buf.length);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(sockInfo.getMemorySegment(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_peer_ip]: " + e.getMessage(), e);
        }
        return readCString(result);
    }

    /**
     * 获取本地IP地址
     * @param sockInfo Socket信息对象
     * @param buf 缓冲区
     * @return IP地址字符串
     */
    public static String mk_sock_info_local_ip(MK_SOCK_INFO sockInfo, char[] buf) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_sock_info_local_ip(sockInfo, buf, arena);
        }
    }

    static String mk_sock_info_local_ip(MK_SOCK_INFO sockInfo, char[] buf,Arena arena) {
        if (buf == null) {
            return null;
        }
        MemorySegment bufSegment = arena.allocate(buf.length);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_sock_info_local_ip.invokeExact(sockInfo.getMemorySegment(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_local_ip]: " + e.getMessage(), e);
        }
        return readCString(result);
    }

    /**
     * 获取对端端口号
     */
    public static short mk_sock_info_peer_port(MK_SOCK_INFO sockInfo) {
        try {
            return (short) mk_sock_info_peer_port.invokeExact(sockInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_peer_port]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取本地端口号
     */
    public static short mk_sock_info_local_port(MK_SOCK_INFO sockInfo) {
        try {
            return (short) mk_sock_info_local_port.invokeExact(sockInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_local_port]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取SockInfo对象指针
     */
    public static MK_SOCK_INFO mk_tcp_session_get_sock_info(MK_TCP_SESSION session) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_tcp_session_get_sock_info.invokeExact(session.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_get_sock_info]: " + e.getMessage(), e);
        }
        return new MK_SOCK_INFO(result);
    }

    /**
     * 安全关闭会话
     * @param err 错误代码
     * @param errMsg 错误提示
     */
    public static void mk_tcp_session_shutdown(MK_TCP_SESSION session, int err, String errMsg) {
        try (Arena arena = Arena.ofConfined()) {
            mk_tcp_session_shutdown(session, err, errMsg, arena);
        }
    }

    static void mk_tcp_session_shutdown(MK_TCP_SESSION session, int err, String errMsg, Arena arena) {
        MemorySegment errMsgSegment = writeCString(arena, errMsg);
        try {
            mk_tcp_session_shutdown.invokeExact(session.getMemorySegment(), err, errMsgSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_shutdown]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送数据（当前线程需为网络线程，否则不保证线程安全）
     * @param data 数据
     * @param len 数据长度
     */
    public static void mk_tcp_session_send(MK_TCP_SESSION session, String data, int len) {
        try (Arena arena = Arena.ofConfined()) {
            mk_tcp_session_send(session, data, len, arena);
        }
    }

    static void mk_tcp_session_send(MK_TCP_SESSION session, String data, int len, Arena arena) {
        MemorySegment dataSegment = writeCString(arena, data);
        try {
            mk_tcp_session_send.invokeExact(session.getMemorySegment(), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_send]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送buffer数据
     * @param buffer buffer对象
     */
    public static void mk_tcp_session_send_buffer(MK_TCP_SESSION session, MK_BUFFER buffer) {
        try {
            mk_tcp_session_send_buffer.invokeExact(session.getMemorySegment(), buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_send_buffer]: " + e.getMessage(), e);
        }
    }

    /**
     * 安全发送数据（自动切换到网络线程）
     * @param data 数据
     * @param len 数据长度
     */
    public static void mk_tcp_session_send_safe(MK_TCP_SESSION session, String data, int len) {
        try (Arena arena = Arena.ofConfined()) {
            mk_tcp_session_send_safe(session, data, len, arena);
        }
    }

    static void mk_tcp_session_send_safe(MK_TCP_SESSION session, String data, int len, Arena arena) {
        MemorySegment dataSegment = writeCString(arena, data);
        try {
            mk_tcp_session_send_safe.invokeExact(session.getMemorySegment(), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_send_safe]: " + e.getMessage(), e);
        }
    }

    /**
     * 安全发送buffer数据（自动切换到网络线程）
     * @param buffer buffer对象
     */
    public static void mk_tcp_session_send_buffer_safe(MK_TCP_SESSION session, MK_BUFFER buffer) {
        try {
            mk_tcp_session_send_buffer_safe.invokeExact(session.getMemorySegment(), buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_send_buffer_safe]: " + e.getMessage(), e);
        }
    }

    /**
     * 附着用户数据
     * @param userData 用户数据指针
     */
    public static void mk_tcp_session_set_user_data(MK_TCP_SESSION session, MemorySegment userData) {
        try {
            mk_tcp_session_set_user_data.invokeExact(session.getMemorySegment(), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_set_user_data]: " + e.getMessage(), e);
        }
    }

    /**
     * 附着用户数据（带释放回调）
     * @param userData 用户数据指针
     * @param freeCb 释放回调
     */
    public static void mk_tcp_session_set_user_data2(MK_TCP_SESSION session, MemorySegment userData, IMKFreeUserDataCallBack freeCb) {
        mk_tcp_session_set_user_data2(session, userData, freeCb, CALLBACK_ARENA);
    }

    static void mk_tcp_session_set_user_data2(MK_TCP_SESSION session, MemorySegment userData, IMKFreeUserDataCallBack freeCb, Arena arena) {
        try {
            mk_tcp_session_set_user_data2.invokeExact(session.getMemorySegment(), userData, freeCb.toUpcall(arena));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_set_user_data2]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取用户数据
     */
    public static MemorySegment mk_tcp_session_get_user_data(MK_TCP_SESSION session) {
        try {
            return (MemorySegment) mk_tcp_session_get_user_data.invokeExact(session.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_get_user_data]: " + e.getMessage(), e);
        }
    }

    /**
     * 创建强引用
     * @return 强引用对象
     */
    public static MK_TCP_SESSION_REF mk_tcp_session_ref_from(MK_TCP_SESSION session) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_tcp_session_ref_from.invokeExact(session.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_session_ref_from]: " + e.getMessage(), e);
        }
        return new MK_TCP_SESSION_REF(result);
    }


    //==============================================MK_TCP_CLIENT====================================
    /**
     * 获取SockInfo对象指针
     */
    public static MK_SOCK_INFO mk_tcp_client_get_sock_info(MK_TCP_CLIENT client) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_tcp_client_get_sock_info.invokeExact(client.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_get_sock_info]: " + e.getMessage(), e);
        }
        return new MK_SOCK_INFO(result);
    }

    /**
     * 释放TCP客户端
     */
    public static void mk_tcp_client_release(MK_TCP_CLIENT client) {
        try {
            mk_tcp_client_release.invokeExact(client.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 发起连接
     * @param host 服务器ip或域名
     * @param port 服务器端口号
     * @param timeOutSec 超时时间（秒）
     */
    public static void mk_tcp_client_connect(MK_TCP_CLIENT client, String host, short port, float timeOutSec) {
        try (Arena arena = Arena.ofConfined()) {
            mk_tcp_client_connect(client, host, port, timeOutSec, arena);
        }
    }

    static void mk_tcp_client_connect(MK_TCP_CLIENT client, String host, short port, float timeOutSec, Arena arena) {
        MemorySegment hostSegment = writeCString(arena, host);
        try {
            mk_tcp_client_connect.invokeExact(client.getMemorySegment(), hostSegment, port, timeOutSec);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_connect]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送数据（需确保在网络线程内调用）
     * @param data 数据
     * @param len 数据长度，为0时内部通过strlen获取
     */
    public static void mk_tcp_client_send(MK_TCP_CLIENT client, String data, int len) {
        try (Arena arena = Arena.ofConfined()) {
            mk_tcp_client_send(client, data, len, arena);
        }
    }

    static void mk_tcp_client_send(MK_TCP_CLIENT client, String data, int len, Arena arena) {
        MemorySegment dataSegment = writeCString(arena, data);
        try {
            mk_tcp_client_send.invokeExact(client.getMemorySegment(), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_send]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送buffer数据
     * @param buffer buffer对象
     */
    public static void mk_tcp_client_send_buffer(MK_TCP_CLIENT client, MK_BUFFER buffer) {
        try {
            mk_tcp_client_send_buffer.invokeExact(client.getMemorySegment(), buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_send_buffer]: " + e.getMessage(), e);
        }
    }

    /**
     * 安全发送数据（自动切换到网络线程）
     * @param data 数据
     * @param len 数据长度
     */
    public static void mk_tcp_client_send_safe(MK_TCP_CLIENT client, String data, int len) {
        try (Arena arena = Arena.ofConfined()) {
            mk_tcp_client_send_safe(client, data, len, arena);
        }
    }

    static void mk_tcp_client_send_safe(MK_TCP_CLIENT client, String data, int len, Arena arena) {
        MemorySegment dataSegment = writeCString(arena, data);
        try {
            mk_tcp_client_send_safe.invokeExact(client.getMemorySegment(), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_send_safe]: " + e.getMessage(), e);
        }
    }

    /**
     * 安全发送buffer数据（自动切换到网络线程）
     * @param buffer buffer对象
     */
    public static void mk_tcp_client_send_buffer_safe(MK_TCP_CLIENT client, MK_BUFFER buffer) {
        try {
            mk_tcp_client_send_buffer_safe.invokeExact(client.getMemorySegment(), buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_send_buffer_safe]: " + e.getMessage(), e);
        }
    }

    /**
     * 附着用户数据
     * @param userData 用户数据指针
     */
    public static void mk_tcp_client_set_user_data(MK_TCP_CLIENT client, MemorySegment userData) {
        try {
            mk_tcp_client_set_user_data.invokeExact(client.getMemorySegment(), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_set_user_data]: " + e.getMessage(), e);
        }
    }

    /**
     * 附着用户数据（带释放回调）
     * @param userData 用户数据指针
     * @param freeCb 释放回调
     */
    public static void mk_tcp_client_set_user_data2(MK_TCP_CLIENT client, MemorySegment userData, IMKFreeUserDataCallBack freeCb) {
        mk_tcp_client_set_user_data2(client, userData, freeCb, CALLBACK_ARENA);
    }

    static void mk_tcp_client_set_user_data2(MK_TCP_CLIENT client, MemorySegment userData, IMKFreeUserDataCallBack freeCb, Arena arena) {
        try {
            mk_tcp_client_set_user_data2.invokeExact(client.getMemorySegment(), userData, freeCb.toUpcall(arena));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_set_user_data2]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取用户数据
     */
    public static MemorySegment mk_tcp_client_get_user_data(MK_TCP_CLIENT client) {
        try {
            return (MemorySegment) mk_tcp_client_get_user_data.invokeExact(client.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_tcp_client_get_user_data]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_SOCK_INFO====================================
    /**
     * 获取对端IP地址（无缓冲区参数，内部自动分配）
     * @return 对端IP地址字符串
     */
    public static String mk_sock_info_peer_ip_auto(MK_SOCK_INFO sockInfo) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_sock_info_peer_ip_auto(sockInfo, arena);
        }
    }

    static String mk_sock_info_peer_ip_auto(MK_SOCK_INFO sockInfo,Arena arena) {
        MemorySegment bufSegment = arena.allocate(64);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(sockInfo.getMemorySegment(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_peer_ip_auto]: " + e.getMessage(), e);
        }
        return readCString(result);
    }

    /**
     * 获取对端IP地址（使用自定义缓冲区）
     * @param buf 字符数组缓冲区
     * @return 对端IP地址字符串
     */
    public static String mk_sock_info_peer_ip_with_buf(MK_SOCK_INFO sockInfo, char[] buf) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_sock_info_peer_ip_with_buf(sockInfo, buf, arena);
        }
    }

    static String mk_sock_info_peer_ip_with_buf(MK_SOCK_INFO sockInfo, char[] buf,Arena arena) {
        MemorySegment bufSegment = arena.allocate(buf.length);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(sockInfo.getMemorySegment(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_peer_ip_with_buf]: " + e.getMessage(), e);
        }
        return readCString(result);
    }

    /**
     * 获取本地IP地址（无缓冲区参数，内部自动分配）
     * @return 本地IP地址字符串
     */
    public static String mk_sock_info_local_ip_auto(MK_SOCK_INFO sockInfo) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_sock_info_local_ip_auto(sockInfo, arena);
        }
    }

    static String mk_sock_info_local_ip_auto(MK_SOCK_INFO sockInfo,Arena arena) {
        MemorySegment bufSegment = arena.allocate(64);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_sock_info_local_ip.invokeExact(sockInfo.getMemorySegment(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_local_ip_auto]: " + e.getMessage(), e);
        }
        return readCString(result);
    }

    /**
     * 获取本地IP地址（使用自定义缓冲区）
     * @param buf 字符数组缓冲区
     * @return 本地IP地址字符串
     */
    public static String mk_sock_info_local_ip_with_buf(MK_SOCK_INFO sockInfo, char[] buf) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_sock_info_local_ip_with_buf(sockInfo, buf, arena);
        }
    }

    static String mk_sock_info_local_ip_with_buf(MK_SOCK_INFO sockInfo, char[] buf,Arena arena) {
        MemorySegment bufSegment = arena.allocate(buf.length);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_sock_info_local_ip.invokeExact(sockInfo.getMemorySegment(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_local_ip_with_buf]: " + e.getMessage(), e);
        }
        return readCString(result);
    }

    /**
     * 获取对端端口号（int类型）
     */
    public static int mk_sock_info_peer_port_int(MK_SOCK_INFO sockInfo) {
        try {
            return (int) mk_sock_info_peer_port.invokeExact(sockInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_peer_port_int]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取本地端口号（int类型）
     */
    public static int mk_sock_info_local_port_int(MK_SOCK_INFO sockInfo) {
        try {
            return (int) mk_sock_info_local_port.invokeExact(sockInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_sock_info_local_port_int]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_RTSP_GET_REALM_INVOKER====================================
    /**
     * 执行RtspSession::onGetRealm
     * @param realm 该rtsp流是否需要开启rtsp专属鉴权，null或空字符串则不鉴权
     */
    public static void mk_rtsp_get_realm_invoker_do(MK_RTSP_GET_REALM_INVOKER invoker, String realm) {
        try (Arena arena = Arena.ofConfined()) {
            mk_rtsp_get_realm_invoker_do(invoker, realm, arena);
        }
    }

    static void mk_rtsp_get_realm_invoker_do(MK_RTSP_GET_REALM_INVOKER invoker, String realm, Arena arena) {
        MemorySegment realmSegment = writeCString(arena, realm);
        try {
            mk_rtsp_get_realm_invoker_do.invokeExact(invoker.getMemorySegment(), realmSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtsp_get_realm_invoker_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 克隆对象
     */
    public static MK_RTSP_GET_REALM_INVOKER mk_rtsp_get_realm_invoker_clone(MK_RTSP_GET_REALM_INVOKER invoker) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_rtsp_get_realm_invoker_clone.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtsp_get_realm_invoker_clone]: " + e.getMessage(), e);
        }
        return new MK_RTSP_GET_REALM_INVOKER(result);
    }

    /**
     * 销毁克隆对象
     */
    public static void mk_rtsp_get_realm_invoker_clone_release(MK_RTSP_GET_REALM_INVOKER invoker) {
        try {
            mk_rtsp_get_realm_invoker_clone_release.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtsp_get_realm_invoker_clone_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_RTSP_AUTH_INVOKER====================================
    /**
     * 执行RtspSession::onAuth
     * @param encrypted true表示是md5加密的密码，false表示是明文密码
     *                  在请求明文密码时如果提供md5密码则会导致认证失败
     * @param pwdOrMd5 明文密码或者md5加密的密码
     */
    public static void mk_rtsp_auth_invoker_do(MK_RTSP_AUTH_INVOKER invoker, int encrypted, String pwdOrMd5) {
        try (Arena arena = Arena.ofConfined()) {
            mk_rtsp_auth_invoker_do(invoker, encrypted, pwdOrMd5, arena);
        }
    }

    static void mk_rtsp_auth_invoker_do(MK_RTSP_AUTH_INVOKER invoker, int encrypted, String pwdOrMd5, Arena arena) {
        MemorySegment pwdSegment = writeCString(arena, pwdOrMd5);
        try {
            mk_rtsp_auth_invoker_do.invokeExact(invoker.getMemorySegment(), encrypted, pwdSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtsp_auth_invoker_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 克隆对象
     */
    public static MK_RTSP_AUTH_INVOKER mk_rtsp_auth_invoker_clone(MK_RTSP_AUTH_INVOKER invoker) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_rtsp_auth_invoker_clone.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtsp_auth_invoker_clone]: " + e.getMessage(), e);
        }
        return new MK_RTSP_AUTH_INVOKER(result);
    }

    /**
     * 销毁克隆对象
     */
    public static void mk_rtsp_auth_invoker_clone_release(MK_RTSP_AUTH_INVOKER invoker) {
        try {
            mk_rtsp_auth_invoker_clone_release.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtsp_auth_invoker_clone_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_RTP_SERVER====================================
    /**
     * 创建 GB28181 RTP 服务器
     * @param port 监听端口，0则为随机
     * @param tcpMode TCP模式: 0=不监听, 1=监听端口, 2=主动连接到服务端
     * @param streamId 该端口绑定的流id
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER mk_rtp_server_create(int port, int tcpMode, String streamId) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_rtp_server_create(port, tcpMode, streamId, arena);
        }
    }

    static MK_RTP_SERVER mk_rtp_server_create(int port, int tcpMode, String streamId, Arena arena) {
        MemorySegment streamIdSegment = writeCString(arena, streamId);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_rtp_server_create.invokeExact(port, tcpMode, streamIdSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_create]: " + e.getMessage(), e);
        }
        return new MK_RTP_SERVER(result);
    }

    /**
     * 创建 GB28181 RTP 服务器（指定虚拟主机和应用名）
     * @param port 监听端口，0则为随机
     * @param tcpMode TCP模式: 0=不监听, 1=监听端口, 2=主动连接到服务端
     * @param vhost 虚拟主机名
     * @param app 应用名
     * @param streamId 流id
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER mk_rtp_server_create2(int port, int tcpMode, String vhost, String app, String streamId) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_rtp_server_create2(port, tcpMode, vhost, app, streamId, arena);
        }
    }

    static MK_RTP_SERVER mk_rtp_server_create2(int port, int tcpMode, String vhost, String app, String streamId, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamIdSegment = writeCString(arena, streamId);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_rtp_server_create2.invokeExact(port, tcpMode, vhostSegment, appSegment, streamIdSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_create2]: " + e.getMessage(), e);
        }
        return new MK_RTP_SERVER(result);
    }

    /**
     * 创建 GB28181 RTP 服务器（带多路复用支持）
     * @param port 监听端口，0则为随机
     * @param tcpMode TCP模式: 0=不监听, 1=监听端口, 2=主动连接到服务端
     * @param vhost 虚拟主机名
     * @param app 应用名
     * @param streamId 流id
     * @param multiplex 多路复用RTP服务器: 1=开启, 0=不开启
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER mk_rtp_server_create3(int port, int tcpMode, String vhost, String app, String streamId, int multiplex) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_rtp_server_create3(port, tcpMode, vhost, app, streamId, multiplex, arena);
        }
    }

    static MK_RTP_SERVER mk_rtp_server_create3(int port, int tcpMode, String vhost, String app, String streamId, int multiplex, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamIdSegment = writeCString(arena, streamId);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_rtp_server_create3.invokeExact(port, tcpMode, vhostSegment, appSegment, streamIdSegment, multiplex);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_create3]: " + e.getMessage(), e);
        }
        return new MK_RTP_SERVER(result);
    }

    /**
     * TCP 主动模式时连接到服务器
     * @param dstUrl 服务端地址
     * @param dstPort 服务端端口
     * @param cb 连接到服务器是否成功的回调
     * @param userData 用户数据指针
     */
    public static void mk_rtp_server_connect(MK_RTP_SERVER server, String dstUrl, int dstPort, IMKRtpServerConnectedCallBack cb, MemorySegment userData) {
        mk_rtp_server_connect(server, dstUrl, dstPort, cb, userData, CALLBACK_ARENA);
    }

    static void mk_rtp_server_connect(MK_RTP_SERVER server, String dstUrl, int dstPort, IMKRtpServerConnectedCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment dstUrlSegment = writeCString(arena, dstUrl);
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_rtp_server_connect.invokeExact(server.getMemorySegment(), dstUrlSegment, dstPort, cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_connect]: " + e.getMessage(), e);
        }
    }

    /**
     * TCP 主动模式时连接到服务器（带用户数据释放回调）
     * @param dstUrl 服务端地址
     * @param dstPort 服务端端口
     * @param cb 连接到服务器是否成功的回调
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public static void mk_rtp_server_connect2(MK_RTP_SERVER server, String dstUrl, int dstPort, IMKRtpServerConnectedCallBack cb,
                                              MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        mk_rtp_server_connect2(server, dstUrl, dstPort, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static void mk_rtp_server_connect2(MK_RTP_SERVER server, String dstUrl, int dstPort, IMKRtpServerConnectedCallBack cb,
                                              MemorySegment userData, IMKFreeUserDataCallBack userDataFree, Arena arena) {
        MemorySegment dstUrlSegment = writeCString(arena, dstUrl);
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_rtp_server_connect2.invokeExact(server.getMemorySegment(), dstUrlSegment, dstPort, cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_connect2]: " + e.getMessage(), e);
        }
    }

    /**
     * 销毁 RTP 服务器
     */
    public static void mk_rtp_server_release(MK_RTP_SERVER server) {
        try {
            mk_rtp_server_release.invokeExact(server.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取本地监听的端口号
     * @return 端口号
     */
    public static int mk_rtp_server_port(MK_RTP_SERVER server) {
        try {
            return (int) mk_rtp_server_port.invokeExact(server.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_port]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听 RTP 服务器接收流超时事件
     * @param cb 回调函数
     * @param userData 回调函数用户数据指针
     */
    public static void mk_rtp_server_set_on_detach(MK_RTP_SERVER server, IMKRtpServerDetachCallBack cb, MemorySegment userData) {
        mk_rtp_server_set_on_detach(server, cb, userData, CALLBACK_ARENA);
    }

    static void mk_rtp_server_set_on_detach(MK_RTP_SERVER server, IMKRtpServerDetachCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_rtp_server_set_on_detach.invokeExact(server.getMemorySegment(), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_set_on_detach]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听 RTP 服务器接收流超时事件（带用户数据释放回调）
     * @param cb 回调函数
     * @param userData 回调函数用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public static void mk_rtp_server_set_on_detach2(MK_RTP_SERVER server, IMKRtpServerDetachCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        mk_rtp_server_set_on_detach2(server, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static void mk_rtp_server_set_on_detach2(MK_RTP_SERVER server, IMKRtpServerDetachCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_rtp_server_set_on_detach2.invokeExact(server.getMemorySegment(), cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_set_on_detach2]: " + e.getMessage(), e);
        }
    }

    /**
     * 更新 RTP 服务器过滤 SSRC
     * @param ssrc 十进制 ssrc
     */
    public static void mk_rtp_server_update_ssrc(MK_RTP_SERVER server, int ssrc) {
        try {
            mk_rtp_server_update_ssrc.invokeExact(server.getMemorySegment(), ssrc);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_server_update_ssrc]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 RTP 推流信息
     * @param app 应用名
     * @param stream 流id
     * @param cb RTP信息获取回调
     */
    public static void mk_rtp_get_info(String app, String stream, IMKRtpGetInfoCallBack cb) {
        mk_rtp_get_info(app, stream, cb, CALLBACK_ARENA);
    }

    static void mk_rtp_get_info(String app, String stream, IMKRtpGetInfoCallBack cb, Arena arena) {
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        try {
            mk_rtp_get_info.invokeExact(appSegment, streamSegment, cb);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_get_info]: " + e.getMessage(), e);
        }
    }

    /**
     * 暂停 RTP 超时检查
     * @param app 应用名
     * @param stream 流id
     */
    public static void mk_rtp_pause_check(String app, String stream) {
        try (Arena arena = Arena.ofConfined()) {
            mk_rtp_pause_check(app, stream, arena);
        }
    }

    static void mk_rtp_pause_check(String app, String stream, Arena arena) {
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        try {
            mk_rtp_pause_check.invokeExact(appSegment, streamSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_pause_check]: " + e.getMessage(), e);
        }
    }

    /**
     * 恢复 RTP 超时检查
     * @param app 应用名
     * @param stream 流id
     */
    public static void mk_rtp_resume_check(String app, String stream) {
        try (Arena arena = Arena.ofConfined()) {
            mk_rtp_resume_check(app, stream, arena);
        }
    }

    static void mk_rtp_resume_check(String app, String stream, Arena arena) {
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        try {
            mk_rtp_resume_check.invokeExact(appSegment, streamSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtp_resume_check]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_RTC_TRANSPORT====================================
    /**
     * 发送 RTC 数据通道消息
     * @param streamId 流 ID
     * @param ppid 协议 ID (WebRTC Data Channel Protocol ID)
     *             - 50: 字符串/文本 (DataChannelProtocolString)
     *             - 51: 二进制数据 (DataChannelProtocolBinary)
     * @param msg 消息内容
     * @param len 消息长度
     */
    public static void mk_rtc_send_datachannel(MK_RTC_TRANSPORT transport, int streamId, int ppid, MemorySegment msg, long len) {
        try {
            mk_rtc_send_datachannel.invokeExact(transport.getMemorySegment(), streamId, ppid, msg, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtc_send_datachannel]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送文本数据（UTF-8 字符串）
     * @param streamId 流 ID
     * @param text 文本内容
     */
    public static void mk_rtc_send_text(MK_RTC_TRANSPORT transport, int streamId, String text) {
        try (Arena arena = Arena.ofConfined()) {
            mk_rtc_send_text(transport, streamId, text, arena);
        }
    }

    static void mk_rtc_send_text(MK_RTC_TRANSPORT transport, int streamId, String text, Arena arena) {
        MemorySegment textSegment = writeCString(arena, text);
        long len = text != null ? text.length() : 0;
        try {
            mk_rtc_send_datachannel.invokeExact(transport.getMemorySegment(), streamId, 50, textSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtc_send_text]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送二进制数据（MemorySegment）
     * @param streamId 流 ID
     * @param data 数据指针
     * @param len 数据长度
     */
    public static void mk_rtc_send_binary(MK_RTC_TRANSPORT transport, int streamId, MemorySegment data, long len) {
        try {
            mk_rtc_send_datachannel.invokeExact(transport.getMemorySegment(), streamId, 51, data, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtc_send_binary]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送 JSON 数据
     * @param streamId 流 ID
     * @param json JSON 字符串
     */
    public static void mk_rtc_send_json(MK_RTC_TRANSPORT transport, int streamId, String json) {
        try (Arena arena = Arena.ofConfined()) {
            mk_rtc_send_json(transport, streamId, json, arena);
        }
    }

    static void mk_rtc_send_json(MK_RTC_TRANSPORT transport, int streamId, String json, Arena arena) {
        MemorySegment jsonSegment = writeCString(arena, json);
        long len = json != null ? json.length() : 0;
        try {
            mk_rtc_send_datachannel.invokeExact(transport.getMemorySegment(), streamId, 50, jsonSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_rtc_send_json]: " + e.getMessage(), e);
        }
    }
// 继续在 ZLMApi.java 中添加以下内容（接之前的代码）

    //==============================================MK_RECORDER====================================
    // 录制类型常量
    public static final int RECORD_TYPE_HLS_TS = 0;      // hls-ts 切片
    public static final int RECORD_TYPE_MP4 = 1;         // MP4 文件
    public static final int RECORD_TYPE_HLS_FMP4 = 2;    // hls-fmp4 切片
    public static final int RECORD_TYPE_HTTP_FMP4 = 3;   // http-fmp4
    public static final int RECORD_TYPE_HTTP_TS = 4;     // http-ts

    /**
     * 获取录制状态
     * @param type 录制类型: 0=hls, 1=MP4
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 录制状态, 0:未录制, 1:正在录制
     */
    public static int mk_recorder_is_recording(int type, String vhost, String app, String stream) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_recorder_is_recording(type, vhost, app, stream, arena);
        }
    }

    static int mk_recorder_is_recording(int type, String vhost, String app, String stream, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        try {
            return (int) mk_recorder_is_recording.invokeExact(type, vhostSegment, appSegment, streamSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_recorder_is_recording]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始录制
     * @param type 录制类型: 0=hls-ts, 1=MP4, 2=hls-fmp4, 3=http-fmp4, 4=http-ts
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param customizedPath 录像文件保存自定义目录，默认为空或null则自动生成
     * @param maxSecond mp4录制最大切片时间，单位秒，置0则采用配置文件配置
     * @return 1代表成功，0代表失败
     */
    public static int mk_recorder_start(int type, String vhost, String app, String stream,
                                        String customizedPath, long maxSecond) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_recorder_start(type, vhost, app, stream, customizedPath, maxSecond, arena);
        }
    }

    static int mk_recorder_start(int type, String vhost, String app, String stream,
                                        String customizedPath, long maxSecond, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        MemorySegment pathSegment = writeCString(arena, customizedPath);
        try {
            return (int) mk_recorder_start.invokeExact(type, vhostSegment, appSegment, streamSegment, pathSegment, maxSecond);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_recorder_start]: " + e.getMessage(), e);
        }
    }

    /**
     * 停止录制
     * @param type 录制类型: 0=hls-ts, 1=MP4, 2=hls-fmp4, 3=http-fmp4, 4=http-ts
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @return 1:成功，0：失败
     */
    public static int mk_recorder_stop(int type, String vhost, String app, String stream) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_recorder_stop(type, vhost, app, stream, arena);
        }
    }

    static int mk_recorder_stop(int type, String vhost, String app, String stream, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        try {
            return (int) mk_recorder_stop.invokeExact(type, vhostSegment, appSegment, streamSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_recorder_stop]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始事件视频录制（回溯录制）
     * 从指定时间点回溯 back_ms 毫秒，然后录制 forward_ms 毫秒
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param path 录像文件保存相对路径，包括名称
     * @param backMs 回溯录制时长（毫秒）
     * @param forwardMs 后续录制时长（毫秒）
     * @return 1:成功，0：失败
     */
    public static int mk_recorder_start_task(String vhost, String app, String stream,
                                             String path, long backMs, long forwardMs) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_recorder_start_task(vhost, app, stream, path, backMs, forwardMs, arena);
        }
    }

    static int mk_recorder_start_task(String vhost, String app, String stream,
                                             String path, long backMs, long forwardMs, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        MemorySegment pathSegment = writeCString(arena, path);
        try {
            return (int) mk_recorder_start_task.invokeExact(vhostSegment, appSegment, streamSegment,
                    pathSegment, backMs, forwardMs);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_recorder_start_task]: " + e.getMessage(), e);
        }
    }

    /**
     * 加载 MP4 文件作为点播源
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param filePath 文件路径
     * @param fileRepeat 循环解复用（1:循环，0:不循环）
     */
    public static void mk_load_mp4_file(String vhost, String app, String stream,
                                        String filePath, int fileRepeat) {
        try (Arena arena = Arena.ofConfined()) {
            mk_load_mp4_file(vhost, app, stream, filePath, fileRepeat, arena);
        }
    }

    static void mk_load_mp4_file(String vhost, String app, String stream,
                                        String filePath, int fileRepeat, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        MemorySegment filePathSegment = writeCString(arena, filePath);
        try {
            mk_load_mp4_file.invokeExact(vhostSegment, appSegment, streamSegment, filePathSegment, fileRepeat);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_load_mp4_file]: " + e.getMessage(), e);
        }
    }

    /**
     * 加载 MP4 文件作为点播源（带配置）
     * @param vhost 虚拟主机
     * @param app 应用名
     * @param stream 流id
     * @param filePath 文件路径
     * @param fileRepeat 循环解复用
     * @param ini 配置对象
     */
    public static void mk_load_mp4_file2(String vhost, String app, String stream,
                                         String filePath, int fileRepeat, MK_INI ini) {
        try (Arena arena = Arena.ofConfined()) {
            mk_load_mp4_file2(vhost, app, stream, filePath, fileRepeat, ini, arena);
        }
    }

    static void mk_load_mp4_file2(String vhost, String app, String stream,
                                         String filePath, int fileRepeat, MK_INI ini, Arena arena) {
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        MemorySegment filePathSegment = writeCString(arena, filePath);
        MemorySegment iniSegment = ini != null ? ini.getMemorySegment() : MemorySegment.NULL;
        try {
            mk_load_mp4_file2.invokeExact(vhostSegment, appSegment, streamSegment, filePathSegment, fileRepeat, iniSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_load_mp4_file2]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_RECORD_INFO====================================
    /**
     * 获取录像开始时间（GMT 标准时间，单位秒）
     * @return Unix 时间戳（秒）
     */
    public static long mk_record_info_get_start_time(MK_RECORD_INFO recordInfo) {
        try {
            return (long) mk_record_info_get_start_time.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_start_time]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取录像长度（单位秒）
     * @return 录像时长（秒）
     */
    public static float mk_record_info_get_time_len(MK_RECORD_INFO recordInfo) {
        try {
            return (float) mk_record_info_get_time_len.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_time_len]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取文件大小（单位字节）
     * @return 文件大小（字节）
     */
    public static long mk_record_info_get_file_size(MK_RECORD_INFO recordInfo) {
        try {
            return (long) mk_record_info_get_file_size.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_file_size]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取文件完整路径
     * @return 文件路径
     */
    public static String mk_record_info_get_file_path(MK_RECORD_INFO recordInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_record_info_get_file_path.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_file_path]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取文件名
     * @return 文件名
     */
    public static String mk_record_info_get_file_name(MK_RECORD_INFO recordInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_record_info_get_file_name.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_file_name]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取文件夹路径
     * @return 文件夹路径
     */
    public static String mk_record_info_get_folder(MK_RECORD_INFO recordInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_record_info_get_folder.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_folder]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取播放路径（HTTP 访问 URL）
     * @return 播放 URL
     */
    public static String mk_record_info_get_url(MK_RECORD_INFO recordInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_record_info_get_url.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_url]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取虚拟主机名
     * @return 虚拟主机名
     */
    public static String mk_record_info_get_vhost(MK_RECORD_INFO recordInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_record_info_get_vhost.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_vhost]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取应用名
     * @return 应用名
     */
    public static String mk_record_info_get_app(MK_RECORD_INFO recordInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_record_info_get_app.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_app]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取流 ID
     * @return 流 ID
     */
    public static String mk_record_info_get_stream(MK_RECORD_INFO recordInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_record_info_get_stream.invokeExact(recordInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_record_info_get_stream]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }


    //==============================================MK_PUSHER====================================
    /**
     * 创建推流器（绑定到已存在的 MediaSource）
     * @param schema 绑定的 MediaSource 对象所属协议，支持 rtsp/rtmp
     * @param vhost 虚拟主机名，一般为 __defaultVhost__
     * @param app 应用名，一般为 live
     * @param stream 流ID
     * @return 推流器对象
     */
    public static MK_PUSHER mk_pusher_create(String schema, String vhost, String app, String stream) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_pusher_create(schema, vhost, app, stream, arena);
        }
    }

    static MK_PUSHER mk_pusher_create(String schema, String vhost, String app, String stream, Arena arena) {
        MemorySegment schemaSegment = writeCString(arena, schema);
        MemorySegment vhostSegment = writeCString(arena, vhost);
        MemorySegment appSegment = writeCString(arena, app);
        MemorySegment streamSegment = writeCString(arena, stream);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_pusher_create.invokeExact(schemaSegment, vhostSegment, appSegment, streamSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_create]: " + e.getMessage(), e);
        }
        return new MK_PUSHER(result);
    }

    /**
     * 创建推流器（从 MediaSource 对象）
     * @param mediaSource MediaSource 对象
     * @return 推流器对象
     */
    public static MK_PUSHER mk_pusher_create_src(MK_MEDIA_SOURCE mediaSource) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_pusher_create_src.invokeExact(mediaSource.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_create_src]: " + e.getMessage(), e);
        }
        return new MK_PUSHER(result);
    }

    /**
     * 设置推流器配置选项
     * @param pusher 推流器对象
     * @param key 配置项键
     * @param val 配置项值
     */
    public static void mk_pusher_set_option(MK_PUSHER pusher, String key, String val) {
        try (Arena arena = Arena.ofConfined()) {
            mk_pusher_set_option(pusher, key, val, arena);
        }
    }

    static void mk_pusher_set_option(MK_PUSHER pusher, String key, String val, Arena arena) {
        MemorySegment keySegment = writeCString(arena, key);
        MemorySegment valSegment = writeCString(arena, val);
        try {
            mk_pusher_set_option.invokeExact(pusher.getMemorySegment(), keySegment, valSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_set_option]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始推流
     * @param pusher 推流器对象
     * @param url 推流地址，支持 rtsp:// 或 rtmp://
     */
    public static void mk_pusher_publish(MK_PUSHER pusher, String url) {
        try (Arena arena = Arena.ofConfined()) {
            mk_pusher_publish(pusher, url, arena);
        }
    }

    static void mk_pusher_publish(MK_PUSHER pusher, String url, Arena arena) {
        MemorySegment urlSegment = writeCString(arena, url);
        try {
            mk_pusher_publish.invokeExact(pusher.getMemorySegment(), urlSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_publish]: " + e.getMessage(), e);
        }
    }

    /**
     * 释放推流器
     */
    public static void mk_pusher_release(MK_PUSHER pusher) {
        try {
            mk_pusher_release.invokeExact(pusher.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置推流结果回调
     * @param pusher 推流器对象
     * @param cb 回调函数（推流成功或失败时调用）
     * @param userData 用户数据指针
     */
    public static void mk_pusher_set_on_result(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData) {
        mk_pusher_set_on_result(pusher, cb, userData, CALLBACK_ARENA);
    }

    static void mk_pusher_set_on_result(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_result.invokeExact(pusher.getMemorySegment(), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_set_on_result]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置推流结果回调（带用户数据释放回调）
     * @param pusher 推流器对象
     * @param cb 回调函数
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public static void mk_pusher_set_on_result2(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData,
                                                IMKFreeUserDataCallBack userDataFree) {
        mk_pusher_set_on_result2(pusher, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static void mk_pusher_set_on_result2(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData,
                                                IMKFreeUserDataCallBack userDataFree, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_result2.invokeExact(pusher.getMemorySegment(), cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_set_on_result2]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置推流被异常中断的回调
     * @param pusher 推流器对象
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public static void mk_pusher_set_on_shutdown(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData) {
        mk_pusher_set_on_shutdown(pusher, cb, userData, CALLBACK_ARENA);
    }

    static void mk_pusher_set_on_shutdown(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_shutdown.invokeExact(pusher.getMemorySegment(), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_set_on_shutdown]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置推流被异常中断的回调（带用户数据释放回调）
     * @param pusher 推流器对象
     * @param cb 回调函数
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public static void mk_pusher_set_on_shutdown2(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData,
                                                  IMKFreeUserDataCallBack userDataFree) {
        mk_pusher_set_on_shutdown2(pusher, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static void mk_pusher_set_on_shutdown2(MK_PUSHER pusher, IMKPublishCallBack cb, MemorySegment userData,
                                                  IMKFreeUserDataCallBack userDataFree, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_shutdown2.invokeExact(pusher.getMemorySegment(), cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_pusher_set_on_shutdown2]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_PUBLISH_AUTH_INVOKER====================================
    /**
     * 执行推流鉴权结果
     * @param invoker 鉴权调用器对象
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     * @param enableHls 是否允许转换hls（1:允许，0:禁止）
     * @param enableMp4 是否允许MP4录制（1:允许，0:禁止）
     */
    public static void mk_publish_auth_invoker_do(MK_PUBLISH_AUTH_INVOKER invoker, String errMsg, int enableHls, int enableMp4) {
        try (Arena arena = Arena.ofConfined()) {
            mk_publish_auth_invoker_do(invoker, errMsg, enableHls, enableMp4, arena);
        }
    }

    static void mk_publish_auth_invoker_do(MK_PUBLISH_AUTH_INVOKER invoker, String errMsg, int enableHls, int enableMp4, Arena arena) {
        MemorySegment errMsgSegment = errMsg != null ? writeCString(arena, errMsg) : MemorySegment.NULL;
        try {
            mk_publish_auth_invoker_do.invokeExact(invoker.getMemorySegment(), errMsgSegment, enableHls, enableMp4);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_publish_auth_invoker_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 执行推流鉴权结果（带ProtocolOption配置）
     * @param invoker 鉴权调用器对象
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     * @param option ProtocolOption相关配置
     */
    public static void mk_publish_auth_invoker_do2(MK_PUBLISH_AUTH_INVOKER invoker, String errMsg, MK_INI option) {
        try (Arena arena = Arena.ofConfined()) {
            mk_publish_auth_invoker_do2(invoker, errMsg, option, arena);
        }
    }

    static void mk_publish_auth_invoker_do2(MK_PUBLISH_AUTH_INVOKER invoker, String errMsg, MK_INI option, Arena arena) {
        MemorySegment errMsgSegment = errMsg != null ? writeCString(arena, errMsg) : MemorySegment.NULL;
        MemorySegment optionSegment = option != null ? option.getMemorySegment() : MemorySegment.NULL;
        try {
            mk_publish_auth_invoker_do2.invokeExact(invoker.getMemorySegment(), errMsgSegment, optionSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_publish_auth_invoker_do2]: " + e.getMessage(), e);
        }
    }

    /**
     * 克隆MK_PUBLISH_AUTH_INVOKER对象
     * @param invoker 鉴权调用器对象
     * @return 克隆后的对象
     */
    public static MK_PUBLISH_AUTH_INVOKER mk_publish_auth_invoker_clone(MK_PUBLISH_AUTH_INVOKER invoker) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_publish_auth_invoker_clone.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_publish_auth_invoker_clone]: " + e.getMessage(), e);
        }
        return new MK_PUBLISH_AUTH_INVOKER(result);
    }

    /**
     * 销毁堆上的克隆对象
     * @param invoker 鉴权调用器对象
     */
    public static void mk_publish_auth_invoker_clone_release(MK_PUBLISH_AUTH_INVOKER invoker) {
        try {
            mk_publish_auth_invoker_clone_release.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_publish_auth_invoker_clone_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_PS_DECODER====================================
    /**
     * 创建 PS 解析器
     * @param scb Stream 回调（可选），当发现新的流时调用，可用于创建 track
     * @param dcb 数据回调（必填），当解析出帧数据时调用
     * @param userData 用户自定义数据指针
     * @return PS 解析器对象
     */
    public static MK_PS_DECODER mk_ps_decoder_create(IMKPsDecoderStreamCallBack scb, IMKPsDecoderFrameCallBack dcb,
                                                     MemorySegment userData) {
        return mk_ps_decoder_create(scb, dcb, userData, CALLBACK_ARENA);
    }

    static MK_PS_DECODER mk_ps_decoder_create(IMKPsDecoderStreamCallBack scb, IMKPsDecoderFrameCallBack dcb,
                                                     MemorySegment userData, Arena arena) {
        MemorySegment scbSegment = scb != null ? scb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment dcbSegment = dcb != null ? dcb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment result;
        try {
            result = (MemorySegment) mk_ps_decoder_create.invokeExact(scbSegment, dcbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ps_decoder_create]: " + e.getMessage(), e);
        }
        return new MK_PS_DECODER(result);
    }

    /**
     * 释放 PS 解析器
     * @param decoder PS解析器对象
     */
    public static void mk_ps_decoder_release(MK_PS_DECODER decoder) {
        try {
            mk_ps_decoder_release.invokeExact(decoder.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ps_decoder_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入 PS 数据
     * @param decoder PS解析器对象
     * @param data PS 数据指针
     * @param bytes 数据长度
     */
    public static void mk_ps_decoder_input(MK_PS_DECODER decoder, MemorySegment data, long bytes) {
        try {
            mk_ps_decoder_input.invokeExact(decoder.getMemorySegment(), data, bytes);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ps_decoder_input]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_PROXY_PLAYER====================================
    /**
     * 创建代理播放器
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create(String vhost, String app, String stream,
                                                         int hls_enabled, int mp4_enabled) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_proxy_player_create(vhost, app, stream, hls_enabled, mp4_enabled, arena);
        }
    }

    static MK_PROXY_PLAYER mk_proxy_player_create(String vhost, String app, String stream,
                                                         int hls_enabled, int mp4_enabled, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_proxy_player_create.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    hls_enabled,
                    mp4_enabled
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_create]: " + e.getMessage(), e);
        }
        return new MK_PROXY_PLAYER(result);
    }

    /**
     * 创建代理播放器（带配置）
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create2(String vhost, String app, String stream, MK_INI option) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_proxy_player_create2(vhost, app, stream, option, arena);
        }
    }

    static MK_PROXY_PLAYER mk_proxy_player_create2(String vhost, String app, String stream, MK_INI option, Arena arena) {
        MemorySegment result;
        try{
            result = (MemorySegment) mk_proxy_player_create2.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    option.getMemorySegment()
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_create2]: " + e.getMessage(), e);
        }
        return new MK_PROXY_PLAYER(result);
    }

    /**
     * 创建代理播放器（带重试次数）
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create3(String vhost, String app, String stream,
                                                          int hls_enabled, int mp4_enabled, int retry_count) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_proxy_player_create3(vhost, app, stream, hls_enabled, mp4_enabled, retry_count, arena);
        }
    }

    static MK_PROXY_PLAYER mk_proxy_player_create3(String vhost, String app, String stream,
                                                          int hls_enabled, int mp4_enabled, int retry_count, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_proxy_player_create3.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    hls_enabled,
                    mp4_enabled,
                    retry_count
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_create3]: " + e.getMessage(), e);
        }
        return new MK_PROXY_PLAYER(result);
    }

    /**
     * 创建代理播放器（带配置和重试次数）
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create4(String vhost, String app, String stream,
                                                          MK_INI option, int retry_count) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_proxy_player_create4(vhost, app, stream, option, retry_count, arena);
        }
    }

    static MK_PROXY_PLAYER mk_proxy_player_create4(String vhost, String app, String stream,
                                                          MK_INI option, int retry_count, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_proxy_player_create4.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    option.getMemorySegment(),
                    retry_count
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_create4]: " + e.getMessage(), e);
        }
        return new MK_PROXY_PLAYER(result);
    }

    /**
     * 设置代理播放器选项
     */
    public static void mk_proxy_player_set_option(MK_PROXY_PLAYER player, String key, String val) {
        try (Arena arena = Arena.ofConfined()) {
            mk_proxy_player_set_option(player, key, val, arena);
        }
    }

    static void mk_proxy_player_set_option(MK_PROXY_PLAYER player, String key, String val, Arena arena) {
        try {
            mk_proxy_player_set_option.invokeExact(
                    player.getMemorySegment(),
                    writeCString(arena, key),
                    writeCString(arena, val)
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_option]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始代理播放
     */
    public static void mk_proxy_player_play(MK_PROXY_PLAYER player, String url) {
        try (Arena arena = Arena.ofConfined()) {
            mk_proxy_player_play(player, url, arena);
        }
    }

    static void mk_proxy_player_play(MK_PROXY_PLAYER player, String url, Arena arena) {
        try {
            mk_proxy_player_play.invokeExact(player.getMemorySegment(), writeCString(arena, url));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_play]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放结果回调
     */
    public static void mk_proxy_player_set_on_play_result(MK_PROXY_PLAYER player, IMKProxyPlayerCallBack cb,
                                                          MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        mk_proxy_player_set_on_play_result(player, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static void mk_proxy_player_set_on_play_result(MK_PROXY_PLAYER player, IMKProxyPlayerCallBack cb,
                                                          MemorySegment userData, IMKFreeUserDataCallBack userDataFree, Arena arena) {
        MemorySegment segment = userDataFree == null ? MemorySegment.NULL : userDataFree.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        try {
            mk_proxy_player_set_on_play_result.invokeExact(player.getMemorySegment(), cb.toUpcall(arena), userDataSeg, segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_play_result]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放器关闭回调
     */
    public static void mk_proxy_player_set_on_close(MK_PROXY_PLAYER player, IMKProxyPlayerCallBack cb, MemorySegment userData) {
        mk_proxy_player_set_on_close(player, cb, userData, CALLBACK_ARENA);
    }

    static void mk_proxy_player_set_on_close(MK_PROXY_PLAYER player, IMKProxyPlayerCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment proxyCallbackPtr = cb.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        try {
            mk_proxy_player_set_on_close.invokeExact(player.getMemorySegment(), proxyCallbackPtr, userDataSeg);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_close]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放器关闭回调（带释放回调）
     */
    public static void mk_proxy_player_set_on_close2(MK_PROXY_PLAYER player, IMKProxyPlayerCallBack cb,
                                                     MemorySegment userData, IMKFreeUserDataCallBack userDataFreeCb) {
        mk_proxy_player_set_on_close2(player, cb, userData, userDataFreeCb, CALLBACK_ARENA);
    }

    static void mk_proxy_player_set_on_close2(MK_PROXY_PLAYER player, IMKProxyPlayerCallBack cb,
                                                     MemorySegment userData, IMKFreeUserDataCallBack userDataFreeCb, Arena arena) {
        MemorySegment proxyCallbackPtr = cb.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        MemorySegment userDataFreePtr = userDataFreeCb.toUpcall(arena);
        try {
            mk_proxy_player_set_on_close2.invokeExact(player.getMemorySegment(), proxyCallbackPtr, userDataSeg, userDataFreePtr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_close2]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取代理播放器总读者数
     */
    public static int mk_proxy_player_total_reader_count(MK_PROXY_PLAYER player) {
        try {
            return (int) mk_proxy_player_total_reader_count.invokeExact(player.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_total_reader_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 释放代理播放器
     */
    public static void mk_proxy_player_release(MK_PROXY_PLAYER player) {
        try {
            mk_proxy_player_release.invokeExact(player.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_PLAYER====================================
    /**
     * 创建一个新的播放器实例
     * @return 播放器实例
     */
    public static MK_PLAYER mk_player_create() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_player_create.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_create]: " + e.getMessage(), e);
        }
        return new MK_PLAYER(result);
    }

    /**
     * 设置播放器选项
     */
    public static void mk_player_set_option(MK_PLAYER player, String key, String value) {
        try (Arena arena = Arena.ofConfined()) {
            mk_player_set_option(player, key, value, arena);
        }
    }

    static void mk_player_set_option(MK_PLAYER player, String key, String value, Arena arena) {
        try {
            mk_player_set_option.invokeExact(player.getMemorySegment(),
                    writeCString(arena, key),
                    writeCString(arena, value));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_set_option]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始播放指定 URL
     */
    public static void mk_player_play(MK_PLAYER player, String url) {
        try (Arena arena = Arena.ofConfined()) {
            mk_player_play(player, url, arena);
        }
    }

    static void mk_player_play(MK_PLAYER player, String url, Arena arena) {
        try {
            mk_player_play.invokeExact(player.getMemorySegment(), writeCString(arena, url));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_play]: " + e.getMessage(), e);
        }
    }

    /**
     * 暂停/恢复播放
     * @param pause true 暂停，false 恢复
     */
    public static void mk_player_pause(MK_PLAYER player, boolean pause) {
        try {
            mk_player_pause.invokeExact(player.getMemorySegment(), pause ? 1 : 0);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_pause]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置播放速度
     * @param speed 播放速度（倍速），范围通常为 0.5 - 2.0
     */
    public static void mk_player_speed(MK_PLAYER player, float speed) {
        try {
            mk_player_speed.invokeExact(player.getMemorySegment(), speed);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_speed]: " + e.getMessage(), e);
        }
    }

    /**
     * 按比例跳转
     * @param progress 进度比例，范围 [0.0, 1.0]
     */
    public static void mk_player_seekto(MK_PLAYER player, float progress) {
        try {
            mk_player_seekto.invokeExact(player.getMemorySegment(), progress);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_seekto]: " + e.getMessage(), e);
        }
    }

    /**
     * 按绝对时间跳转（秒）
     * @param seconds 目标时间（秒）
     */
    public static void mk_player_seekto_pos(MK_PLAYER player, int seconds) {
        try {
            mk_player_seekto_pos.invokeExact(player.getMemorySegment(), seconds);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_seekto_pos]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取媒体总时长（秒）
     * @return 总时长（秒）
     */
    public static float mk_player_duration(MK_PLAYER player) {
        try {
            return (float) mk_player_duration.invokeExact(player.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_duration]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取当前播放进度（比例）
     * @return 进度比例 [0.0, 1.0]
     */
    public static float mk_player_progress(MK_PLAYER player) {
        try {
            return (float) mk_player_progress.invokeExact(player.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_progress]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取当前播放时间（秒）
     * @return 当前时间（秒）
     */
    public static int mk_player_progress_pos(MK_PLAYER player) {
        try {
            return (int) mk_player_progress_pos.invokeExact(player.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_progress_pos]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取丢包率
     * @param video true 获取视频流丢包率，false 获取音频流丢包率
     * @return 丢包率
     */
    public static float mk_player_loss_rate(MK_PLAYER player, boolean video) {
        try {
            return (float) mk_player_loss_rate.invokeExact(player.getMemorySegment(), video ? 0 : 1);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_player_loss_rate]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_MPEG_MUXER====================================
    /**
     * 创建MPEG-PS/TS打包器
     * @param cb 打包回调函数
     * @param userData 回调用户数据指针
     * @param isPs 是否是PS（false则为TS）
     * @return 打包器对象
     */
    public static MK_MPEG_MUXER mk_mpeg_muxer_create(IMKMpegMuxerFrameCallBack cb, MemorySegment userData, int isPs) {
        return mk_mpeg_muxer_create(cb, userData, isPs, CALLBACK_ARENA);
    }

    static MK_MPEG_MUXER mk_mpeg_muxer_create(IMKMpegMuxerFrameCallBack cb, MemorySegment userData, int isPs, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment result;
        try {
            result = (MemorySegment) mk_mpeg_muxer_create.invokeExact(cbSegment, userData, isPs);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_mpeg_muxer_create]: " + e.getMessage(), e);
        }
        return new MK_MPEG_MUXER(result);
    }

    /**
     * 删除MPEG-PS/TS打包器
     */
    public static void mk_mpeg_muxer_release(MK_MPEG_MUXER muxer) {
        try {
            mk_mpeg_muxer_release.invokeExact(muxer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_mpeg_muxer_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 添加音视频track
     * @param track track对象
     */
    public static void mk_mpeg_muxer_init_track(MK_MPEG_MUXER muxer, MK_TRACK track) {
        try {
            mk_mpeg_muxer_init_track.invokeExact(muxer.getMemorySegment(), track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_mpeg_muxer_init_track]: " + e.getMessage(), e);
        }
    }

    /**
     * 初始化track完毕后调用此函数
     * 在单track(只有音频或视频)时，需要调用此函数加快流生成速度
     */
    public static void mk_mpeg_muxer_init_complete(MK_MPEG_MUXER muxer) {
        try {
            mk_mpeg_muxer_init_complete.invokeExact(muxer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_mpeg_muxer_init_complete]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入frame对象
     * @param frame 帧对象
     * @return 1代表成功，0失败
     */
    public static int mk_mpeg_muxer_input_frame(MK_MPEG_MUXER muxer, MK_FRAME frame) {
        try {
            return (int) mk_mpeg_muxer_input_frame.invokeExact(muxer.getMemorySegment(), frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_mpeg_muxer_input_frame]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_PARSER====================================
    /**
     * 获取请求方法
     */
    public static String mk_parser_get_method(MK_PARSER parser) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_parser_get_method.invokeExact(parser.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_get_method]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取请求 URL
     */
    public static String mk_parser_get_url(MK_PARSER parser) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_parser_get_url.invokeExact(parser.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_get_url]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取 URL 参数部分
     */
    public static String mk_parser_get_url_params(MK_PARSER parser) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_parser_get_url_params.invokeExact(parser.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_get_url_params]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取协议尾部信息
     */
    public static String mk_parser_get_tail(MK_PARSER parser) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_parser_get_tail.invokeExact(parser.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_get_tail]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取 URL 参数中指定 key 的值
     */
    public static String mk_parser_get_url_param(MK_PARSER parser, String key) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_parser_get_url_param(parser, key, arena);
        }
    }

    static String mk_parser_get_url_param(MK_PARSER parser, String key, Arena arena) {
        MemorySegment keySegment = writeCString(arena, key);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_parser_get_url_param.invokeExact(parser.getMemorySegment(), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_get_url_param]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取指定 HTTP 头字段的值
     */
    public static String mk_parser_get_header(MK_PARSER parser, String key) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_parser_get_header(parser, key, arena);
        }
    }

    static String mk_parser_get_header(MK_PARSER parser, String key, Arena arena) {
        MemorySegment keySegment = writeCString(arena, key);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_parser_get_header.invokeExact(parser.getMemorySegment(), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_get_header]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 遍历所有 HTTP 头
     */
    public static void mk_parser_headers_for_each(MK_PARSER parser, IMKParserHeaderCallBack callback, MemorySegment userData) {
        mk_parser_headers_for_each(parser, callback, userData, CALLBACK_ARENA);
    }

    static void mk_parser_headers_for_each(MK_PARSER parser, IMKParserHeaderCallBack callback, MemorySegment userData, Arena arena) {
        MemorySegment cbSegment = callback != null ? callback.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_parser_headers_for_each.invokeExact(parser.getMemorySegment(), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_headers_for_each]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 HTTP Body 内容
     */
    public static MemorySegment mk_parser_get_content(MK_PARSER parser, MemorySegment lengthSegment) {
        try {
            return (MemorySegment) mk_parser_get_content.invokeExact(parser.getMemorySegment(), lengthSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_parser_get_content]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_MEDIA_SOURCE====================================
    /**
     * 获取 MediaSource 的 schema
     */
    public static String mk_media_source_get_schema(MK_MEDIA_SOURCE source) {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_schema.invokeExact(source.getMemorySegment());
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_schema]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 vhost
     */
    public static String mk_media_source_get_vhost(MK_MEDIA_SOURCE source) {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_vhost.invokeExact(source.getMemorySegment());
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_vhost]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 app
     */
    public static String mk_media_source_get_app(MK_MEDIA_SOURCE source) {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_app.invokeExact(source.getMemorySegment());
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_app]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 stream
     */
    public static String mk_media_source_get_stream(MK_MEDIA_SOURCE source) {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_stream.invokeExact(source.getMemorySegment());
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_stream]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的读者数量
     */
    public static int mk_media_source_get_reader_count(MK_MEDIA_SOURCE source) {
        try {
            return (int) mk_media_source_get_reader_count.invokeExact(source.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_reader_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 track 数量
     */
    public static int mk_media_source_get_track_count(MK_MEDIA_SOURCE source) {
        try {
            return (int) mk_media_source_get_track_count.invokeExact(source.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_track_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的指定索引 track
     */
    public static MK_TRACK mk_media_source_get_track(MK_MEDIA_SOURCE source, int index) {
        try {
            MemorySegment trackPtr = (MemorySegment) mk_media_source_get_track.invokeExact(source.getMemorySegment(), index);
            return new MK_TRACK(trackPtr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_track]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 track 的丢包率
     */
    public static float mk_media_source_get_track_loss(MK_MEDIA_SOURCE source, MK_TRACK track) {
        try {
            return (float) mk_media_source_get_track_loss.invokeExact(source.getMemorySegment(), track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_track_loss]: " + e.getMessage(), e);
        }
    }

    /**
     * 广播消息
     */
    public static int mk_media_source_broadcast_msg(MK_MEDIA_SOURCE source, String msg) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_media_source_broadcast_msg(source, msg, arena);
        }
    }

    static int mk_media_source_broadcast_msg(MK_MEDIA_SOURCE source, String msg, Arena arena) {
        try {
            MemorySegment msgSeg = writeCString(arena, msg);
            return (int) mk_media_source_broadcast_msg.invokeExact(source.getMemorySegment(), msgSeg, (long) msg.length());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_broadcast_msg]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取原始 URL
     */
    public static String mk_media_source_get_origin_url(MK_MEDIA_SOURCE source) {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_origin_url.invokeExact(source.getMemorySegment());
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_origin_url]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取原始类型
     */
    public static int mk_media_source_get_origin_type(MK_MEDIA_SOURCE source) {
        try {
            return (int) mk_media_source_get_origin_type.invokeExact(source.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_origin_type]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取原始类型字符串
     */
    public static String mk_media_source_get_origin_type_str(MK_MEDIA_SOURCE source) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_source_get_origin_type_str.invokeExact(source.getMemorySegment());
            if (result == null) return null;
            return readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_origin_type_str]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取创建时间戳
     */
    public static long mk_media_source_get_create_stamp(MK_MEDIA_SOURCE source) {
        try {
            return (long) mk_media_source_get_create_stamp.invokeExact(source.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_create_stamp]: " + e.getMessage(), e);
        }
    }

    /**
     * 检查是否正在录制
     */
    public static boolean mk_media_source_is_recording(MK_MEDIA_SOURCE source, int type) {
        try {
            return (int) mk_media_source_is_recording.invokeExact(source.getMemorySegment(), type) != 0;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_is_recording]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取字节速度
     */
    public static int mk_media_source_get_bytes_speed(MK_MEDIA_SOURCE source) {
        try {
            return (int) mk_media_source_get_bytes_speed.invokeExact(source.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_bytes_speed]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取存活秒数
     */
    public static long mk_media_source_get_alive_second(MK_MEDIA_SOURCE source) {
        try {
            return (long) mk_media_source_get_alive_second.invokeExact(source.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_alive_second]: " + e.getMessage(), e);
        }
    }

    /**
     * 关闭 MediaSource
     */
    public static boolean mk_media_source_close(MK_MEDIA_SOURCE source, boolean force) {
        try {
            return (int) mk_media_source_close.invokeExact(source.getMemorySegment(), force ? 1 : 0) != 0;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_close]: " + e.getMessage(), e);
        }
    }

    /**
     * 跳转到指定时间戳
     */
    public static boolean mk_media_source_seek_to(MK_MEDIA_SOURCE source, int stamp) {
        try {
            return (int) mk_media_source_seek_to.invokeExact(source.getMemorySegment(), stamp) != 0;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_seek_to]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置播放速度
     */
    public static void mk_media_source_set_speed(MK_MEDIA_SOURCE source, float speed) {
        try {
            mk_media_source_set_speed.invokeExact(source.getMemorySegment(), speed);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_set_speed]: " + e.getMessage(), e);
        }
    }

    /**
     * 查找 MediaSource（异步）
     */
    public static MK_MEDIA_SOURCE mk_media_source_find(String schema, String vhost, String app, String stream,
                                                       int from_mp4, MemorySegment userData, IMKSourceFindCallBack cb) {
        return mk_media_source_find(schema, vhost, app, stream, from_mp4, userData, cb, CALLBACK_ARENA);
    }

    static MK_MEDIA_SOURCE mk_media_source_find(String schema, String vhost, String app, String stream,
                                                       int from_mp4, MemorySegment userData, IMKSourceFindCallBack cb, Arena arena) {
        MemorySegment segment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_source_find.invokeExact(
                    writeCString(arena, schema),
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    from_mp4, userData, segment
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_find]: " + e.getMessage(), e);
        }
        return new MK_MEDIA_SOURCE(result);
    }

    /**
     * 查找 MediaSource（同步）
     */
    public static MK_MEDIA_SOURCE mk_media_source_find2(String schema, String vhost, String app, String stream, int from_mp4) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_media_source_find2(schema, vhost, app, stream, from_mp4, arena);
        }
    }

    static MK_MEDIA_SOURCE mk_media_source_find2(String schema, String vhost, String app, String stream, int from_mp4, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_source_find2.invokeExact(
                    writeCString(arena, schema),
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    from_mp4);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_find2]: " + e.getMessage(), e);
        }
        return new MK_MEDIA_SOURCE(result);
    }


    //==============================================MK_MEDIA_INFO====================================
    /**
     * 获取参数字符串
     */
    public static String mk_media_info_get_params(MK_MEDIA_INFO mediaInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_info_get_params.invokeExact(mediaInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_info_get_params]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取协议类型
     */
    public static String mk_media_info_get_schema(MK_MEDIA_INFO mediaInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_info_get_schema.invokeExact(mediaInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_info_get_schema]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取虚拟主机名
     */
    public static String mk_media_info_get_vhost(MK_MEDIA_INFO mediaInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_info_get_vhost.invokeExact(mediaInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_info_get_vhost]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取应用名
     */
    public static String mk_media_info_get_app(MK_MEDIA_INFO mediaInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_info_get_app.invokeExact(mediaInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_info_get_app]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取流ID
     */
    public static String mk_media_info_get_stream(MK_MEDIA_INFO mediaInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_info_get_stream.invokeExact(mediaInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_info_get_stream]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取主机名/域名
     */
    public static String mk_media_info_get_host(MK_MEDIA_INFO mediaInfo) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_info_get_host.invokeExact(mediaInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_info_get_host]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取端口号
     */
    public static short mk_media_info_get_port(MK_MEDIA_INFO mediaInfo) {
        try {
            return (short) mk_media_info_get_port.invokeExact(mediaInfo.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_info_get_port]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_MEDIA====================================
    /**
     * 创建一个媒体源
     */
    public static MK_MEDIA mk_media_create(String vhost, String app, String stream, float duration, int hls_enabled, int mp4_enabled) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_media_create(vhost, app, stream, duration, hls_enabled, mp4_enabled, arena);
        }
    }

    static MK_MEDIA mk_media_create(String vhost, String app, String stream, float duration, int hls_enabled, int mp4_enabled, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_create.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    duration,
                    hls_enabled,
                    mp4_enabled
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_create]: " + e.getMessage(), e);
        }
        return new MK_MEDIA(result);
    }

    /**
     * 创建一个媒体源（带配置）
     */
    public static MK_MEDIA mk_media_create2(String vhost, String app, String stream, float duration, MK_INI option) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_media_create2(vhost, app, stream, duration, option, arena);
        }
    }

    static MK_MEDIA mk_media_create2(String vhost, String app, String stream, float duration, MK_INI option,Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_create2.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    duration,
                    option.getMemorySegment()
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_create2]: " + e.getMessage(), e);
        }
        return new MK_MEDIA(result);
    }

    /**
     * 销毁媒体源
     */
    public static void mk_media_release(MK_MEDIA media) {
        try {
            mk_media_release.invokeExact(media.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 添加音视频track
     */
    public static void mk_media_init_track(MK_MEDIA media, MK_TRACK track) {
        try {
            mk_media_init_track.invokeExact(media.getMemorySegment(), track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_init_track]: " + e.getMessage(), e);
        }
    }

    /**
     * 初始化完成（单track时加快流生成速度）
     */
    public static void mk_media_init_complete(MK_MEDIA media) {
        try {
            mk_media_init_complete.invokeExact(media.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_init_complete]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入frame对象
     * @return 1成功，0失败
     */
    public static int mk_media_input_frame(MK_MEDIA media, MK_FRAME frame) {
        try {
            return (int) mk_media_input_frame.invokeExact(media.getMemorySegment(), frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_input_frame]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入frame对象
     */
    public static int mk_media_input_frame3(MK_MEDIA media, MemorySegment frame) {
        try {
            return (int) mk_media_input_frame.invokeExact(media.getMemorySegment(), frame);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_input_frame3]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入YUV视频数据
     */
    public static void mk_media_input_yuv(MK_MEDIA media, MemorySegment[] yuv, int[] linesize, long cts) {
        try {
            mk_media_input_yuv.invokeExact(media.getMemorySegment(), yuv, linesize, cts);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_input_yuv]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听MediaSource.close()事件
     */
    public static void mk_media_set_on_close(MK_MEDIA media, IMKMediaCloseCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_close.invokeExact(media.getMemorySegment(), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_close]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听MediaSource.close()事件（带释放回调）
     */
    public static void mk_media_set_on_close2(MK_MEDIA media, IMKMediaCloseCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_close2.invokeExact(media.getMemorySegment(), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_close2]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器seek请求事件
     */
    public static void mk_media_set_on_seek(MK_MEDIA media, IMKSeekEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_seek.invokeExact(media.getMemorySegment(), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_seek]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器seek请求事件（带释放回调）
     */
    public static void mk_media_set_on_seek2(MK_MEDIA media, IMKSeekEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_seek2.invokeExact(media.getMemorySegment(), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_seek2]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器pause请求事件
     */
    public static void mk_media_set_on_pause(MK_MEDIA media, IMKPauseEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_pause.invokeExact(media.getMemorySegment(), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_pause]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器pause请求事件（带释放回调）
     */
    public static void mk_media_set_on_pause2(MK_MEDIA media, IMKPauseEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_pause2.invokeExact(media.getMemorySegment(), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_pause2]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器speed请求事件
     */
    public static void mk_media_set_on_speed(MK_MEDIA media, IMKSpeedEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_speed.invokeExact(media.getMemorySegment(), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_speed]: " + e.getMessage(), e);
        }
    }

    /**
     * 监听播放器speed请求事件（带释放回调）
     */
    public static void mk_media_set_on_speed2(MK_MEDIA media, IMKSpeedEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_speed2.invokeExact(media.getMemorySegment(), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_speed2]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取总的观看人数
     */
    public static int mk_media_total_reader_count(MK_MEDIA media) {
        try {
            return (int) mk_media_total_reader_count.invokeExact(media.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_total_reader_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置MediaSource注册或注销事件回调函数
     */
    public static void mk_media_set_on_regist(MK_MEDIA media, IMKSourceRegisterEventCallBack cb, MemorySegment userData) {
        try {
            mk_media_set_on_regist.invokeExact(media.getMemorySegment(), cb, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_regist]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置MediaSource注册或注销事件回调函数（带释放回调）
     */
    public static void mk_media_set_on_regist2(MK_MEDIA media, IMKSourceRegisterEventCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        try {
            mk_media_set_on_regist2.invokeExact(media.getMemorySegment(), cb, userData, userDataFree);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_set_on_regist2]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始发送一路ps-rtp流
     */
    public static void mk_media_start_send_rtp(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                               int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData) {
        mk_media_start_send_rtp(media, dstUrl, dstPort, ssrc, conType, cb, userData, CALLBACK_ARENA);
    }

    static void mk_media_start_send_rtp(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                               int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData, Arena arena) {
        try {
            mk_media_start_send_rtp.invokeExact(media.getMemorySegment(),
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
    public static void mk_media_start_send_rtp2(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                                int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData,
                                                IMKFreeUserDataCallBack userDataFree) {
        mk_media_start_send_rtp2(media, dstUrl, dstPort, ssrc, conType, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static void mk_media_start_send_rtp2(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                                int conType, IMKSourceSendRtpResultCallBack cb, MemorySegment userData,
                                                IMKFreeUserDataCallBack userDataFree, Arena arena) {
        try {
            mk_media_start_send_rtp2.invokeExact(media.getMemorySegment(),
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
    public static void mk_media_start_send_rtp3(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                                int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb,
                                                MemorySegment userData) {
        mk_media_start_send_rtp3(media, dstUrl, dstPort, ssrc, conType, options, cb, userData, CALLBACK_ARENA);
    }

    static void mk_media_start_send_rtp3(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                                int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb,
                                                MemorySegment userData, Arena arena) {
        try {
            mk_media_start_send_rtp3.invokeExact(media.getMemorySegment(),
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
    public static void mk_media_start_send_rtp4(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                                int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb,
                                                MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        mk_media_start_send_rtp4(media, dstUrl, dstPort, ssrc, conType, options, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static void mk_media_start_send_rtp4(MK_MEDIA media, String dstUrl, short dstPort, String ssrc,
                                                int conType, MK_INI options, IMKSourceSendRtpResultCallBack cb,
                                                MemorySegment userData, IMKFreeUserDataCallBack userDataFree, Arena arena) {
        try {
            mk_media_start_send_rtp4.invokeExact(media.getMemorySegment(),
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
    public static void mk_media_stop_send_rtp(MK_MEDIA media, String ssrc) {
        try {
            mk_media_stop_send_rtp.invokeExact(media.getMemorySegment(), ssrc != null ? ssrc : "");
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_stop_send_rtp]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取所属线程
     */
    public static MK_THREAD mk_media_get_owner_thread(MK_MEDIA media) {
        MemorySegment threadPtr;
        try {
            threadPtr = (MemorySegment) mk_media_get_owner_thread.invokeExact(media.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_get_owner_thread]: " + e.getMessage(), e);
        }
        return new MK_THREAD(threadPtr);
    }


    // 继续在 ZLMApi.java 中添加以下内容（接之前的代码）

    //==============================================MK_AUTH_INVOKER====================================
    /**
     * 执行鉴权结果
     * @param invoker 鉴权调用器对象
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     */
    public static void mk_auth_invoker_do(MK_AUTH_INVOKER invoker, String errMsg) {
        try (Arena arena = Arena.ofConfined()) {
            mk_auth_invoker_do(invoker, errMsg, arena);
        }
    }

    static void mk_auth_invoker_do(MK_AUTH_INVOKER invoker, String errMsg, Arena arena) {
        MemorySegment errMsgSegment = errMsg != null ? writeCString(arena, errMsg) : MemorySegment.NULL;
        try {
            mk_auth_invoker_do.invokeExact(invoker.getMemorySegment(), errMsgSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_auth_invoker_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 克隆MK_AUTH_INVOKER对象
     * @param invoker 鉴权调用器对象
     * @return 克隆后的对象
     */
    public static MK_AUTH_INVOKER mk_auth_invoker_clone(MK_AUTH_INVOKER invoker) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_auth_invoker_clone.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_auth_invoker_clone]: " + e.getMessage(), e);
        }
        return new MK_AUTH_INVOKER(result);
    }

    /**
     * 销毁堆上的克隆对象
     * @param invoker 鉴权调用器对象
     */
    public static void mk_auth_invoker_clone_release(MK_AUTH_INVOKER invoker) {
        try {
            mk_auth_invoker_clone_release.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_auth_invoker_clone_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_BUFFER====================================
    /**
     * 创建buffer对象（从字符串）
     * @param data 数据
     * @return buffer对象
     */
    public static MK_BUFFER mk_buffer_from_char(String data) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_buffer_from_char(data, arena);
        }
    }

    static MK_BUFFER mk_buffer_from_char(String data, Arena arena) {
        MemorySegment dataSegment = writeCString(arena, data);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_buffer_from_char.invokeExact(dataSegment, data.length(), MemorySegment.NULL, MemorySegment.NULL);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_from_char]: " + e.getMessage(), e);
        }
        return new MK_BUFFER(result);
    }

    /**
     * 创建buffer对象（零拷贝，带释放回调）
     * @param data 数据指针
     * @param len 数据长度
     * @param freeCb 释放回调
     * @param userData 用户数据
     */
    public static MK_BUFFER mk_buffer_from_char_with_cb(MemorySegment data, long len, IMKBufferFreeCallBack freeCb, MemorySegment userData) {
        return mk_buffer_from_char_with_cb(data, len, freeCb, userData, CALLBACK_ARENA);
    }

    static MK_BUFFER mk_buffer_from_char_with_cb(MemorySegment data, long len, IMKBufferFreeCallBack freeCb, MemorySegment userData, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_buffer_from_char.invokeExact(data, len, freeCb.toUpcall(arena), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_from_char_with_cb]: " + e.getMessage(), e);
        }
        return new MK_BUFFER(result);
    }

    /**
     * 增加引用
     */
    public static MK_BUFFER mk_buffer_ref(MK_BUFFER buffer) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_buffer_ref.invokeExact(buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_ref]: " + e.getMessage(), e);
        }
        return new MK_BUFFER(result);
    }

    /**
     * 减少引用
     */
    public static void mk_buffer_unref(MK_BUFFER buffer) {
        try {
            mk_buffer_unref.invokeExact(buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_unref]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取数据指针
     */
    public static MemorySegment mk_buffer_get_data(MK_BUFFER buffer) {
        try {
            return (MemorySegment) mk_buffer_get_data.invokeExact(buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_get_data]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取数据大小
     */
    public static long mk_buffer_get_size(MK_BUFFER buffer) {
        try {
            return (long) mk_buffer_get_size.invokeExact(buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_get_size]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_FLV_RECORDER====================================
    /**
     * 创建FLV录制器
     * @return FLV录制器对象
     */
    public static MK_FLV_RECORDER mk_flv_recorder_create() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_flv_recorder_create.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException("[mk_flv_recorder_create]: " + e.getMessage(), e);
        }
        return new MK_FLV_RECORDER(result);
    }

    /**
     * 释放FLV录制器
     */
    public static void mk_flv_recorder_release(MK_FLV_RECORDER recorder) {
        try {
            mk_flv_recorder_release.invokeExact(recorder.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_flv_recorder_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 开始录制FLV
     * @param vhost 虚拟主机，一般为 __defaultVhost__
     * @param app 绑定的RtmpMediaSource的app名
     * @param stream 绑定的RtmpMediaSource的stream名
     * @param filePath 文件存放地址
     * @return 0:开始成功，-1:失败
     */
    public static int mk_flv_recorder_start(MK_FLV_RECORDER recorder, String vhost, String app, String stream, String filePath) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_flv_recorder_start(recorder, vhost, app, stream, filePath, arena);
        }
    }

    static int mk_flv_recorder_start(MK_FLV_RECORDER recorder, String vhost, String app, String stream, String filePath, Arena arena) {
        MemorySegment vhostSegment = vhost != null ? writeCString(arena, vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? writeCString(arena, app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? writeCString(arena, stream) : MemorySegment.NULL;
        MemorySegment filePathSegment = filePath != null ? writeCString(arena, filePath) : MemorySegment.NULL;
        try {
            return (int) mk_flv_recorder_start.invokeExact(recorder.getMemorySegment(), vhostSegment, appSegment, streamSegment, filePathSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_flv_recorder_start]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_FRAME====================================

    /**
     * 创建frame对象
     */
    public static MK_FRAME mk_frame_create(int codecId, long dts, long pts, byte[] data) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment dataSegment = arena.allocate(data.length);
            dataSegment.copyFrom(MemorySegment.ofArray(data));
            return mk_frame_create(codecId, dts, pts, dataSegment, data.length, null, null, arena);
        }
    }

    public static MK_FRAME mk_frame_create(int codecId, long dts, long pts,
                                                MemorySegment data, long size,
                                                IMKFrameDataReleaseCallBack cb, MemorySegment userData) {
        return mk_frame_create(codecId, dts, pts, data, size, cb, userData, CALLBACK_ARENA);
    }

    static MK_FRAME mk_frame_create(int codecId, long dts, long pts,
                                                MemorySegment data, long size,
                                                IMKFrameDataReleaseCallBack cb, MemorySegment userData,Arena arena) {

        try {
            MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
            MemorySegment segment = userData == null ? MemorySegment.NULL : userData;
            return new MK_FRAME((MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, data, size, cbSegment, segment));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_create]: " + e.getMessage(), e);
        }
    }



    /**
     * 创建frame对象（带用户数据释放回调）
     */
    public static MK_FRAME mk_frame_create2(int codecId, long dts, long pts,
                                            MemorySegment data, long size,
                                            IMKFrameDataReleaseCallBack cb, MemorySegment userData,
                                            IMKFreeUserDataCallBack userDataFree) {
        return mk_frame_create2(codecId, dts, pts, data, size, cb, userData, userDataFree, CALLBACK_ARENA);
    }

    static MK_FRAME mk_frame_create2(int codecId, long dts, long pts,
                                            MemorySegment data, long size,
                                            IMKFrameDataReleaseCallBack cb, MemorySegment userData,
                                            IMKFreeUserDataCallBack userDataFree, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment result;
        try {
            result = (MemorySegment) mk_frame_create2.invokeExact(codecId, dts, pts, data, size, cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_create2]: " + e.getMessage(), e);
        }
        return new MK_FRAME(result);
    }

    /**
     * 极速路径：无回调（数据由 Native 内部拷贝），零分配，无分支
     */
    private static MemorySegment mk_frame_create_fast(int codecId, long dts, long pts,
                                                      MemorySegment data, long size) {
        try {
            // 直接调用 Native，传入 NULL 回调表示内部拷贝
            return (MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, data, size,
                    MemorySegment.NULL, MemorySegment.NULL);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_create_fast]" + e.getMessage(), e);
        }
    }

    public static MemorySegment mk_frame_create3(int codecId, long dts, long pts,
                                                 MemorySegment data, long size,
                                                 IMKFrameDataReleaseCallBack cb, MemorySegment userData) {
        // 分支预测：如果不需要回调，走极速路径，避免 toUpcall 和分支跳转
        if (cb == null && userData == null) {
            return mk_frame_create_fast(codecId, dts, pts, data, size);
        }
        return mk_frame_create3(codecId, dts, pts, data, size, cb, userData, CALLBACK_ARENA);
    }

    static MemorySegment mk_frame_create3(int codecId, long dts, long pts,
                                                 MemorySegment data, long size,
                                                 IMKFrameDataReleaseCallBack cb, MemorySegment userData, Arena arena) {

        try {
            MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
            MemorySegment segment = userData == null ? MemorySegment.NULL : userData;
            return (MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, data, size, cbSegment, segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_create]: " + e.getMessage(), e);
        }
    }

    /**
     * 高频推流入口：创建 frame、输入媒体源，并在 finally 中释放 frame 引用。
     *
     * <p>该方法不接管 data 的生命周期；cb 为 null 时 ZLMediaKit 内部会复制帧数据。
     * 极限性能场景建议复用 native MemorySegment，避免每帧分配和 byte[] 拷贝。</p>
     *
     * @return mk_media_input_frame 的返回值，1 表示成功。
     */
    public static int mk_media_input_frame(MK_MEDIA media, int codecId, long dts, long pts,
                                           MemorySegment data, long size) {
        return mk_media_input_frame(media, codecId, dts, pts, data, size, null, null, CALLBACK_ARENA);
    }

    /**
     * 便捷推流入口：从 byte[] 创建 frame、输入媒体源，并自动释放 frame 引用。
     *
     * <p>该方法每帧会分配临时 native 内存并复制 byte[]。性能敏感场景优先使用
     * {@link #mk_media_input_frame(MK_MEDIA, int, long, long, MemorySegment, long)}。</p>
     *
     * @return mk_media_input_frame 的返回值，1 表示成功。
     */
    public static int mk_media_input_frame(MK_MEDIA media, int codecId, long dts, long pts, byte[] data) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment dataSegment = arena.allocate(data.length);
            dataSegment.copyFrom(MemorySegment.ofArray(data));
            return mk_media_input_frame(media, codecId, dts, pts, dataSegment, data.length, null, null, arena);
        }
    }

    public static int mk_frame(MK_MEDIA mkMedia,int codecId, long dts, long pts,
                               MemorySegment data, long size,
                               IMKFrameDataReleaseCallBack cb, MemorySegment userData) {
        return mk_media_input_frame(mkMedia, codecId, dts, pts, data, size, cb, userData, CALLBACK_ARENA);
    }

    static int mk_media_input_frame(MK_MEDIA mkMedia,int codecId, long dts, long pts,
                                    MemorySegment data, long size,
                                    IMKFrameDataReleaseCallBack cb, MemorySegment userData, Arena arena) {

        MemorySegment frame = MemorySegment.NULL;
        try {
            MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
            MemorySegment segment = userData == null ? MemorySegment.NULL : userData;
            frame = (MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, data, size, cbSegment, segment);
            return (int) mk_media_input_frame.invokeExact(mkMedia.getMemorySegment(), frame);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_input_frame]: " + e.getMessage(), e);
        } finally {
            if (frame != MemorySegment.NULL) {
                mk_frame_unref3(frame);
            }
        }
    }

    /**
     * 减引用frame对象
     */
    public static void mk_frame_unref(MK_FRAME frame) {
        try {
            mk_frame_unref.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_unref]: " + e.getMessage(), e);
        }
    }

    public static void mk_frame_unref3(MemorySegment frame) {
        try {
            mk_frame_unref.invokeExact(frame);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_unref]: " + e.getMessage(), e);
        }
    }

    /**
     * 减引用frame对象（通过MemorySegment）
     */
    public static void mk_frame_unref_segment(MemorySegment frame) {
        try {
            mk_frame_unref.invokeExact(frame);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_unref_segment]: " + e.getMessage(), e);
        }
    }

    /**
     * 引用frame对象
     * @return 新的对象引用
     */
    public static MK_FRAME mk_frame_ref(MK_FRAME frame) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_frame_ref.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_ref]: " + e.getMessage(), e);
        }
        return new MK_FRAME(result);
    }

    /**
     * 获取frame编码codec类型
     */
    public static int mk_frame_codec_id(MK_FRAME frame) {
        try {
            return (int) mk_frame_codec_id.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_codec_id]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧编码codec名称
     */
    public static String mk_frame_codec_name(MK_FRAME frame) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_frame_codec_name.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_codec_name]: " + e.getMessage(), e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 帧是否为视频
     * @return 1:视频, 0:音频
     */
    public static int mk_frame_is_video(MK_FRAME frame) {
        try {
            return (int) mk_frame_is_video.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_is_video]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧数据指针
     */
    public static MemorySegment mk_frame_get_data(MK_FRAME frame) {
        try {
            return (MemorySegment) mk_frame_get_data.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_data]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧数据指针长度
     */
    public static long mk_frame_get_data_size(MK_FRAME frame) {
        try {
            return (long) mk_frame_get_data_size.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_data_size]: " + e.getMessage(), e);
        }
    }

    /**
     * 返回帧数据前缀长度
     */
    public static long mk_frame_get_data_prefix_size(MK_FRAME frame) {
        try {
            return (long) mk_frame_get_data_prefix_size.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_data_prefix_size]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取解码时间戳，单位毫秒
     */
    public static long mk_frame_get_dts(MK_FRAME frame) {
        try {
            return (long) mk_frame_get_dts.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_dts]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取显示时间戳，单位毫秒
     */
    public static long mk_frame_get_pts(MK_FRAME frame) {
        try {
            return (long) mk_frame_get_pts.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_pts]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧标志位
     */
    public static int mk_frame_get_flags(MK_FRAME frame) {
        try {
            return (int) mk_frame_get_flags.invokeExact(frame.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_flags]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_FRAME_MERGER====================================
    /**
     * 创建帧合并器
     * @param type 起始头类型: 0=none, 1=h264_prefix/AnnexB(0x00 00 00 01), 2=mp4_nal_size(avcC)
     * @return 帧合并器
     */
    public static MK_FRAME_MERGER mk_frame_merger_create(int type) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_frame_merger_create.invokeExact(type);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_merger_create]: " + e.getMessage(), e);
        }
        return new MK_FRAME_MERGER(result);
    }

    /**
     * 销毁帧合并器
     */
    public static void mk_frame_merger_release(MK_FRAME_MERGER merger) {
        try {
            mk_frame_merger_release.invokeExact(merger.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_merger_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 清空merger对象缓冲，方便复用
     */
    public static void mk_frame_merger_clear(MK_FRAME_MERGER merger) {
        try {
            mk_frame_merger_clear.invokeExact(merger.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_merger_clear]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入frame到merger对象并合并
     * @param frame 帧数据
     * @param cb 帧合并回调函数
     * @param userData 帧合并回调函数用户数据指针
     */
    public static void mk_frame_merger_input(MK_FRAME_MERGER merger, MK_FRAME frame, IMKFrameMergerCallBack cb, MemorySegment userData) {
        mk_frame_merger_input(merger, frame, cb, userData, CALLBACK_ARENA);
    }

    static void mk_frame_merger_input(MK_FRAME_MERGER merger, MK_FRAME frame, IMKFrameMergerCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        try {
            mk_frame_merger_input.invokeExact(merger.getMemorySegment(), frame.getMemorySegment(), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_merger_input]: " + e.getMessage(), e);
        }
    }

    /**
     * 强制flush merger对象缓冲
     */
    public static void mk_frame_merger_flush(MK_FRAME_MERGER merger) {
        try {
            mk_frame_merger_flush.invokeExact(merger.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_merger_flush]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_H264_SPLITTER====================================
    /**
     * 创建H264/H265分帧器
     * @param cb 分帧回调函数
     * @param userData 回调用户数据指针
     * @param isH265 是否是H265（1: H265, 0: H264）
     * @return 分帧器对象
     */
    public static MK_H264_SPLITTER mk_h264_splitter_create(IMKH264SplitterFrameCallBack cb, MemorySegment userData, int isH265) {
        return mk_h264_splitter_create(cb, userData, isH265, CALLBACK_ARENA);
    }

    static MK_H264_SPLITTER mk_h264_splitter_create(IMKH264SplitterFrameCallBack cb, MemorySegment userData, int isH265, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment result;
        try {
            result = (MemorySegment) mk_h264_splitter_create.invokeExact(cbSegment, userData, isH265);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_h264_splitter_create]: " + e.getMessage(), e);
        }
        return new MK_H264_SPLITTER(result);
    }

    /**
     * 创建H264/H265分帧器（带用户数据释放回调）
     * @param cb 分帧回调函数
     * @param userData 回调用户数据指针
     * @param userDataFree 用户数据释放回调
     * @param isH265 是否是H265
     * @return 分帧器对象
     */
    public static MK_H264_SPLITTER mk_h264_splitter_create2(IMKH264SplitterFrameCallBack cb, MemorySegment userData,
                                                            IMKFreeUserDataCallBack userDataFree, int isH265) {
        return mk_h264_splitter_create2(cb, userData, userDataFree, isH265, CALLBACK_ARENA);
    }

    static MK_H264_SPLITTER mk_h264_splitter_create2(IMKH264SplitterFrameCallBack cb, MemorySegment userData,
                                                            IMKFreeUserDataCallBack userDataFree, int isH265, Arena arena) {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment segment = userData == null ? MemorySegment.NULL : userData;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment result;
        try {
            result = (MemorySegment) mk_h264_splitter_create2.invokeExact(cbSegment, segment, freeSegment, isH265);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_h264_splitter_create2]: " + e.getMessage(), e);
        }
        return new MK_H264_SPLITTER(result);
    }

    /**
     * 删除H264/H265分帧器
     */
    public static void mk_h264_splitter_release(MK_H264_SPLITTER splitter) {
        try {
            mk_h264_splitter_release.invokeExact(splitter.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_h264_splitter_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 输入数据并分帧（MemorySegment）
     * @param data 数据指针
     * @param size 数据长度
     */
    public static void mk_h264_splitter_input_data(MK_H264_SPLITTER splitter, MemorySegment data, int size) {
        try {
            mk_h264_splitter_input_data.invokeExact(splitter.getMemorySegment(), data, size);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_h264_splitter_input_data]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_HTTP_ACCESS_PATH_INVOKER====================================
    /**
     * 执行 HTTP 路径访问鉴权结果
     * @param invoker 鉴权调用器对象
     * @param errMsg 如果为空，则代表鉴权通过，否则为错误提示
     * @param accessPath 允许或禁止访问的根目录
     * @param cookieLifeSecond 鉴权cookie有效期（秒）
     */
    public static void mk_http_access_path_invoker_do(MK_HTTP_ACCESS_PATH_INVOKER invoker, String errMsg, String accessPath, int cookieLifeSecond) {
        try (Arena arena = Arena.ofConfined()) {
            mk_http_access_path_invoker_do(invoker, errMsg, accessPath, cookieLifeSecond, arena);
        }
    }

    static void mk_http_access_path_invoker_do(MK_HTTP_ACCESS_PATH_INVOKER invoker, String errMsg, String accessPath, int cookieLifeSecond, Arena arena) {
        MemorySegment errMsgSegment = writeCString(arena, errMsg);
        MemorySegment accessPathSegment = writeCString(arena, accessPath);
        try {
            mk_http_access_path_invoker_do.invokeExact(invoker.getMemorySegment(), errMsgSegment, accessPathSegment, cookieLifeSecond);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_access_path_invoker_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 克隆 MK_HTTP_ACCESS_PATH_INVOKER 对象
     */
    public static MK_HTTP_ACCESS_PATH_INVOKER mk_http_access_path_invoker_clone(MK_HTTP_ACCESS_PATH_INVOKER invoker) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_http_access_path_invoker_clone.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_access_path_invoker_clone]: " + e.getMessage(), e);
        }
        return new MK_HTTP_ACCESS_PATH_INVOKER(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public static void mk_http_access_path_invoker_clone_release(MK_HTTP_ACCESS_PATH_INVOKER invoker) {
        try {
            mk_http_access_path_invoker_clone_release.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_access_path_invoker_clone_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_HTTP_BODY====================================
    /**
     * 从字符串创建 HttpBody
     * @param str 字符串内容
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY mk_http_body_from_string(String str) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_http_body_from_string(str, arena);
        }
    }

    static MK_HTTP_BODY mk_http_body_from_string(String str, Arena arena) {
        MemorySegment strSegment = writeCString(arena, str);
        long len = utf8Length(str);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_http_body_from_string.invokeExact(strSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_body_from_string]: " + e.getMessage(), e);
        }
        return new MK_HTTP_BODY(result);
    }

    /**
     * 从字符串创建 HttpBody（指定长度）
     */
    public static MK_HTTP_BODY mk_http_body_from_string_len(String str, long len) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_http_body_from_string_len(str, len, arena);
        }
    }

    static MK_HTTP_BODY mk_http_body_from_string_len(String str, long len, Arena arena) {
        MemorySegment strSegment = writeCString(arena, str);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_http_body_from_string.invokeExact(strSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_body_from_string_len]: " + e.getMessage(), e);
        }
        return new MK_HTTP_BODY(result);
    }

    /**
     * 从 Buffer 创建 HttpBody
     */
    public static MK_HTTP_BODY mk_http_body_from_buffer(MK_BUFFER buffer) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_http_body_from_buffer.invokeExact(buffer.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_body_from_buffer]: " + e.getMessage(), e);
        }
        return new MK_HTTP_BODY(result);
    }

    /**
     * 从文件创建 HttpBody
     */
    public static MK_HTTP_BODY mk_http_body_from_file(String filePath) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_http_body_from_file(filePath, arena);
        }
    }

    static MK_HTTP_BODY mk_http_body_from_file(String filePath, Arena arena) {
        MemorySegment filePathSegment = writeCString(arena, filePath);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_http_body_from_file.invokeExact(filePathSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_body_from_file]: " + e.getMessage(), e);
        }
        return new MK_HTTP_BODY(result);
    }

    /**
     * 从 Multipart Form 创建 HttpBody
     * @param keyValSegment 参数 key-value 数组，以 NULL 结尾
     * @param filePath 文件完整路径
     */
    public static MK_HTTP_BODY mk_http_body_from_multi_form(MemorySegment keyValSegment, String filePath) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_http_body_from_multi_form(keyValSegment, filePath, arena);
        }
    }

    static MK_HTTP_BODY mk_http_body_from_multi_form(MemorySegment keyValSegment, String filePath, Arena arena) {
        MemorySegment filePathSegment = writeCString(arena, filePath);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_http_body_from_multi_form.invokeExact(keyValSegment, filePathSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_body_from_multi_form]: " + e.getMessage(), e);
        }
        return new MK_HTTP_BODY(result);
    }

    /**
     * 销毁 HttpBody 对象
     */
    public static void mk_http_body_release(MK_HTTP_BODY httpBody) {
        try {
            mk_http_body_release.invokeExact(httpBody.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_body_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_HTTP_RESPONSE_INVOKER====================================
    /**
     * 发送 HTTP 响应（使用 HttpBody 对象）
     * @param invoker 响应调用器对象
     * @param responseCode HTTP 状态码，例如 200
     * @param headerSegment 响应头数组
     * @param responseBody Body 对象
     */
    public static void mk_http_response_invoker_do(MK_HTTP_RESPONSE_INVOKER invoker, int responseCode,
                                                   MemorySegment headerSegment, MK_HTTP_BODY responseBody) {
        MemorySegment bodySegment = responseBody != null ? responseBody.getMemorySegment() : MemorySegment.NULL;
        try {
            mk_http_response_invoker_do.invokeExact(invoker.getMemorySegment(), responseCode, headerSegment, bodySegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_response_invoker_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送 HTTP 响应（使用字符串响应体）
     */
    public static void mk_http_response_invoker_do_string(MK_HTTP_RESPONSE_INVOKER invoker, int responseCode,
                                                          MemorySegment headerSegment, String responseContent) {
        try (Arena arena = Arena.ofConfined()) {
            mk_http_response_invoker_do_string(invoker, responseCode, headerSegment, responseContent, arena);
        }
    }

    static void mk_http_response_invoker_do_string(MK_HTTP_RESPONSE_INVOKER invoker, int responseCode,
                                                          MemorySegment headerSegment, String responseContent, Arena arena) {
        MemorySegment contentSegment = writeCString(arena, responseContent);
        try {
            mk_http_response_invoker_do_string.invokeExact(invoker.getMemorySegment(), responseCode, headerSegment, contentSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_response_invoker_do_string]: " + e.getMessage(), e);
        }
    }

    /**
     * 发送文件作为响应（支持 Range 请求）
     */
    public static void mk_http_response_invoker_do_file(MK_HTTP_RESPONSE_INVOKER invoker, MK_PARSER requestParser,
                                                        MemorySegment headerSegment, String responseFilePath) {
        try (Arena arena = Arena.ofConfined()) {
            mk_http_response_invoker_do_file(invoker, requestParser, headerSegment, responseFilePath, arena);
        }
    }

    static void mk_http_response_invoker_do_file(MK_HTTP_RESPONSE_INVOKER invoker, MK_PARSER requestParser,
                                                        MemorySegment headerSegment, String responseFilePath, Arena arena) {
        MemorySegment filePathSegment = writeCString(arena, responseFilePath);
        MemorySegment parserSegment = requestParser != null ? requestParser.getMemorySegment() : MemorySegment.NULL;
        try {
            mk_http_response_invoker_do_file.invokeExact(invoker.getMemorySegment(), parserSegment, headerSegment, filePathSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_response_invoker_do_file]: " + e.getMessage(), e);
        }
    }

    /**
     * 克隆 MK_HTTP_RESPONSE_INVOKER 对象
     */
    public static MK_HTTP_RESPONSE_INVOKER mk_http_response_invoker_clone(MK_HTTP_RESPONSE_INVOKER invoker) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_http_response_invoker_clone.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_response_invoker_clone]: " + e.getMessage(), e);
        }
        return new MK_HTTP_RESPONSE_INVOKER(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public static void mk_http_response_invoker_clone_release(MK_HTTP_RESPONSE_INVOKER invoker) {
        try {
            mk_http_response_invoker_clone_release.invokeExact(invoker.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_http_response_invoker_clone_release]: " + e.getMessage(), e);
        }
    }


    //==============================================MK_INI====================================
    /**
     * 创建 INI 配置对象
     * @return INI 配置对象
     */
    public static MK_INI mk_ini_create() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_ini_create.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_create]: " + e.getMessage(), e);
        }
        return new MK_INI(result);
    }

    /**
     * 获取全局默认 INI 配置
     * @return 全局默认 INI 配置
     */
    public static MK_INI mk_ini_default() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_ini_default.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_default]: " + e.getMessage(), e);
        }
        return new MK_INI(result);
    }

    /**
     * 销毁 INI 配置对象
     */
    public static void mk_ini_release(MK_INI ini) {
        try {
            mk_ini_release.invokeExact(ini.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 从字符串加载配置内容
     */
    public static void mk_ini_load_string(MK_INI ini, String str) {
        try (Arena arena = Arena.ofConfined()) {
            mk_ini_load_string(ini, str, arena);
        }
    }

    static void mk_ini_load_string(MK_INI ini, String str,Arena arena) {

        try {
            MemorySegment strSegment = writeCString(arena, str);
            mk_ini_load_string.invokeExact(ini.getMemorySegment(), strSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_load_string]: " + e.getMessage(), e);
        }
    }

    /**
     * 从文件加载配置
     */
    public static void mk_ini_load_file(MK_INI ini, String filePath) {
        try (Arena arena = Arena.ofConfined()) {
            mk_ini_load_file(ini, filePath, arena);
        }
    }

    static void mk_ini_load_file(MK_INI ini, String filePath,Arena arena) {
        try {
            MemorySegment fileSegment = writeCString(arena, filePath) ;
            mk_ini_load_file.invokeExact(ini.getMemorySegment(), fileSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_load_file]: " + e.getMessage(), e);
        }
    }

    /**
     * 添加或覆盖配置项（字符串）
     */
    public static void mk_ini_set_option(MK_INI ini, String key, String value) {
        try (Arena arena = Arena.ofConfined()) {
            mk_ini_set_option(ini, key, value, arena);
        }
    }

    static void mk_ini_set_option(MK_INI ini, String key, String value,Arena arena) {
        try{
            mk_ini_set_option.invokeExact(ini.getMemorySegment(), writeCString(arena, key), writeCString(arena, value));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_set_option]: " + e.getMessage(), e);
        }
    }

    /**
     * 添加或覆盖配置项（整型）
     */
    public static void mk_ini_set_option_int(MK_INI ini, String key, int value) {
        try (Arena arena = Arena.ofConfined()) {
            mk_ini_set_option_int(ini, key, value, arena);
        }
    }

    static void mk_ini_set_option_int(MK_INI ini, String key, int value,Arena arena) {
        try {
            MemorySegment keySegment = writeCString(arena, key);
            mk_ini_set_option_int.invokeExact(ini.getMemorySegment(), keySegment, value);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_set_option_int]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取配置项
     */
    public static String mk_ini_get_option(MK_INI ini, String key) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_ini_get_option(ini, key, arena);
        }
    }

    static String mk_ini_get_option(MK_INI ini, String key,Arena arena) {
        MemorySegment result;
        try {
            MemorySegment keySegment = writeCString(arena, key);
            result = (MemorySegment) mk_ini_get_option.invokeExact(ini.getMemorySegment(), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_get_option]: " + e.getMessage(), e);
        }
        return  readCString(result);
    }

    /**
     * 删除配置项
     * @return true 表示成功，false 表示该配置不存在
     */
    public static boolean mk_ini_del_option(MK_INI ini, String key) {
        try (Arena arena = Arena.ofConfined()) {
            return mk_ini_del_option(ini, key, arena);
        }
    }

    static boolean mk_ini_del_option(MK_INI ini, String key,Arena arena) {
        int result;
        try {
            MemorySegment keySegment = writeCString(arena, key);
            result = (int) mk_ini_del_option.invokeExact(ini.getMemorySegment(), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_del_option]: " + e.getMessage(), e);
        }
        return result == 1;
    }

    /**
     * 导出为配置内容字符串
     */
    public static String mk_ini_dump_string(MK_INI ini) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_ini_dump_string.invokeExact(ini.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_dump_string]: " + e.getMessage(), e);
        }
        if (result == null) return null;
        String content = readCString(result);
        // 释放 C 层分配的内存
        try {
            mk_free.invokeExact(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_dump_string:free]: " + e.getMessage(), e);
        }
        return content;
    }

    /**
     * 导出配置文件到文件
     */
    public static void mk_ini_dump_file(MK_INI ini, String filePath) {
        try (Arena arena = Arena.ofConfined()) {
            mk_ini_dump_file(ini, filePath, arena);
        }
    }

    static void mk_ini_dump_file(MK_INI ini, String filePath,Arena arena) {
        try {
            MemorySegment fileSegment = writeCString(arena, filePath);
            mk_ini_dump_file.invokeExact(ini.getMemorySegment(), fileSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_dump_file]: " + e.getMessage(), e);
        }
    }

    /**
     * 释放 C 层分配的内存
     */
    public static void mk_free(MemorySegment ptr) {
        try {
            mk_free.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_free]: " + e.getMessage(), e);
        }
    }

    // ==================== mk_webrtc.h ====================
    /**
     * webrtc交换sdp，根据offer sdp生成answer sdp
     *  user_data 回调用户指针
     *  cb 回调函数
     *  type webrtc插件类型，支持echo,play,push
     *  offer webrtc offer sdp
     *  url rtc url, 例如 rtc://__defaultVhost/app/stream?key1=val1&key2=val2
     */
    public static void mk_webrtc_get_answer_sdp(MemorySegment user_data, IMKWebRtcGetAnwerSdpCallBack cb, String type, String offer, String url) {
        mk_webrtc_get_answer_sdp(user_data, cb, type, offer, url, CALLBACK_ARENA);
    }

    public static void mk_webrtc_get_answer_sdp(MemorySegment user_data, IMKWebRtcGetAnwerSdpCallBack cb, String type, String offer, String url, Arena arena){
        try {
            mk_webrtc_get_answer_sdp.invokeExact(user_data,
                        cb.toUpcall(arena),
                        writeCString(arena, type),
                        writeCString(arena, offer),
                        writeCString(arena, url)) ;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_webrtc_get_answer_sdp]:"+ e.getMessage(), e);
        }


    }

    public static void mk_webrtc_get_answer_sdp2(MemorySegment user_data, IMKFreeUserDataCallBack user_data_free, IMKWebRtcGetAnwerSdpCallBack cb, String type, String offer, String url) {
        mk_webrtc_get_answer_sdp2(user_data, user_data_free, cb, type, offer, url, CALLBACK_ARENA);
    }

    static void mk_webrtc_get_answer_sdp2(MemorySegment user_data, IMKFreeUserDataCallBack user_data_free, IMKWebRtcGetAnwerSdpCallBack cb, String type, String offer, String url,Arena arena){
        try {
            mk_webrtc_get_answer_sdp2.invokeExact(user_data,
                    user_data_free.toUpcall(arena),
                    cb.toUpcall(arena),
                    writeCString(arena, type),
                    writeCString(arena, offer),
                    writeCString(arena, url)) ;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_webrtc_get_answer_sdp2]:"+ e.getMessage(), e);
        }

    }



    //=====================================================Server========================
    /**
     * 创建http[s]服务器
     *
     * @param port htt监听端口，推荐80，传入0则随机分配
     * @param ssl  是否为ssl类型服务器
     * @return 0:失败,非0:端口号
     */
    public static int mk_http_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_http_server_start.invokeExact((short) port, ssl ? 1 : 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start HTTP server", e);
        }
    }
    /**
     * 创建rtsp[s]服务器
     *
     * @param port rtsp监听端口，推荐554，传入0则随机分配
     * @param ssl  是否为ssl类型服务器
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtsp_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_rtsp_server_start.invokeExact((short) port, ssl ? 1 : 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTSP server", e);
        }
    }

    /**
     * 创建rtmp[s]服务器
     *
     * @param port rtmp监听端口，推荐1935，传入0则随机分配
     * @param ssl  是否为ssl类型服务器
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtmp_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_rtmp_server_start.invokeExact((short) port, ssl ? 1 : 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTMP server", e);
        }
    }
    /**
     * 创建rtp服务器
     *
     * @param port rtp监听端口(包括udp/tcp)
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtp_server_start(int port, boolean ssl) {
        try {
            return ((short) mk_rtp_server_start.invokeExact((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTMP server", e);
        }
    }
    /**
     * 创建rtp服务器
     *
     * @param port rtp监听端口(包括udp/tcp)
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtp_server_start(int port) {
        try {
            return ((short) mk_rtp_server_start.invokeExact((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTP server", e);
        }
    }

    /**
     * 创建rtc服务器
     *
     * @param port rtc监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_rtc_server_start(int port) {
        try {
            return ((short) mk_rtc_server_start.invokeExact((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start RTC server", e);
        }
    }

    /**
     * 创建websocket[s]信令服务器
     *
     * @param port websocket监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_signaling_server_start(int port) {
        try {
            return ((short) mk_signaling_server_start.invokeExact((short) port, 0)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start Signaling server", e);
        }
    }

    /**
     * 创建ice服务器
     *
     * @param port ice监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_ice_server_start(int port) {
        try {
            return ((short) mk_ice_server_start.invokeExact((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start ICE server", e);
        }
    }

    /**
     * 创建srt服务器
     *
     * @param port srt监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_srt_server_start(int port) {
        try {
            return ((short) mk_srt_server_start.invokeExact((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start SRT server", e);
        }
    }

    /**
     * 创建shell服务器
     *
     * @param port shell监听端口
     * @return 0:失败,非0:端口号
     */
    public static int mk_shell_server_start(int port) {
        try {
            return ((short) mk_shell_server_start.invokeExact((short) port)) & 0xFFFF;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to start Shell server", e);
        }
    }
    /**
     * 关闭所有服务器，请在main函数退出时调用
     */
    public static void mk_stop_all_server() {
        try {
            mk_stop_all_server.invokeExact();
            System.out.println("All servers stopped");
        } catch (Throwable e) {
            throw new RuntimeException("Failed to stop servers", e);
        }
    }



}
