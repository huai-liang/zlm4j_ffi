package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_auth_invoker_do;

public class MK_AUTH_INVOKER extends  Struct<MK_AUTH_INVOKER>{
    private MK_AUTH_INVOKER(long ptr) {
        super(ptr);
    }

    public static MK_AUTH_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_AUTH_INVOKER::new);
    }

    public static MK_AUTH_INVOKER of(long ptr) {
        return of(ptr, MK_AUTH_INVOKER::new);
    }
    // ==================== Invoker 执行方法 ====================

    /**
     * 执行鉴权结果
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     */
    public void mk_auth_invoker_do(String errMsg)  {
        MemorySegment errMsgSegment = errMsg != null ? SHARED_ARENA.allocateFrom(errMsg) : MemorySegment.NULL;
        try {
            mk_auth_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), errMsgSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 鉴权成功
     */
    public void success()  {
        mk_auth_invoker_do(null);
    }

    /**
     * 鉴权失败
     * @param errMsg 错误提示
     */
    public void fail(String errMsg)  {
        mk_auth_invoker_do(errMsg);
    }

    // ==================== 克隆与销毁 ====================

    /**
     * 克隆MK_AUTH_INVOKER对象
     * 通过克隆对象为堆对象，可以实现跨线程异步执行
     * 如果是同步执行，则没必要克隆对象
     * @return 克隆后的对象
     */
    public MK_AUTH_INVOKER mk_auth_invoker_clone() {
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_auth_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public void mk_auth_invoker_clone_release()  {
        try {
            mk_auth_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 便捷方法 ====================

    /**
     * 检查invoker是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}
