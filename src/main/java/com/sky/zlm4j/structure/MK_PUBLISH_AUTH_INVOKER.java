package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_publish_auth_invoker_do;
import static com.sky.zlm4j.core.ZLMediaKit.mk_publish_auth_invoker_do2;

public class MK_PUBLISH_AUTH_INVOKER extends  Struct<MK_PUBLISH_AUTH_INVOKER>{
    private MK_PUBLISH_AUTH_INVOKER(long ptr) {
        super(ptr);
    }

    public static MK_PUBLISH_AUTH_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_PUBLISH_AUTH_INVOKER::new);
    }

    public static MK_PUBLISH_AUTH_INVOKER of(long ptr) {
        return of(ptr, MK_PUBLISH_AUTH_INVOKER::new);
    }
    // ==================== Invoker 执行方法 ====================

    /**
     * 执行推流鉴权结果
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     * @param enableHls 是否允许转换hls（1:允许，0:禁止）
     * @param enableMp4 是否允许MP4录制（1:允许，0:禁止）
     */
    public void mk_publish_auth_invoker_do(String errMsg, int enableHls, int enableMp4)  {
        MemorySegment errMsgSegment = errMsg != null ? SHARED_ARENA.allocateFrom(errMsg) : MemorySegment.NULL;
        try {
            mk_publish_auth_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), errMsgSegment, enableHls, enableMp4);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 执行推流鉴权结果（带ProtocolOption配置）
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     * @param option ProtocolOption相关配置
     */
    public void mk_publish_auth_invoker_do2(String errMsg, MK_INI option)  {
        MemorySegment errMsgSegment = errMsg != null ? SHARED_ARENA.allocateFrom(errMsg) : MemorySegment.NULL;
        MemorySegment optionSegment = option != null ? option.getPointer() : MemorySegment.NULL;
        try {
            mk_publish_auth_invoker_do2.invokeExact(MemorySegment.ofAddress(ptr), errMsgSegment, optionSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 鉴权成功
     * @param enableHls 是否允许hls
     * @param enableMp4 是否允许mp4
     */
    public void success(int enableHls, int enableMp4)  {
        mk_publish_auth_invoker_do(null, enableHls, enableMp4);
    }

    /**
     * 鉴权成功（使用默认配置）
     */
    public void success()  {
        success(1, 1);
    }

    /**
     * 鉴权失败
     * @param errMsg 错误提示
     */
    public void fail(String errMsg)  {
        mk_publish_auth_invoker_do(errMsg, 0, 0);
    }

    // ==================== 克隆与销毁 ====================

    /**
     * 克隆MK_PUBLISH_AUTH_INVOKER对象
     * 通过克隆对象为堆对象，可以实现跨线程异步执行
     * @return 克隆后的对象
     */
    public MK_PUBLISH_AUTH_INVOKER mk_publish_auth_invoker_clone()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_publish_auth_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public void mk_publish_auth_invoker_clone_release()  {
        try {
            mk_publish_auth_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 便捷方法 ====================

    public boolean isValid() {
        return ptr != 0;
    }
}
