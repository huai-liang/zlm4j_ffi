package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKProxyPlayerCallBack;
import java.lang.foreign.*;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.Util.Util.allocateString;


public final class MK_PROXY_PLAYER implements AutoCloseable {
    private final MemorySegment ptr;
    private final Arena sharedArena;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private MK_PROXY_PLAYER(MemorySegment ptr, Arena arena) {
        this.ptr = Objects.requireNonNull(ptr, "Proxy player pointer cannot be null");
        this.sharedArena = Objects.requireNonNull(arena, "Arena cannot be null");
    }
    public MemorySegment getPointer() { return ptr; }
    public boolean isAlive() { return !closed.get() && ptr.address() != 0;  }
    public boolean isClosed() {  return closed.get();  }

    /**
     * 创建一个代理播放器
     *
     * @param vhost       虚拟主机名，一般为 __defaultVhost__
     * @param app         应用名
     * @param stream      流名
     * @param hls_enabled 是否生成 HLS
     * @param mp4_enabled 是否生成 MP4
     * @return 代理播放器实例
     * @throws IllegalStateException 如果创建失败
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create(String vhost, String app, String stream,
                                                         int hls_enabled, int mp4_enabled) {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_proxy_player_create.invoke(
                    allocateString(Arena.ofAuto(), vhost),
                    allocateString(Arena.ofAuto(), app),
                    allocateString(Arena.ofAuto(), stream),
                    hls_enabled,
                    mp4_enabled
            );
            return new MK_PROXY_PLAYER(ptr, arena);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player", e);
        }
    }

    /**
     * 创建一个代理播放器（带配置选项）
     *
     * @param vhost  虚拟主机名，一般为 __defaultVhost__
     * @param app    应用名
     * @param stream 流名
     * @param option ProtocolOption 相关配置
     * @return 代理播放器实例
     * @throws IllegalStateException 如果创建失败
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create2(String vhost, String app, String stream, MK_INI option) {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_proxy_player_create2.invoke(
                    allocateString(Arena.ofAuto(), vhost),
                    allocateString(Arena.ofAuto(), app),
                    allocateString(Arena.ofAuto(), stream),
                    option.getPointer()
            );
            return new MK_PROXY_PLAYER(ptr, arena);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player with option", e);
        }
    }

    /**
     * 创建一个代理播放器（带重试次数）
     *
     * @param vhost       虚拟主机名，一般为 __defaultVhost__
     * @param app         应用名
     * @param stream      流名
     * @param hls_enabled 是否生成 HLS
     * @param mp4_enabled 是否生成 MP4
     * @param retry_count 重试次数，当小于 0 时无限重试
     * @return 代理播放器实例
     * @throws IllegalStateException 如果创建失败
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create3(String vhost, String app, String stream,
                                                          int hls_enabled, int mp4_enabled, int retry_count) {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_proxy_player_create3.invoke(
                    allocateString(Arena.ofAuto(), vhost),
                    allocateString(Arena.ofAuto(), app),
                    allocateString(Arena.ofAuto(), stream),
                    hls_enabled,
                    mp4_enabled,
                    retry_count
            );
            return new MK_PROXY_PLAYER(ptr, arena);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player with retry count", e);
        }
    }

    /**
     * 创建一个代理播放器（带配置选项和重试次数）
     *
     * @param vhost       虚拟主机名，一般为 __defaultVhost__
     * @param app         应用名
     * @param stream      流名
     * @param option      ProtocolOption 相关配置
     * @param retry_count 重试次数，当小于 0 时无限重试
     * @return 代理播放器实例
     * @throws IllegalStateException 如果创建失败
     */
    public static MK_PROXY_PLAYER mk_proxy_player_create4(String vhost, String app, String stream,
                                                          MK_INI option, int retry_count) {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_proxy_player_create4.invoke(
                    allocateString(Arena.ofAuto(), vhost),
                    allocateString(Arena.ofAuto(), app),
                    allocateString(Arena.ofAuto(), stream),
                    option.getPointer(),
                    retry_count
            );
            return new MK_PROXY_PLAYER(ptr, arena);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player with option and retry count", e);
        }
    }




    /**
     * 设置代理播放器配置选项
     * <p>
     * 支持的配置项：
     * <ul>
     *     <li>net_adapter - 网络适配器</li>
     *     <li>rtp_type - RTP 传输类型 (0: TCP, 1: UDP, 2: 组播)</li>
     *     <li>rtsp_user - RTSP 用户名</li>
     *     <li>rtsp_pwd - RTSP 密码</li>
     *     <li>protocol_timeout_ms - 协议超时时间（毫秒）</li>
     *     <li>media_timeout_ms - 媒体超时时间（毫秒）</li>
     *     <li>beat_interval_ms - 心跳间隔（毫秒）</li>
     *     <li>rtsp_speed - RTSP 播放速度</li>
     * </ul>
     * </p>
     *
     * @param key 配置项键
     * @param val 配置项值
     * @throws IllegalStateException 如果播放器已关闭或操作失败
     */
    public void mk_proxy_player_set_option(String key, String val) {
        checkNotClosed();
        try (Arena tempArena = Arena.ofConfined()) {
            mk_proxy_player_set_option.invoke(ptr,
                    allocateString(tempArena, key),
                    allocateString(tempArena, val));
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to set proxy player option: " + key, e);
        }
    }

    /**
     * 开始播放
     *
     * @param url 播放 URL，支持 RTSP/RTMP
     * @throws IllegalStateException 如果播放器已关闭或播放失败
     */
    public void mk_proxy_player_play(String url) {
        checkNotClosed();
        Objects.requireNonNull(url, "URL cannot be null");
        try (Arena tempArena = Arena.ofConfined()) {
            mk_proxy_player_play.invoke(ptr, allocateString(tempArena, url));
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to start proxy play: " + url, e);
        }
    }

    /**
     * 监听 MediaSource.close() 事件
     * <p>
     * 在选择关闭一个关联的 MediaSource 时，将会最终触发到该回调。
     * 你应该通过该事件调用 mk_proxy_player_release 函数并且释放其他资源。
     * 如果不调用 mk_proxy_player_release 函数，那么 MediaSource.close() 操作将无效。
     * </p>
     *
     * @param cb        回调指针
     * @param user_data 用户数据指针
     * @throws IllegalStateException 如果播放器已关闭
     */
    public void mk_proxy_player_set_on_close(IMKProxyPlayerCallBack  cb, Object user_data) {
        checkNotClosed();
        try (Arena tempArena = Arena.ofConfined()) {
            mk_proxy_player_set_on_close.invoke(ptr, cb.toUpcall(tempArena), user_data);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to set on close callback", e);
        }
    }

    /**
     * 监听 MediaSource.close() 事件（带用户数据释放回调）
     *
     * @param cb              回调指针
     * @param user_data       用户数据指针
     * @param user_data_free  用户数据释放回调
     * @throws IllegalStateException 如果播放器已关闭
     */
    public void mk_proxy_player_set_on_close2(IMKProxyPlayerCallBack cb, Object user_data, IMKFreeUserDataCallBack user_data_free) {
        checkNotClosed();
        try (Arena tempArena = Arena.ofConfined()) {
            mk_proxy_player_set_on_close2.invoke(ptr, cb.toUpcall(tempArena), user_data, user_data_free.toUpcall(tempArena));
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to set on close2 callback", e);
        }
    }





    /**
     * 设置代理第一次播放结果回调
     * <p>
     * 如果第一次播放失败，可以认作是启动失败
     * </p>
     *
     * @param cb              回调指针
     * @param user_data       用户数据指针
     * @param user_data_free  用户数据释放回调
     * @throws IllegalStateException 如果播放器已关闭
     */
    public void mk_proxy_player_set_on_play_result(IMKProxyPlayerCallBack cb, Object user_data, IMKFreeUserDataCallBack user_data_free) {
        checkNotClosed();
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment segment = user_data_free == null ? MemorySegment.NULL : user_data_free.toUpcall(tempArena);
            mk_proxy_player_set_on_play_result.invoke(ptr, cb.toUpcall(tempArena), user_data,segment );
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to set on play result callback", e);
        }
    }



    public void mk_proxy_player_set_on_close(IMKProxyPlayerCallBack proxy_callback,MemorySegment user_data,IMKFreeUserDataCallBack user_data_free_callback) {
        checkNotClosed();
        Objects.requireNonNull(proxy_callback, "Callback cannot be null");
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment proxy_callback_ptr =proxy_callback.toUpcall(sharedArena);
            if (user_data_free_callback != null) {
                MemorySegment user_data_free_ptr =user_data_free_callback.toUpcall(tempArena);
                //MemorySegment user_data_free_ptr =createFreeCallback(sharedArena, user_data_free_callback);
                mk_proxy_player_set_on_close2.invoke(ptr, proxy_callback_ptr, user_data, user_data_free_ptr);
            }else{
                mk_proxy_player_set_on_close.invoke(ptr, proxy_callback_ptr, user_data);
            }
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to set close callback", e);
        }
    }
    /**
     * 获取总的观看人数
     *
     * @return 观看人数
     */
    public int mk_proxy_player_total_reader_count() {
        if (closed.get()) return 0;
        try {
            return (int) mk_proxy_player_total_reader_count.invoke(ptr);
        } catch (Throwable e) {
            return 0;
        }
    }

    @Override
    public void close() {
        if (!closed.compareAndSet(false, true)) {
            return;
        }
        try {
            mk_proxy_player_release.invoke(ptr);
        } catch (Throwable e) {
            System.err.println("Error releasing proxy player: " + e.getMessage());
        } finally {
            // 回调指针会随 sharedArena 一起释放，不需要单独处理
            sharedArena.close();
        }
    }

    // ==================== 私有辅助方法 ====================

    private void checkNotClosed() {
        if (closed.get()) {
            throw new IllegalStateException("Proxy player has already been closed");
        }
    }

    private static MemorySegment getOptionSegment(Arena arena, MK_INI option) {
        if (option != null && option.getPointer() != null && option.getPointer().address() != 0) {
            return option.getPointer();
        }
        MK_INI defaultIni = MK_INI.mk_ini_create();
        return defaultIni.getPointer();
    }

}