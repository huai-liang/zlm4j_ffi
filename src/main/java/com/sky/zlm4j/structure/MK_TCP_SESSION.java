package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_TCP_SESSION {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_TCP_SESSION(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_TCP_SESSION of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_TCP_SESSION(ptr.address());
    }

    public static MK_TCP_SESSION of(long ptr) {
        return ptr == 0 ? null : new MK_TCP_SESSION(ptr);
    }

    public long getAddress() {
        return ptr;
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

    /**
     * 获取SockInfo对象指针
     */
    private MemorySegment getSockInfo() throws Throwable {
        return (MemorySegment) mk_tcp_session_get_sock_info.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 会话操作 ====================

    /**
     * 安全关闭会话
     * @param err 错误代码
     * @param errMsg 错误提示
     */
    public void shutdown(int err, String errMsg) throws Throwable {
        MemorySegment errMsgSegment = errMsg != null ? SHARED_ARENA.allocateFrom(errMsg) : MemorySegment.NULL;
        mk_tcp_session_shutdown.invokeExact(MemorySegment.ofAddress(ptr), err, errMsgSegment);
    }

    /**
     * 发送数据（当前线程需为网络线程，否则不保证线程安全）
     * @param data 数据
     * @param len 数据长度
     */
    public void send(String data, int len) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        mk_tcp_session_send.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
    }

    /**
     * 发送buffer数据
     * @param buffer buffer对象
     */
    public void sendBuffer(MK_BUFFER buffer) throws Throwable {
        mk_tcp_session_send_buffer.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
    }

    /**
     * 安全发送数据（自动切换到网络线程）
     * @param data 数据
     * @param len 数据长度
     */
    public void sendSafe(String data, int len) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        mk_tcp_session_send_safe.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
    }

    /**
     * 安全发送buffer数据（自动切换到网络线程）
     * @param buffer buffer对象
     */
    public void sendBufferSafe(MK_BUFFER buffer) throws Throwable {
        mk_tcp_session_send_buffer_safe.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
    }

    // ==================== 用户数据管理 ====================

    /**
     * 附着用户数据
     * @param userData 用户数据指针
     */
    public void setUserData(MemorySegment userData) throws Throwable {
        mk_tcp_session_set_user_data.invokeExact(MemorySegment.ofAddress(ptr), userData);
    }

    /**
     * 附着用户数据（带释放回调）
     * @param userData 用户数据指针
     * @param freeCb 释放回调
     */
    public void setUserData(MemorySegment userData, IMKFreeUserDataCallBack freeCb) throws Throwable {
        mk_tcp_session_set_user_data2.invokeExact(MemorySegment.ofAddress(ptr), userData, freeCb.toUpcall(SHARED_ARENA));
    }

    /**
     * 获取用户数据
     */
    public MemorySegment getUserData() throws Throwable {
        return (MemorySegment) mk_tcp_session_get_user_data.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 强引用管理 ====================

    /**
     * 创建强引用
     * @return 强引用对象
     */
    public MK_TCP_SESSION_REF createRef() throws Throwable {
        MemorySegment result = (MemorySegment) mk_tcp_session_ref_from.invokeExact(MemorySegment.ofAddress(ptr));
        return MK_TCP_SESSION_REF.of(result);
    }
}