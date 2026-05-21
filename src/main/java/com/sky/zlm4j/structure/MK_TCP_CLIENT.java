package com.sky.zlm4j.structure;


import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKTcpClientCallBack;
import com.sky.zlm4j.core.ZLMediaKit;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_tcp_client_get_sock_info;

public class MK_TCP_CLIENT extends  Struct<MK_TCP_CLIENT> {
    private MK_TCP_CLIENT(long ptr) {
        super(ptr);
    }

    public static MK_TCP_CLIENT of(MemorySegment ptr) {
        return of(ptr, MK_TCP_CLIENT::new);
    }

    public static MK_TCP_CLIENT of(long ptr) {
        return of(ptr, MK_TCP_CLIENT::new);
    }



    // ==================== 创建客户端 ====================

    /**
     * 创建TCP客户端
     * @param events 回调函数结构体
     * @param type 客户端类型: 0=TCP, 1=SSL, 2=WS, 3=WSS
     * @return 客户端对象
     */
//    public static MK_TCP_CLIENT mk_tcp_client_create(IMKTcpClientCallBack events, int type)  {
//        MemorySegment eventsSegment = events != null ? events.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
//        MemorySegment result ;
//        try {
//            result = (MemorySegment) mk_tcp_client_create.invokeExact(eventsSegment, type);
//        } catch (Throwable e) {
//            throw new RuntimeException(e);
//        }
//        return of(result);
//    }

    // ==================== 网络信息获取 ====================

    /**
     * 获取对端IP地址
     * @param buf 缓冲区
     * @return IP地址字符串
     */
    public String mk_sock_info_peer_ip(char[] buf) {
        if (buf == null) {return null;}
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_sock_info_peer_ip.invokeExact(mk_tcp_client_get_sock_info(), bufSegment);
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
        if (buf == null) {return null;}
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_sock_info_local_ip.invokeExact(mk_tcp_client_get_sock_info(), bufSegment);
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
            return (short) mk_sock_info_peer_port.invokeExact(mk_tcp_client_get_sock_info());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取本地端口号
     */
    public short mk_sock_info_local_port()  {
        try {
            return (short) mk_sock_info_local_port.invokeExact(mk_tcp_client_get_sock_info());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    private MemorySegment mk_tcp_client_get_sock_info()  {
        try {
            return (MemorySegment) mk_tcp_client_get_sock_info.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 客户端操作 ====================

    /**
     * 释放TCP客户端
     */
    public void mk_tcp_client_release()  {
        try {
            mk_tcp_client_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 发起连接
     * @param host 服务器ip或域名
     * @param port 服务器端口号
     * @param timeOutSec 超时时间（秒）
     */
    public void mk_tcp_client_connect(String host, short port, float timeOutSec)  {
        MemorySegment hostSegment = writeCString(SHARED_ARENA,host);
        try {
            mk_tcp_client_connect.invokeExact(MemorySegment.ofAddress(ptr), hostSegment, port, timeOutSec);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送数据（需确保在网络线程内调用）
     * @param data 数据
     * @param len 数据长度，为0时内部通过strlen获取
     */
    public void mk_tcp_client_send(String data, int len)  {
        MemorySegment dataSegment = writeCString(SHARED_ARENA,data);
        try {
            mk_tcp_client_send.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送buffer数据
     * @param buffer buffer对象
     */
    public void mk_tcp_client_send_buffer(MK_BUFFER buffer)  {
        try {
            mk_tcp_client_send_buffer.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 安全发送数据（自动切换到网络线程）
     * @param data 数据
     * @param len 数据长度
     */
    public void mk_tcp_client_send_safe(String data, int len)  {
        MemorySegment dataSegment = writeCString(SHARED_ARENA,data);
        try {
            mk_tcp_client_send_safe.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, len);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 安全发送buffer数据（自动切换到网络线程）
     * @param buffer buffer对象
     */
    public void mk_tcp_client_send_buffer_safe(MK_BUFFER buffer)  {
        try {
            mk_tcp_client_send_buffer_safe.invokeExact(MemorySegment.ofAddress(ptr), buffer.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 用户数据管理 ====================

    /**
     * 附着用户数据
     * @param userData 用户数据指针
     */
    public void mk_tcp_client_set_user_data(MemorySegment userData)  {
        try {
            mk_tcp_client_set_user_data.invokeExact(MemorySegment.ofAddress(ptr), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 附着用户数据（带释放回调）
     * @param userData 用户数据指针
     * @param freeCb 释放回调
     */
    public void mk_tcp_client_set_user_data2(MemorySegment userData, IMKFreeUserDataCallBack freeCb)  {
        try {
            mk_tcp_client_set_user_data2.invokeExact(MemorySegment.ofAddress(ptr), userData, freeCb.toUpcall(SHARED_ARENA));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取用户数据
     */
    public MemorySegment mk_tcp_client_get_user_data()  {
        try {
            return (MemorySegment) mk_tcp_client_get_user_data.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
