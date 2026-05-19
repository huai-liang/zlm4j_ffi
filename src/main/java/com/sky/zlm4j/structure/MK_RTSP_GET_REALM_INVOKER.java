package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_RTSP_GET_REALM_INVOKER extends  Struct<MK_RTSP_GET_REALM_INVOKER>{
    private MK_RTSP_GET_REALM_INVOKER(long ptr) {
        super(ptr);
    }

    public static MK_RTSP_GET_REALM_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_RTSP_GET_REALM_INVOKER::new);
    }

    public static MK_RTSP_GET_REALM_INVOKER of(long ptr) {
        return of(ptr, MK_RTSP_GET_REALM_INVOKER::new);
    }

    /**
     * 执行RtspSession::onGetRealm
     * @param realm 该rtsp流是否需要开启rtsp专属鉴权，null或空字符串则不鉴权
     */
    public void mk_rtsp_get_realm_invoker_do(String realm)  {
        MemorySegment realmSegment = writeCString(SHARED_ARENA,realm);
        try {
            mk_rtsp_get_realm_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), realmSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 克隆对象
     */
    public MK_RTSP_GET_REALM_INVOKER mk_rtsp_get_realm_invoker_clone() {
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_rtsp_get_realm_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁克隆对象
     */
    public void mk_rtsp_get_realm_invoker_clone_release()  {
        try {
            mk_rtsp_get_realm_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isValid() {
        return ptr != 0;
    }
}
