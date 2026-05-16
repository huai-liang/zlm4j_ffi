package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_RTSP_AUTH_INVOKER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_RTSP_AUTH_INVOKER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_RTSP_AUTH_INVOKER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_RTSP_AUTH_INVOKER(ptr.address());
    }

    public static MK_RTSP_AUTH_INVOKER of(long ptr) {
        return ptr == 0 ? null : new MK_RTSP_AUTH_INVOKER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    /**
     * 执行RtspSession::onAuth
     * @param encrypted true表示是md5加密的密码，false表示是明文密码
     *                  在请求明文密码时如果提供md5密码则会导致认证失败
     * @param pwdOrMd5 明文密码或者md5加密的密码
     */
    public void doAuth(int encrypted, String pwdOrMd5) throws Throwable {
        MemorySegment pwdSegment = pwdOrMd5 != null ? SHARED_ARENA.allocateFrom(pwdOrMd5) : MemorySegment.NULL;
        mk_rtsp_auth_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), encrypted, pwdSegment);
    }

    /**
     * 提供明文密码
     */
    public void authWithPlainPwd(String password) throws Throwable {
        doAuth(0, password);
    }

    /**
     * 提供MD5加密密码
     */
    public void authWithMd5(String md5) throws Throwable {
        doAuth(1, md5);
    }

    /**
     * 克隆对象
     */
    public MK_RTSP_AUTH_INVOKER mk_rtsp_auth_invoker_clone() throws Throwable {
        MemorySegment result = (MemorySegment) mk_rtsp_auth_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        return of(result);
    }

    /**
     * 销毁克隆对象
     */
    public void cloneRelease() throws Throwable {
        mk_rtsp_auth_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    public boolean isValid() {
        return ptr != 0;
    }
}