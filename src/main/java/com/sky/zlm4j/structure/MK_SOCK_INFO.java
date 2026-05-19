package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * Socket 信息对象
 * 对应 SockInfo 对象的 C 映射
 * 用于获取网络连接的相关信息（IP、端口等）
 */
public class MK_SOCK_INFO extends  Struct<MK_SOCK_INFO> {
    private MK_SOCK_INFO(long ptr) {
        super(ptr);
    }

    public static MK_SOCK_INFO of(MemorySegment ptr) {
        return of(ptr, MK_SOCK_INFO::new);
    }

    public static MK_SOCK_INFO of(long ptr) {
        return of(ptr, MK_SOCK_INFO::new);
    }

    // ==================== IP 地址获取 ====================

    /**
     * 获取对端 IP 地址
     * @return 对端 IP 地址字符串
     */
    public String mk_sock_info_peer_ip()  {
        // 分配缓冲区
        MemorySegment bufSegment = SHARED_ARENA.allocate(64);
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return readCString(result) ;
    }

    /**
     * 获取对端 IP 地址（使用自定义缓冲区）
     * @param buf 字符数组缓冲区
     * @return 对端 IP 地址字符串
     */
    public String mk_sock_info_peer_ip(char[] buf)  {
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return  readCString(result);
    }

    /**
     * 获取本地 IP 地址
     * @return 本地 IP 地址字符串
     */
    public String mk_sock_info_local_ip()  {
        MemorySegment bufSegment = SHARED_ARENA.allocate(64);
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_sock_info_local_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return readCString(result) ;
    }

    /**
     * 获取本地 IP 地址（使用自定义缓冲区）
     * @param buf 字符数组缓冲区
     * @return 本地 IP 地址字符串
     */
    public String mk_sock_info_local_ip(char[] buf)  {
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_sock_info_local_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return  readCString(result) ;
    }

    // ==================== 端口获取 ====================

    /**
     * 获取对端端口号
     * @return 对端端口号
     */
    public int mk_sock_info_peer_port()  {
        try {
            return (int) mk_sock_info_peer_port.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取本地端口号
     * @return 本地端口号
     */
    public int mk_sock_info_local_port()  {
        try {
            return (int) mk_sock_info_local_port.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 便捷方法 ====================


    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}