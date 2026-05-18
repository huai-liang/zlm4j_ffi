package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * TCP会话强引用对象
 */
public class MK_TCP_SESSION_REF extends  Struct<MK_TCP_SESSION_REF>{
    private MK_TCP_SESSION_REF(long ptr) {
        super(ptr);
    }

    public static MK_TCP_SESSION_REF of(MemorySegment ptr) {
        return of(ptr, MK_TCP_SESSION_REF::new);
    }

    public static MK_TCP_SESSION_REF of(long ptr) {
        return of(ptr, MK_TCP_SESSION_REF::new);
    }
    /**
     * 删除强引用
     */
    public void release() throws Throwable {
        mk_tcp_session_ref_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 根据强引用获取MK_TCP_SESSION对象
     */
    public MK_TCP_SESSION getSession() throws Throwable {
        MemorySegment result = (MemorySegment) mk_tcp_session_from_ref.invokeExact(MemorySegment.ofAddress(ptr));
        return MK_TCP_SESSION.of(result);
    }
}