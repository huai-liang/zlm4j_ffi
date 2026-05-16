package com.sky.zlm4j.structure;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 文件访问路径鉴权 Invoker
 * 对应 HttpSession::HttpAccessPathInvoker
 * 用于控制HTTP文件服务器的目录访问权限
 */
public class MK_HTTP_ACCESS_PATH_INVOKER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_HTTP_ACCESS_PATH_INVOKER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_HTTP_ACCESS_PATH_INVOKER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_HTTP_ACCESS_PATH_INVOKER(ptr.address());
    }

    public static MK_HTTP_ACCESS_PATH_INVOKER of(long ptr) {
        return ptr == 0 ? null : new MK_HTTP_ACCESS_PATH_INVOKER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== Invoker 执行方法 ====================

    /**
     * 执行 HTTP 路径访问鉴权结果
     * @param errMsg 如果为空，则代表鉴权通过，否则为错误提示，可以为null
     * @param accessPath 允许或禁止访问的根目录，可以为null
     * @param cookieLifeSecond 鉴权cookie有效期（秒）
     */
    public void doAuth(String errMsg, String accessPath, int cookieLifeSecond) throws Throwable {
        MemorySegment errMsgSegment = errMsg != null ? SHARED_ARENA.allocateFrom(errMsg) : MemorySegment.NULL;
        MemorySegment accessPathSegment = accessPath != null ? SHARED_ARENA.allocateFrom(accessPath) : MemorySegment.NULL;
        mk_http_access_path_invoker_do.invokeExact(
                MemorySegment.ofAddress(ptr), errMsgSegment, accessPathSegment, cookieLifeSecond);
    }

    /**
     * 鉴权成功（允许访问）
     * @param accessPath 允许访问的根目录
     * @param cookieLifeSecond 鉴权cookie有效期（秒）
     */
    public void allow(String accessPath, int cookieLifeSecond) throws Throwable {
        doAuth(null, accessPath, cookieLifeSecond);
    }

    /**
     * 鉴权成功（允许访问，使用默认根目录）
     * @param cookieLifeSecond 鉴权cookie有效期（秒）
     */
    public void allow(int cookieLifeSecond) throws Throwable {
        doAuth(null, null, cookieLifeSecond);
    }

    /**
     * 鉴权成功（允许访问，永久有效）
     */
    public void allow() throws Throwable {
        doAuth(null, null, 0);
    }

    /**
     * 鉴权失败（禁止访问）
     * @param errMsg 错误提示信息
     */
    public void deny(String errMsg) throws Throwable {
        doAuth(errMsg, null, 0);
    }

    /**
     * 鉴权失败（禁止访问，使用默认错误提示）
     */
    public void deny() throws Throwable {
        deny("Access denied");
    }

    /**
     * 重定向到其他路径
     * @param newAccessPath 新的访问路径
     * @param cookieLifeSecond cookie有效期
     */
    public void redirect(String newAccessPath, int cookieLifeSecond) throws Throwable {
        doAuth(null, newAccessPath, cookieLifeSecond);
    }

    // ==================== 克隆与销毁 ====================

    /**
     * 克隆 MK_HTTP_ACCESS_PATH_INVOKER 对象
     * 通过克隆对象为堆对象，可以实现跨线程异步执行
     * 如果是同步执行，则没必要克隆对象
     * @return 克隆后的对象
     */
    public MK_HTTP_ACCESS_PATH_INVOKER mk_http_access_path_invoker_clone() throws Throwable {
        MemorySegment result = (MemorySegment) mk_http_access_path_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        return of(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public void mk_http_access_path_invoker_clone_release() throws Throwable {
        mk_http_access_path_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 便捷方法 ====================

    /**
     * 检查 invoker 是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}
