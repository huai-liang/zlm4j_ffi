package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_RTSP_AUTH_INVOKER extends  Struct<MK_RTSP_AUTH_INVOKER>{
    private MK_RTSP_AUTH_INVOKER(long ptr) {
        super(ptr);
    }

    public static MK_RTSP_AUTH_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_RTSP_AUTH_INVOKER::new);
    }

    public static MK_RTSP_AUTH_INVOKER of(long ptr) {
        return of(ptr, MK_RTSP_AUTH_INVOKER::new);
    }

    /**
     * 执行RtspSession::onAuth
     * @param encrypted true表示是md5加密的密码，false表示是明文密码
     *                  在请求明文密码时如果提供md5密码则会导致认证失败
     * @param pwdOrMd5 明文密码或者md5加密的密码
     */
    public void doAuth(int encrypted, String pwdOrMd5)  {
        MemorySegment pwdSegment = writeCString(SHARED_ARENA,pwdOrMd5);
        try {
            mk_rtsp_auth_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), encrypted, pwdSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 提供明文密码
     */
    public void authWithPlainPwd(String password)  {
        doAuth(0, password);
    }

    /**
     * 提供MD5加密密码
     */
    public void authWithMd5(String md5)  {
        doAuth(1, md5);
    }

    /**
     * 克隆对象
     */
    public MK_RTSP_AUTH_INVOKER mk_rtsp_auth_invoker_clone()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_rtsp_auth_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁克隆对象
     */
    public void mk_rtsp_auth_invoker_clone_release()  {
        try {
            mk_rtsp_auth_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isValid() {
        return ptr != 0;
    }
}