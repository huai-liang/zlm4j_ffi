package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKProxyPlayerCallBack;

import java.lang.foreign.*;

import  com.sky.zlm4j.core.ZLMediaKit.*;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_proxy_player_release;


public final class MK_PROXY_PLAYER  extends  Struct<MK_PROXY_PLAYER>{

    private volatile boolean closed = false;

    private MK_PROXY_PLAYER(MemorySegment ptr) {
        super(ptr);
    }

    public static MK_PROXY_PLAYER of(MemorySegment ptr) {
        return of(ptr, MK_PROXY_PLAYER::new);
    }

    /**
     * 创建代理播放器
     */
    public  MK_PROXY_PLAYER mk_proxy_player_create(String vhost, String app, String stream,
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
        return MK_PROXY_PLAYER.of(result);
    }

    /**
     * 创建代理播放器（带配置）
     */
    public  MK_PROXY_PLAYER mk_proxy_player_create2(String vhost, String app, String stream, MK_INI option, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_proxy_player_create2.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    option.getPointer()
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_create2]: " + e.getMessage(), e);
        }
        return MK_PROXY_PLAYER.of(result);
    }

    /**
     * 创建代理播放器（带重试次数）
     */
    public  MK_PROXY_PLAYER mk_proxy_player_create3(String vhost, String app, String stream,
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
        return MK_PROXY_PLAYER.of(result);
    }

    /**
     * 创建代理播放器（带配置和重试次数）
     */
    public  MK_PROXY_PLAYER mk_proxy_player_create4(String vhost, String app, String stream,
                                                          MK_INI option, int retry_count, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_proxy_player_create4.invokeExact(
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    option.getPointer(),
                    retry_count
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_create4]: " + e.getMessage(), e);
        }
        return MK_PROXY_PLAYER.of(result);
    }

    /**
     * 设置代理播放器选项
     */
    public  void mk_proxy_player_set_option( String key, String val, Arena arena) {
        try {
            mk_proxy_player_set_option.invokeExact(
                    ptr,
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
    public  void mk_proxy_player_play( String url, Arena arena) {
        try {
            mk_proxy_player_play.invokeExact(ptr, writeCString(arena, url));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_play]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放结果回调
     */
    public  void mk_proxy_player_set_on_play_result( IMKProxyPlayerCallBack cb,
                                                          MemorySegment userData, IMKFreeUserDataCallBack userDataFree, Arena arena) {
        MemorySegment segment = userDataFree == null ? MemorySegment.NULL : userDataFree.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        try {
            mk_proxy_player_set_on_play_result.invokeExact(ptr, cb.toUpcall(arena), userDataSeg, segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_play_result]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放器关闭回调
     */
    public  void mk_proxy_player_set_on_close( IMKProxyPlayerCallBack cb, MemorySegment userData, Arena arena) {
        MemorySegment proxyCallbackPtr = cb.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        try {
            mk_proxy_player_set_on_close.invokeExact(ptr, proxyCallbackPtr, userDataSeg);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_close]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置代理播放器关闭回调（带释放回调）
     */
    public  void mk_proxy_player_set_on_close2( IMKProxyPlayerCallBack cb,
                                                     MemorySegment userData, IMKFreeUserDataCallBack userDataFreeCb, Arena arena) {
        MemorySegment proxyCallbackPtr = cb.toUpcall(arena);
        MemorySegment userDataSeg = userData == null ? MemorySegment.NULL : userData;
        MemorySegment userDataFreePtr = userDataFreeCb.toUpcall(arena);
        try {
            mk_proxy_player_set_on_close2.invokeExact(ptr, proxyCallbackPtr, userDataSeg, userDataFreePtr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_set_on_close2]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取代理播放器总读者数
     */
    public  int mk_proxy_player_total_reader_count() {
        try {
            return (int) mk_proxy_player_total_reader_count.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_total_reader_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 释放代理播放器
     */
    public  void mk_proxy_player_release() {
        try {
            mk_proxy_player_release.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_proxy_player_release]: " + e.getMessage(), e);
        }
    }

}