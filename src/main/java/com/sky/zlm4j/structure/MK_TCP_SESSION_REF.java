package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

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
    public void mk_tcp_session_ref_release()  {
        try {
            mk_tcp_session_ref_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 根据强引用获取MK_TCP_SESSION对象
     */
    public MK_TCP_SESSION mk_tcp_session_from_ref() {
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_tcp_session_from_ref.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return MK_TCP_SESSION.of(result);
    }
}