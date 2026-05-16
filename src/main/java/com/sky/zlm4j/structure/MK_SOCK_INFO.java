package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * Socket 信息对象
 * 对应 SockInfo 对象的 C 映射
 * 用于获取网络连接的相关信息（IP、端口等）
 */
public class MK_SOCK_INFO {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_SOCK_INFO(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_SOCK_INFO of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_SOCK_INFO(ptr.address());
    }

    public static MK_SOCK_INFO of(long ptr) {
        return ptr == 0 ? null : new MK_SOCK_INFO(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== IP 地址获取 ====================

    /**
     * 获取对端 IP 地址
     * @return 对端 IP 地址字符串
     */
    public String getPeerIp() throws Throwable {
        // 分配缓冲区
        MemorySegment bufSegment = SHARED_ARENA.allocate(64);
        MemorySegment result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取对端 IP 地址（使用自定义缓冲区）
     * @param buf 字符数组缓冲区
     * @return 对端 IP 地址字符串
     */
    public String getPeerIp(char[] buf) throws Throwable {
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = (MemorySegment) mk_sock_info_peer_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取本地 IP 地址
     * @return 本地 IP 地址字符串
     */
    public String getLocalIp() throws Throwable {
        MemorySegment bufSegment = SHARED_ARENA.allocate(64);
        MemorySegment result = (MemorySegment) mk_sock_info_local_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取本地 IP 地址（使用自定义缓冲区）
     * @param buf 字符数组缓冲区
     * @return 本地 IP 地址字符串
     */
    public String getLocalIp(char[] buf) throws Throwable {
        MemorySegment bufSegment = SHARED_ARENA.allocateFrom(new String(buf));
        MemorySegment result = (MemorySegment) mk_sock_info_local_ip.invokeExact(MemorySegment.ofAddress(ptr), bufSegment);
        return result != null ? readCString(result) : null;
    }

    // ==================== 端口获取 ====================

    /**
     * 获取对端端口号
     * @return 对端端口号
     */
    public int getPeerPort() throws Throwable {
        return (int) mk_sock_info_peer_port.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取本地端口号
     * @return 本地端口号
     */
    public int getLocalPort() throws Throwable {
        return (int) mk_sock_info_local_port.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 便捷方法 ====================

    /**
     * 获取对端地址（IP:端口）
     * @return 对端地址字符串
     */
    public String getPeerAddress() throws Throwable {
        String ip = getPeerIp();
        int port = getPeerPort();
        return ip + ":" + port;
    }

    /**
     * 获取本地地址（IP:端口）
     * @return 本地地址字符串
     */
    public String getLocalAddress() throws Throwable {
        String ip = getLocalIp();
        int port = getLocalPort();
        return ip + ":" + port;
    }

    /**
     * 判断是否为 IPv4 地址
     * @return true 如果是 IPv4
     */
    public boolean isIpv4() throws Throwable {
        String ip = getPeerIp();
        return ip != null && !ip.contains(":");
    }

    /**
     * 判断是否为 IPv6 地址
     * @return true 如果是 IPv6
     */
    public boolean isIpv6() throws Throwable {
        String ip = getPeerIp();
        return ip != null && ip.contains(":");
    }

    /**
     * 判断是否为本地回环地址
     * @return true 如果是 127.0.0.1 或 ::1
     */
    public boolean isLoopback() throws Throwable {
        String ip = getPeerIp();
        return "127.0.0.1".equals(ip) || "::1".equals(ip);
    }

    /**
     * 判断是否为内网地址
     * @return true 如果是内网地址
     */
    public boolean isPrivateIp() throws Throwable {
        String ip = getPeerIp();
        if (ip == null) return false;

        // IPv4 内网地址判断
        if (ip.startsWith("10.")) return true;
        if (ip.startsWith("172.")) {
            int second = Integer.parseInt(ip.split("\\.")[1]);
            return second >= 16 && second <= 31;
        }
        if (ip.startsWith("192.168.")) return true;

        // IPv6 内网地址判断（简单判断）
        if (ip.startsWith("fc") || ip.startsWith("fd")) return true;

        return false;
    }

    /**
     * 输出 Socket 信息（用于调试）
     */
    public void dumpInfo() throws Throwable {
        System.out.println("=== Socket Info ===");
        System.out.println("Peer: " + getPeerAddress());
        System.out.println("Local: " + getLocalAddress());
        System.out.println("Peer IP: " + getPeerIp());
        System.out.println("Peer Port: " + getPeerPort());
        System.out.println("Local IP: " + getLocalIp());
        System.out.println("Local Port: " + getLocalPort());
        System.out.println("===================");
    }

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}