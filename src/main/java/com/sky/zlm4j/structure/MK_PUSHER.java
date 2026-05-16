package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKPublishCallBack;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 推流器
 * 用于将本地媒体流推送到 RTMP/RTSP 服务器
 */
public class MK_PUSHER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_PUSHER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_PUSHER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_PUSHER(ptr.address());
    }

    public static MK_PUSHER of(long ptr) {
        return ptr == 0 ? null : new MK_PUSHER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建推流器 ====================

    /**
     * 创建推流器（绑定到已存在的 MediaSource）
     * @param schema 绑定的 MediaSource 对象所属协议，支持 rtsp/rtmp
     * @param vhost 虚拟主机名，一般为 __defaultVhost__
     * @param app 应用名，一般为 live
     * @param stream 流ID
     * @return 推流器对象
     */
    public static MK_PUSHER create(String schema, String vhost, String app, String stream) throws Throwable {
        MemorySegment schemaSegment = schema != null ? SHARED_ARENA.allocateFrom(schema) : MemorySegment.NULL;
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;

        MemorySegment result = (MemorySegment) mk_pusher_create.invokeExact(schemaSegment, vhostSegment, appSegment, streamSegment);
        return of(result);
    }

    /**
     * 创建推流器（使用默认虚拟主机）
     * @param schema 协议（rtsp/rtmp）
     * @param app 应用名
     * @param stream 流ID
     * @return 推流器对象
     */
    public static MK_PUSHER create(String schema, String app, String stream) throws Throwable {
        return create(schema, "__defaultVhost__", app, stream);
    }

    /**
     * 创建推流器（从 MediaSource 对象）
     * @param mediaSource MediaSource 对象
     * @return 推流器对象
     */
    public static MK_PUSHER createFromSource(MK_MEDIA_SOURCE mediaSource) throws Throwable {
        MemorySegment result = (MemorySegment) mk_pusher_create_src.invokeExact(mediaSource.getPointer());
        return of(result);
    }

    // ==================== 推流器配置 ====================

    /**
     * 设置推流器配置选项
     * @param key 配置项键，支持:
     *           - net_adapter: 网卡适配器
     *           - rtp_type: RTP类型
     *           - rtsp_user: RTSP用户名
     *           - rtsp_pwd: RTSP密码
     *           - protocol_timeout_ms: 协议超时毫秒数
     *           - media_timeout_ms: 媒体超时毫秒数
     *           - beat_interval_ms: 心跳间隔毫秒数
     * @param val 配置项值
     */
    public void setOption(String key, String val) throws Throwable {
        MemorySegment keySegment = key != null ? SHARED_ARENA.allocateFrom(key) : MemorySegment.NULL;
        MemorySegment valSegment = val != null ? SHARED_ARENA.allocateFrom(val) : MemorySegment.NULL;
        mk_pusher_set_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment, valSegment);
    }

    /**
     * 设置整型配置选项
     * @param key 配置项键
     * @param val 整型值
     */
    public void setOptionInt(String key, int val) throws Throwable {
        setOption(key, String.valueOf(val));
    }

    /**
     * 设置 RTSP 认证信息
     * @param username RTSP 用户名
     * @param password RTSP 密码
     */
    public void setRtspAuth(String username, String password) throws Throwable {
        setOption("rtsp_user", username);
        setOption("rtsp_pwd", password);
    }

    /**
     * 设置 RTP 类型
     * @param rtpType 0: TCP, 1: UDP, 2: 组播
     */
    public void setRtpType(int rtpType) throws Throwable {
        setOptionInt("rtp_type", rtpType);
    }

    /**
     * 设置网络适配器
     * @param adapter 网卡名称
     */
    public void setNetAdapter(String adapter) throws Throwable {
        setOption("net_adapter", adapter);
    }

    /**
     * 设置超时时间
     * @param protocolTimeoutMs 协议超时毫秒数
     * @param mediaTimeoutMs 媒体超时毫秒数
     */
    public void setTimeouts(int protocolTimeoutMs, int mediaTimeoutMs) throws Throwable {
        setOptionInt("protocol_timeout_ms", protocolTimeoutMs);
        setOptionInt("media_timeout_ms", mediaTimeoutMs);
    }

    // ==================== 推流控制 ====================

    /**
     * 开始推流
     * @param url 推流地址，支持 rtsp:// 或 rtmp://
     */
    public void publish(String url) throws Throwable {
        MemorySegment urlSegment = url != null ? SHARED_ARENA.allocateFrom(url) : MemorySegment.NULL;
        mk_pusher_publish.invokeExact(MemorySegment.ofAddress(ptr), urlSegment);
    }

    /**
     * 释放推流器
     */
    public void release() throws Throwable {
        mk_pusher_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 回调设置 ====================

    /**
     * 设置推流结果回调
     * @param cb 回调函数（推流成功或失败时调用）
     * @param userData 用户数据指针
     */
    public void setOnResult(IMKPublishCallBack cb, MemorySegment userData) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_pusher_set_on_result.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
    }

    /**
     * 设置推流结果回调（带用户数据释放回调）
     * @param cb 回调函数
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void setOnResult(IMKPublishCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_pusher_set_on_result2.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData, freeSegment);
    }

    /**
     * 设置推流被异常中断的回调
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void setOnShutdown(IMKPublishCallBack cb, MemorySegment userData) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_pusher_set_on_shutdown.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
    }

    /**
     * 设置推流被异常中断的回调（带用户数据释放回调）
     * @param cb 回调函数
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void setOnShutdown(IMKPublishCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack  userDataFree) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_pusher_set_on_shutdown2.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData, freeSegment);
    }

    // ==================== 便捷方法 ====================

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}