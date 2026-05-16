package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * GB28181 RTP 服务器
 * 用于接收 GB28181 的 RTP 推流
 */
public class MK_RTP_SERVER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    // TCP 模式常量
    public static final int TCP_MODE_NONE = 0;      // 不监听端口
    public static final int TCP_MODE_LISTEN = 1;    // 监听端口（被动模式）
    public static final int TCP_MODE_ACTIVE = 2;    // 主动连接到服务端

    private MK_RTP_SERVER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_RTP_SERVER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_RTP_SERVER(ptr.address());
    }

    public static MK_RTP_SERVER of(long ptr) {
        return ptr == 0 ? null : new MK_RTP_SERVER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建服务器 ====================

    /**
     * 创建 GB28181 RTP 服务器
     * @param port 监听端口，0则为随机
     * @param tcpMode TCP模式: 0=不监听, 1=监听端口, 2=主动连接到服务端
     * @param streamId 该端口绑定的流id
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER create(int port, int tcpMode, String streamId) throws Throwable {
        MemorySegment streamIdSegment = streamId != null ? SHARED_ARENA.allocateFrom(streamId) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_rtp_server_create.invokeExact(port, tcpMode, streamIdSegment);
        return of(result);
    }

    /**
     * 创建 GB28181 RTP 服务器（指定虚拟主机和应用名）
     * @param port 监听端口，0则为随机
     * @param tcpMode TCP模式: 0=不监听, 1=监听端口, 2=主动连接到服务端
     * @param vhost 虚拟主机名
     * @param app 应用名
     * @param streamId 流id
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER create(int port, int tcpMode, String vhost, String app, String streamId) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamIdSegment = streamId != null ? SHARED_ARENA.allocateFrom(streamId) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_rtp_server_create2.invokeExact(port, tcpMode, vhostSegment, appSegment, streamIdSegment);
        return of(result);
    }

    /**
     * 创建 GB28181 RTP 服务器（带多路复用支持）
     * @param port 监听端口，0则为随机
     * @param tcpMode TCP模式: 0=不监听, 1=监听端口, 2=主动连接到服务端
     * @param vhost 虚拟主机名
     * @param app 应用名
     * @param streamId 流id
     * @param multiplex 多路复用RTP服务器: 1=开启, 0=不开启
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER create(int port, int tcpMode, String vhost, String app, String streamId, int multiplex) throws Throwable {
        MemorySegment vhostSegment = vhost != null ? SHARED_ARENA.allocateFrom(vhost) : MemorySegment.NULL;
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamIdSegment = streamId != null ? SHARED_ARENA.allocateFrom(streamId) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_rtp_server_create3.invokeExact(port, tcpMode, vhostSegment, appSegment, streamIdSegment, multiplex);
        return of(result);
    }

    /**
     * 创建 GB28181 RTP 服务器（使用默认虚拟主机和应用名）
     * @param port 监听端口
     * @param tcpMode TCP模式
     * @param streamId 流id
     * @param multiplex 多路复用
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER create(int port, int tcpMode, String streamId, int multiplex) throws Throwable {
        return create(port, tcpMode, "__defaultVhost__", "rtp", streamId, multiplex);
    }

    // ==================== TCP 主动模式连接 ====================

    /**
     * TCP 主动模式时连接到服务器
     * @param dstUrl 服务端地址
     * @param dstPort 服务端端口
     * @param cb 连接到服务器是否成功的回调
     * @param userData 用户数据指针
     */
    public void connect(String dstUrl, int dstPort, IMKRtpServerConnectedCallBack  cb, MemorySegment userData) throws Throwable {
        MemorySegment dstUrlSegment = dstUrl != null ? SHARED_ARENA.allocateFrom(dstUrl) : MemorySegment.NULL;
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_rtp_server_connect.invokeExact(MemorySegment.ofAddress(ptr), dstUrlSegment, dstPort, cbSegment, userData);
    }

    /**
     * TCP 主动模式时连接到服务器（带用户数据释放回调）
     * @param dstUrl 服务端地址
     * @param dstPort 服务端端口
     * @param cb 连接到服务器是否成功的回调
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void connect(String dstUrl, int dstPort, IMKRtpServerConnectedCallBack cb,
                        MemorySegment userData, IMKFreeUserDataCallBack  userDataFree) throws Throwable {
        MemorySegment dstUrlSegment = dstUrl != null ? SHARED_ARENA.allocateFrom(dstUrl) : MemorySegment.NULL;
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_rtp_server_connect2.invokeExact(MemorySegment.ofAddress(ptr), dstUrlSegment, dstPort, cbSegment, userData, freeSegment);
    }

    // ==================== 服务器控制 ====================

    /**
     * 销毁 RTP 服务器
     */
    public void release() throws Throwable {
        mk_rtp_server_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取本地监听的端口号
     * @return 端口号
     */
    public int getPort() throws Throwable {
        return (int) mk_rtp_server_port.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 监听 RTP 服务器接收流超时事件
     * @param cb 回调函数
     * @param userData 回调函数用户数据指针
     */
    public void setOnDetach(IMKRtpServerDetachCallBack cb, MemorySegment userData) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_rtp_server_set_on_detach.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
    }

    /**
     * 监听 RTP 服务器接收流超时事件（带用户数据释放回调）
     * @param cb 回调函数
     * @param userData 回调函数用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void setOnDetach(IMKRtpServerDetachCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack  userDataFree) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_rtp_server_set_on_detach2.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData, freeSegment);
    }

    /**
     * 更新 RTP 服务器过滤 SSRC
     * @param ssrc 十进制 ssrc
     */
    public void updateSsrc(int ssrc) throws Throwable {
        mk_rtp_server_update_ssrc.invokeExact(MemorySegment.ofAddress(ptr), ssrc);
    }

    // ==================== 静态查询方法 ====================

    /**
     * 获取 RTP 推流信息
     * @param app 应用名
     * @param stream 流id
     * @param cb RTP信息获取回调
     */
    public static void getRtpInfo(String app, String stream, IMKRtpGetInfoCallBack cb) throws Throwable {
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        mk_rtp_get_info.invokeExact(appSegment, streamSegment, cb);
    }

    /**
     * 暂停 RTP 超时检查
     * @param app 应用名
     * @param stream 流id
     */
    public static void pauseCheck(String app, String stream) throws Throwable {
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        mk_rtp_pause_check.invokeExact(appSegment, streamSegment);
    }

    /**
     * 恢复 RTP 超时检查
     * @param app 应用名
     * @param stream 流id
     */
    public static void resumeCheck(String app, String stream) throws Throwable {
        MemorySegment appSegment = app != null ? SHARED_ARENA.allocateFrom(app) : MemorySegment.NULL;
        MemorySegment streamSegment = stream != null ? SHARED_ARENA.allocateFrom(stream) : MemorySegment.NULL;
        mk_rtp_resume_check.invokeExact(appSegment, streamSegment);
    }

    // ==================== 便捷方法 ====================

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}