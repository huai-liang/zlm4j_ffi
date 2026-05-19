package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * GB28181 RTP 服务器
 * 用于接收 GB28181 的 RTP 推流
 */
public class MK_RTP_SERVER extends  Struct<MK_RTP_SERVER>{
    private MK_RTP_SERVER(long ptr) {
        super(ptr);
    }

    public static MK_RTP_SERVER of(MemorySegment ptr) {
        return of(ptr, MK_RTP_SERVER::new);
    }

    public static MK_RTP_SERVER of(long ptr) {
        return of(ptr, MK_RTP_SERVER::new);
    }

    // ==================== 创建服务器 ====================

    /**
     * 创建 GB28181 RTP 服务器
     * @param port 监听端口，0则为随机
     * @param tcpMode TCP模式: 0=不监听, 1=监听端口, 2=主动连接到服务端
     * @param streamId 该端口绑定的流id
     * @return RTP服务器对象
     */
    public static MK_RTP_SERVER mk_rtp_server_create(int port, int tcpMode, String streamId)  {
        MemorySegment streamIdSegment =  writeCString(SHARED_ARENA,streamId);
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_rtp_server_create.invokeExact(port, tcpMode, streamIdSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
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
    public static MK_RTP_SERVER mk_rtp_server_create2(int port, int tcpMode, String vhost, String app, String streamId)  {
        MemorySegment vhostSegment =  writeCString(SHARED_ARENA,vhost);
        MemorySegment appSegment =  writeCString(SHARED_ARENA,app);
        MemorySegment streamIdSegment =  writeCString(SHARED_ARENA,streamId);
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_rtp_server_create2.invokeExact(port, tcpMode, vhostSegment, appSegment, streamIdSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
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
    public static MK_RTP_SERVER mk_rtp_server_create3(int port, int tcpMode, String vhost, String app, String streamId, int multiplex)  {
        MemorySegment vhostSegment =  writeCString(SHARED_ARENA,vhost);
        MemorySegment appSegment =  writeCString(SHARED_ARENA,app);
        MemorySegment streamIdSegment =  writeCString(SHARED_ARENA,streamId);
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_rtp_server_create3.invokeExact(port, tcpMode, vhostSegment, appSegment, streamIdSegment, multiplex);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }



    // ==================== TCP 主动模式连接 ====================

    /**
     * TCP 主动模式时连接到服务器
     * @param dstUrl 服务端地址
     * @param dstPort 服务端端口
     * @param cb 连接到服务器是否成功的回调
     * @param userData 用户数据指针
     */
    public void mk_rtp_server_connect(String dstUrl, int dstPort, IMKRtpServerConnectedCallBack  cb, MemorySegment userData)  {
        MemorySegment dstUrlSegment =  writeCString(SHARED_ARENA,dstUrl);
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_rtp_server_connect.invokeExact(MemorySegment.ofAddress(ptr), dstUrlSegment, dstPort, cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * TCP 主动模式时连接到服务器（带用户数据释放回调）
     * @param dstUrl 服务端地址
     * @param dstPort 服务端端口
     * @param cb 连接到服务器是否成功的回调
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void mk_rtp_server_connect2(String dstUrl, int dstPort, IMKRtpServerConnectedCallBack cb,
                        MemorySegment userData, IMKFreeUserDataCallBack  userDataFree)  {
        MemorySegment dstUrlSegment = writeCString(SHARED_ARENA,dstUrl);
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_rtp_server_connect2.invokeExact(MemorySegment.ofAddress(ptr), dstUrlSegment, dstPort, cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 服务器控制 ====================

    /**
     * 销毁 RTP 服务器
     */
    public void mk_rtp_server_release()  {
        try {
            mk_rtp_server_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取本地监听的端口号
     * @return 端口号
     */
    public int mk_rtp_server_port()  {
        try {
            return (int) mk_rtp_server_port.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 监听 RTP 服务器接收流超时事件
     * @param cb 回调函数
     * @param userData 回调函数用户数据指针
     */
    public void mk_rtp_server_set_on_detach(IMKRtpServerDetachCallBack cb, MemorySegment userData)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_rtp_server_set_on_detach.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 监听 RTP 服务器接收流超时事件（带用户数据释放回调）
     * @param cb 回调函数
     * @param userData 回调函数用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void mk_rtp_server_set_on_detach2(IMKRtpServerDetachCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack  userDataFree)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_rtp_server_set_on_detach2.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 更新 RTP 服务器过滤 SSRC
     * @param ssrc 十进制 ssrc
     */
    public void mk_rtp_server_update_ssrc(int ssrc)  {
        try {
            mk_rtp_server_update_ssrc.invokeExact(MemorySegment.ofAddress(ptr), ssrc);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 静态查询方法 ====================

    /**
     * 获取 RTP 推流信息
     * @param app 应用名
     * @param stream 流id
     * @param cb RTP信息获取回调
     */
    public static void mk_rtp_get_info(String app, String stream, IMKRtpGetInfoCallBack cb)  {
        MemorySegment appSegment = writeCString(SHARED_ARENA,app);
        MemorySegment streamSegment = writeCString(SHARED_ARENA,stream);
        try {
            mk_rtp_get_info.invokeExact(appSegment, streamSegment, cb);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 暂停 RTP 超时检查
     * @param app 应用名
     * @param stream 流id
     */
    public static void mk_rtp_pause_check(String app, String stream)  {
        MemorySegment appSegment = writeCString(SHARED_ARENA,app);
        MemorySegment streamSegment = writeCString(SHARED_ARENA,stream);
        try {
            mk_rtp_pause_check.invokeExact(appSegment, streamSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 恢复 RTP 超时检查
     * @param app 应用名
     * @param stream 流id
     */
    public static void mk_rtp_resume_check(String app, String stream)  {
        MemorySegment appSegment = writeCString(SHARED_ARENA,app);
        MemorySegment streamSegment = writeCString(SHARED_ARENA,stream);
        try {
            mk_rtp_resume_check.invokeExact(appSegment, streamSegment);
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