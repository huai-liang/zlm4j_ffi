package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKPublishCallBack;
import com.sky.zlm4j.core.ZLMediaKit;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 推流器
 * 用于将本地媒体流推送到 RTMP/RTSP 服务器
 */
public class MK_PUSHER extends  Struct<MK_PUSHER>{
    private MK_PUSHER(long ptr) {
        super(ptr);
    }

    public static MK_PUSHER of(MemorySegment ptr) {
        return of(ptr, MK_PUSHER::new);
    }

    public static MK_PUSHER of(long ptr) {
        return of(ptr, MK_PUSHER::new);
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
    public static MK_PUSHER mk_pusher_create(String schema, String vhost, String app, String stream)  {
        MemorySegment schemaSegment = writeCString(SHARED_ARENA,schema);
        MemorySegment vhostSegment = writeCString(SHARED_ARENA,vhost);
        MemorySegment appSegment = writeCString(SHARED_ARENA,app);
        MemorySegment streamSegment = writeCString(SHARED_ARENA,stream);

        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_pusher_create.invokeExact(schemaSegment, vhostSegment, appSegment, streamSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }


    /**
     * 创建推流器（从 MediaSource 对象）
     * @param mediaSource MediaSource 对象
     * @return 推流器对象
     */
    public static MK_PUSHER mk_pusher_create_src(MK_MEDIA_SOURCE mediaSource)  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_pusher_create_src.invokeExact(mediaSource.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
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
    public void mk_pusher_set_option(String key, String val)  {
        MemorySegment keySegment = writeCString(SHARED_ARENA,key);
        MemorySegment valSegment = writeCString(SHARED_ARENA,val);
        try {
            mk_pusher_set_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment, valSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }





    // ==================== 推流控制 ====================

    /**
     * 开始推流
     * @param url 推流地址，支持 rtsp:// 或 rtmp://
     */
    public void mk_pusher_publish(String url)  {
        MemorySegment urlSegment = writeCString(SHARED_ARENA,url);
        try {
            mk_pusher_publish.invokeExact(MemorySegment.ofAddress(ptr), urlSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 释放推流器
     */
    public void mk_pusher_release()  {
        try {
            mk_pusher_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 回调设置 ====================

    /**
     * 设置推流结果回调
     * @param cb 回调函数（推流成功或失败时调用）
     * @param userData 用户数据指针
     */
    public void mk_pusher_set_on_result(IMKPublishCallBack cb, MemorySegment userData)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_result.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 设置推流结果回调（带用户数据释放回调）
     * @param cb 回调函数
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void mk_pusher_set_on_result2(IMKPublishCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack userDataFree)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_result2.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 设置推流被异常中断的回调
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void mk_pusher_set_on_shutdown(IMKPublishCallBack cb, MemorySegment userData)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_shutdown.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 设置推流被异常中断的回调（带用户数据释放回调）
     * @param cb 回调函数
     * @param userData 用户数据指针
     * @param userDataFree 用户数据释放回调
     */
    public void mk_pusher_set_on_shutdown2(IMKPublishCallBack cb, MemorySegment userData, IMKFreeUserDataCallBack  userDataFree)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_pusher_set_on_shutdown2.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData, freeSegment);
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