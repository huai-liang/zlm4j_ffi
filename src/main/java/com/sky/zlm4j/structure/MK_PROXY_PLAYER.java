package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKProxyPlayerCallBack;

import java.lang.foreign.*;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public record MK_PROXY_PLAYER(MemorySegment segment) implements SegmentHolder {
    private static final Arena CALLBACK_ARENA = Arena.ofShared();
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
                                                   int hls_enabled, int mp4_enabled,Arena arena) {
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

     static  MK_PROXY_PLAYER mk_proxy_player_create2(String vhost, String app, String stream, MK_INI option,Arena arena) {
        MemorySegment result;
        try {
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
                                                    int hls_enabled, int mp4_enabled, int retry_count,Arena arena) {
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
                                                    MK_INI option, int retry_count,Arena arena) {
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
    public void mk_proxy_player_set_option( String key, String val) {
        try (Arena arena = Arena.ofConfined()) {
            this.mk_proxy_player_set_option(key, val, arena);
        }
    }

      void mk_proxy_player_set_option( String key, String val,Arena arena) {
        try {
            mk_proxy_player_set_option.invokeExact(
                    segment,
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
    public void mk_proxy_player_play( String url) {
        try (Arena arena = Arena.ofConfined()) {
            this.mk_proxy_player_play(url, arena);
        }
    }

      void mk_proxy_player_play( String url,Arena arena) {
        try {
            mk_proxy_player_play.invokeExact(segment, writeCString(arena, url));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_play]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放结果回调
     */
    public void mk_proxy_player_set_on_play_result( IMKProxyPlayerCallBack cb,
                                                     MemorySegment userData, IMKFreeUserDataCallBack userDataFree) {
        this.mk_proxy_player_set_on_play_result(cb, userData, userDataFree, CALLBACK_ARENA);
    }

    void mk_proxy_player_set_on_play_result( IMKProxyPlayerCallBack cb,
                                                     MemorySegment userData, IMKFreeUserDataCallBack userDataFree,Arena arena) {
        MemorySegment cbStub = (cb == null) ? MemorySegment.NULL : cb.toUpcall(arena);
        MemorySegment segmentSeg = userDataFree == null ? MemorySegment.NULL : userDataFree.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        try {
            mk_proxy_player_set_on_play_result.invokeExact(segment, cbStub, userDataSeg, segmentSeg);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_play_result]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放器关闭回调
     */
    public void mk_proxy_player_set_on_close( IMKProxyPlayerCallBack cb, MemorySegment userData) {
        this.mk_proxy_player_set_on_close(cb, userData, CALLBACK_ARENA);
    }

      void mk_proxy_player_set_on_close( IMKProxyPlayerCallBack cb, MemorySegment userData,Arena arena) {
        MemorySegment proxyCallbackPtr = cb.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        try {
            mk_proxy_player_set_on_close.invokeExact(segment, proxyCallbackPtr, userDataSeg);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_close]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放器关闭回调（带释放回调）
     */
    public void mk_proxy_player_set_on_close2( IMKProxyPlayerCallBack cb,
                                                MemorySegment userData, IMKFreeUserDataCallBack userDataFreeCb) {
        this.mk_proxy_player_set_on_close2(cb, userData, userDataFreeCb, CALLBACK_ARENA);
    }

    void mk_proxy_player_set_on_close2( IMKProxyPlayerCallBack cb,
                                                MemorySegment userData, IMKFreeUserDataCallBack userDataFreeCb,Arena arena) {
        MemorySegment proxyCallbackPtr = cb.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        MemorySegment userDataFreePtr = userDataFreeCb.toUpcall(arena);
        try {
            mk_proxy_player_set_on_close2.invokeExact(segment, proxyCallbackPtr, userDataSeg, userDataFreePtr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_close2]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取代理播放器总读者数
     */
    public  int mk_proxy_player_total_reader_count() {
        try {
            return (int) mk_proxy_player_total_reader_count.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_total_reader_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 释放代理播放器
     */
    public  void mk_proxy_player_release() {
        try {
            mk_proxy_player_release.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_release]: " + e.getMessage(), e);
        }
    }
}

