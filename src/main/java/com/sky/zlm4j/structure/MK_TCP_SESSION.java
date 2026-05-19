package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_tcp_session_get_sock_info;

public class MK_TCP_SESSION extends  Struct<MK_TCP_SESSION> {
    private MK_TCP_SESSION(long ptr) {
        super(ptr);
    }

    public static MK_TCP_SESSION of(MemorySegment ptr) {
        return of(ptr, MK_TCP_SESSION::new);
    }

    public static MK_TCP_SESSION of(long ptr) {
        return of(ptr, MK_TCP_SESSION::new);
    }
    // ==================== 网络信息获取 ====================

    /**
     * 获取对端IP地址
     * @param buf 缓冲区
     * @return IP地址字符串
     */
    public String mk_sock_info_peer_ip(char[] buf)  {
        if (buf == null) {
            return null;
        }
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result ;
        try {
            result = (MemorySegment) ZLMediaKit.mk_sock_info_peer_ip.invokeExact(mk_tcp_session_get_sock_info(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return readCString(result);
    }

    /**
     * 获取本地IP地址
     * @param buf 缓冲区
     * @return IP地址字符串
     */
    public String mk_sock_info_local_ip(char[] buf)  {
        if (buf == null) {
            return null;
        }
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_sock_info_local_ip.invokeExact(mk_tcp_session_get_sock_info(), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return readCString(result);
    }

    /**
     * 获取对端端口号
     */
    public short mk_sock_info_peer_port()  {
        try {
            return (short) mk_sock_info_peer_port.invokeExact(mk_tcp_session_get_sock_info());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取本地端口号
     */
    public short mk_sock_info_local_port()  {
        try {
            return (short) mk_sock_info_local_port.invokeExact(mk_tcp_session_get_sock_info());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取SockInfo对象指针
     */
    private MemorySegment mk_tcp_session_get_sock_info()  {
        try {
            return (MemorySegment) mk_tcp_session_get_sock_info.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 会话操作 ====================

    /**
     * 安全关闭会话
     * @param err 错误代码
     * @param errMsg 错误提示
     */
    public void mk_tcp_session_shutdown(int err, String errMsg)  {
        MemorySegment errMsgSegment = writeCString(SHARED_ARENA,errMsg);
        try {
            mk_tcp_session_shutdown.invokeExact(MemorySegment.ofAddress(ptr), err, errMsgSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送数据（当前线程需为网络线程，否则不保证线程安全）
     * @param data 数据
     * @param len 数据长度
     */
    public void mk_tcp_session_send(String data, int len)  {
        MemorySegment dataSegment = writeCString(SHARED_ARENA,data);
        try {
            mk_tcp_session_send.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送buffer数据
     * @param buffer buffer对象
     */
    public void mk_tcp_session_send_buffer(MK_BUFFER buffer)  {
        try {
            mk_tcp_session_send_buffer.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 安全发送数据（自动切换到网络线程）
     * @param data 数据
     * @param len 数据长度
     */
    public void mk_tcp_session_send_safe(String data, int len)  {
        MemorySegment dataSegment = writeCString(SHARED_ARENA,data);
        try {
            mk_tcp_session_send_safe.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 安全发送buffer数据（自动切换到网络线程）
     * @param buffer buffer对象
     */
    public void mk_tcp_session_send_buffer_safe(MK_BUFFER buffer)  {
        try {
            mk_tcp_session_send_buffer_safe.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 用户数据管理 ====================

    /**
     * 附着用户数据
     * @param userData 用户数据指针
     */
    public void mk_tcp_session_set_user_data(MemorySegment userData)  {
        try {
            mk_tcp_session_set_user_data.invokeExact(MemorySegment.ofAddress(ptr), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 附着用户数据（带释放回调）
     * @param userData 用户数据指针
     * @param freeCb 释放回调
     */
    public void mk_tcp_session_set_user_data2(MemorySegment userData, IMKFreeUserDataCallBack freeCb)  {
        try {
            mk_tcp_session_set_user_data2.invokeExact(MemorySegment.ofAddress(ptr), userData, freeCb.toUpcall(SHARED_ARENA));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取用户数据
     */
    public MemorySegment mk_tcp_session_get_user_data()  {
        try {
            return (MemorySegment) mk_tcp_session_get_user_data.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 强引用管理 ====================

    /**
     * 创建强引用
     * @return 强引用对象
     */
    public MK_TCP_SESSION_REF mk_tcp_session_ref_from()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_tcp_session_ref_from.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return MK_TCP_SESSION_REF.of(result);
    }
}