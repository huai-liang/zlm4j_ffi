package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKProxyPlayerCallBack;
import java.lang.foreign.*;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;


public final class MK_PROXY_PLAYER  extends  Struct<MK_PROXY_PLAYER>{

    private volatile boolean closed = false;

    private MK_PROXY_PLAYER(long ptr) {
        super(ptr);
    }

    public static MK_PROXY_PLAYER of(MemorySegment ptr) {
        return of(ptr, MK_PROXY_PLAYER::new);
    }

    public static MK_PROXY_PLAYER of(long ptr) {
        return of(ptr, MK_PROXY_PLAYER::new);
    }

    public boolean isAlive() {
        return !closed && ptr != 0;
    }

    public boolean isClosed() {
        return closed;
    }

    // 创建方法优化 - 使用临时 Arena 避免内存泄漏
    public static MK_PROXY_PLAYER mk_proxy_player_create(String vhost, String app, String stream,
                                                         int hls_enabled, int mp4_enabled) {
        // 使用 try-with-resources 自动释放临时内存
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment result = (MemorySegment) mk_proxy_player_create.invokeExact(
                    writeCString(tempArena, vhost),
                    writeCString(tempArena, app),
                    writeCString(tempArena, stream),
                    hls_enabled,
                    mp4_enabled
            );
            return new MK_PROXY_PLAYER(result.address());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player", e);
        }
    }

    public static MK_PROXY_PLAYER mk_proxy_player_create2(String vhost, String app, String stream, MK_INI option) {
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment result = (MemorySegment) mk_proxy_player_create2.invokeExact(
                    writeCString(tempArena, vhost),
                    writeCString(tempArena, app),
                    writeCString(tempArena, stream),
                    option.getPointer()
            );
            return new MK_PROXY_PLAYER(result.address());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player with option", e);
        }
    }

    public static MK_PROXY_PLAYER mk_proxy_player_create3(String vhost, String app, String stream,
                                                          int hls_enabled, int mp4_enabled, int retry_count) {
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment result = (MemorySegment) mk_proxy_player_create3.invokeExact(
                    writeCString(tempArena, vhost),
                    writeCString(tempArena, app),
                    writeCString(tempArena, stream),
                    hls_enabled,
                    mp4_enabled,
                    retry_count
            );
            return new MK_PROXY_PLAYER(result.address());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player with retry count", e);
        }
    }

    public static MK_PROXY_PLAYER mk_proxy_player_create4(String vhost, String app, String stream,
                                                          MK_INI option, int retry_count) {
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment result = (MemorySegment) mk_proxy_player_create4.invokeExact(
                    writeCString(tempArena, vhost),
                    writeCString(tempArena, app),
                    writeCString(tempArena, stream),
                    option.getPointer(),
                    retry_count
            );
            return new MK_PROXY_PLAYER(result.address());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create proxy player with option and retry count", e);
        }
    }

    // 字符串参数方法 - 每次调用创建临时字符串
    public void mk_proxy_player_set_option(String key, String val)  {
        if (closed) return;

            try {
                mk_proxy_player_set_option.invokeExact(
                        MemorySegment.ofAddress(ptr),
                        writeCString(SHARED_ARENA, key),
                        writeCString( SHARED_ARENA, val)
                );
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }

    }

    public void mk_proxy_player_play(String url)  {
        if (closed) return;
            try {
                mk_proxy_player_play.invokeExact(MemorySegment.ofAddress(ptr), writeCString(SHARED_ARENA, url));
            } catch (Throwable e) {
                throw new RuntimeException(e);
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
    public void mk_proxy_player_set_on_play_result(IMKProxyPlayerCallBack cb, MemorySegment user_data, IMKFreeUserDataCallBack user_data_free)  {
        MemorySegment segment = user_data_free == null ? MemorySegment.NULL : user_data_free.toUpcall(SHARED_ARENA);
        MemorySegment userData = user_data == null ? MemorySegment.NULL : user_data;
        try {
            mk_proxy_player_set_on_play_result.invokeExact(MemorySegment.ofAddress(ptr), cb.toUpcall(SHARED_ARENA), userData,segment );
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }


    /**
     * 监听MediaSource.close()事件
     * 在选择关闭一个关联的MediaSource时，将会最终触发到该回调
     * 你应该通过该事件调用mk_proxy_player_release函数并且释放其他资源
     *
     * @param cb        回调指针
     * @param user_data 用户数据指针
     */
    public void mk_proxy_player_set_on_close(IMKProxyPlayerCallBack cb,MemorySegment user_data)  {
        MemorySegment proxy_callback_ptr =cb.toUpcall(SHARED_ARENA);
        MemorySegment userData = user_data == null ? MemorySegment.NULL : user_data;
        try {
            mk_proxy_player_set_on_close.invokeExact(MemorySegment.ofAddress(ptr), proxy_callback_ptr, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
    public void mk_proxy_player_set_on_close2(IMKProxyPlayerCallBack cb,MemorySegment user_data,IMKFreeUserDataCallBack user_data_free_callback) {
        MemorySegment proxy_callback_ptr =cb.toUpcall(SHARED_ARENA);
        MemorySegment userData = user_data == null ? MemorySegment.NULL : user_data;
        MemorySegment user_data_free_ptr =user_data_free_callback.toUpcall(SHARED_ARENA);
        try {
            mk_proxy_player_set_on_close2.invokeExact(MemorySegment.ofAddress(ptr), proxy_callback_ptr, userData, user_data_free_ptr);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
    public int mk_proxy_player_total_reader_count() {
        if (closed) return 0;
        try {
            return (int) mk_proxy_player_total_reader_count.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            return 0;
        }
    }

    public void mk_proxy_player_release() {
        if (closed) return;

        synchronized (this) {
            if (closed) return;
            closed = true;
        }

        try {
            mk_proxy_player_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            System.err.println("Error releasing proxy player: " + e.getMessage());
        }
        // 注意：不关闭 SHARED_ARENA，因为它是所有实例共享的
    }


}