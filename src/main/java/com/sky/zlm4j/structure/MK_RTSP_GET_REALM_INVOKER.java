package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_RTSP_GET_REALM_INVOKER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_RTSP_GET_REALM_INVOKER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_RTSP_GET_REALM_INVOKER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_RTSP_GET_REALM_INVOKER(ptr.address());
    }

    public static MK_RTSP_GET_REALM_INVOKER of(long ptr) {
        return ptr == 0 ? null : new MK_RTSP_GET_REALM_INVOKER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    /**
     * 执行RtspSession::onGetRealm
     * @param realm 该rtsp流是否需要开启rtsp专属鉴权，null或空字符串则不鉴权
     */
    public void doRealm(String realm) throws Throwable {
        MemorySegment realmSegment = realm != null ? SHARED_ARENA.allocateFrom(realm) : MemorySegment.NULL;
        mk_rtsp_get_realm_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), realmSegment);
    }

    /**
     * 克隆对象
     */
    public MK_RTSP_GET_REALM_INVOKER mk_rtsp_get_realm_invoker_clone() {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_rtsp_get_realm_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁克隆对象
     */
    public void mk_rtsp_get_realm_invoker_clone_release() throws Throwable {
        mk_rtsp_get_realm_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    public boolean isValid() {
        return ptr != 0;
    }
}
