package com.sky.zlm4j.structure;


import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKTcpClientCallbacks;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_TCP_CLIENT {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_TCP_CLIENT(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_TCP_CLIENT of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_TCP_CLIENT(ptr.address());
    }

    public static MK_TCP_CLIENT of(long ptr) {
        return ptr == 0 ? null : new MK_TCP_CLIENT(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建客户端 ====================

    /**
     * 创建TCP客户端
     * @param events 回调函数结构体
     * @param type 客户端类型: 0=TCP, 1=SSL, 2=WS, 3=WSS
     * @return 客户端对象
     */
    public static MK_TCP_CLIENT create(IMKTcpClientCallbacks events, int type) throws Throwable {
        MemorySegment eventsSegment = events != null ? events.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_tcp_client_create.invokeExact(eventsSegment, type);
        return of(result);
    }

    // ==================== 网络信息获取 ====================

    /**
     * 获取对端IP地址
     * @param buf 缓冲区
     * @return IP地址字符串
     */
    public String peerIp(char[] buf) throws Throwable {
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(getSockInfo(), bufSegment);
        return result != null ? result.getString(0) : null;
    }

    /**
     * 获取本地IP地址
     * @param buf 缓冲区
     * @return IP地址字符串
     */
    public String localIp(char[] buf) throws Throwable {
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = (MemorySegment) mk_sock_info_local_ip.invokeExact(getSockInfo(), bufSegment);
        return result != null ? result.getString(0) : null;
    }

    /**
     * 获取对端端口号
     */
    public short peerPort() throws Throwable {
        return (short) mk_sock_info_peer_port.invokeExact(getSockInfo());
    }

    /**
     * 获取本地端口号
     */
    public short localPort() throws Throwable {
        return (short) mk_sock_info_local_port.invokeExact(getSockInfo());
    }

    private MemorySegment getSockInfo() throws Throwable {
        return (MemorySegment) mk_tcp_client_get_sock_info.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 客户端操作 ====================

    /**
     * 释放TCP客户端
     */
    public void release() throws Throwable {
        mk_tcp_client_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 发起连接
     * @param host 服务器ip或域名
     * @param port 服务器端口号
     * @param timeOutSec 超时时间（秒）
     */
    public void connect(String host, short port, float timeOutSec) throws Throwable {
        MemorySegment hostSegment = SHARED_ARENA.allocateFrom(host);
        mk_tcp_client_connect.invokeExact(MemorySegment.ofAddress(ptr), hostSegment, port, timeOutSec);
    }

    /**
     * 发送数据（需确保在网络线程内调用）
     * @param data 数据
     * @param len 数据长度，为0时内部通过strlen获取
     */
    public void send(String data, int len) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        mk_tcp_client_send.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
    }

    /**
     * 发送buffer数据
     * @param buffer buffer对象
     */
    public void sendBuffer(MK_BUFFER buffer) throws Throwable {
        mk_tcp_client_send_buffer.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
    }

    /**
     * 安全发送数据（自动切换到网络线程）
     * @param data 数据
     * @param len 数据长度
     */
    public void sendSafe(String data, int len) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        mk_tcp_client_send_safe.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
    }

    /**
     * 安全发送buffer数据（自动切换到网络线程）
     * @param buffer buffer对象
     */
    public void sendBufferSafe(MK_BUFFER buffer) throws Throwable {
        mk_tcp_client_send_buffer_safe.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
    }

    // ==================== 用户数据管理 ====================

    /**
     * 附着用户数据
     * @param userData 用户数据指针
     */
    public void setUserData(MemorySegment userData) throws Throwable {
        mk_tcp_client_set_user_data.invokeExact(MemorySegment.ofAddress(ptr), userData);
    }

    /**
     * 附着用户数据（带释放回调）
     * @param userData 用户数据指针
     * @param freeCb 释放回调
     */
    public void setUserData(MemorySegment userData, IMKFreeUserDataCallBack freeCb) throws Throwable {
        mk_tcp_client_set_user_data2.invokeExact(MemorySegment.ofAddress(ptr), userData, freeCb.toUpcall(SHARED_ARENA));
    }

    /**
     * 获取用户数据
     */
    public MemorySegment getUserData() throws Throwable {
        return (MemorySegment) mk_tcp_client_get_user_data.invokeExact(MemorySegment.ofAddress(ptr));
    }
}
