package com.sky.zlm4j.structure;


import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 文件访问路径鉴权 Invoker
 * 对应 HttpSession::HttpAccessPathInvoker
 * 用于控制HTTP文件服务器的目录访问权限
 */
public class MK_HTTP_ACCESS_PATH_INVOKER extends  Struct<MK_HTTP_ACCESS_PATH_INVOKER>{
    private MK_HTTP_ACCESS_PATH_INVOKER(long ptr) {
        super(ptr);
    }

    public static MK_HTTP_ACCESS_PATH_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_HTTP_ACCESS_PATH_INVOKER::new);
    }

    public static MK_HTTP_ACCESS_PATH_INVOKER of(long ptr) {
        return of(ptr, MK_HTTP_ACCESS_PATH_INVOKER::new);
    }

    // ==================== Invoker 执行方法 ====================

    /**
     * 执行 HTTP 路径访问鉴权结果
     * @param errMsg 如果为空，则代表鉴权通过，否则为错误提示，可以为null
     * @param accessPath 允许或禁止访问的根目录，可以为null
     * @param cookieLifeSecond 鉴权cookie有效期（秒）
     */
    public void doAuth(String errMsg, String accessPath, int cookieLifeSecond)  {
        MemorySegment errMsgSegment = writeCString(SHARED_ARENA,errMsg) ;
        MemorySegment accessPathSegment = writeCString(SHARED_ARENA,accessPath);
        try {
            mk_http_access_path_invoker_do.invokeExact(
                    MemorySegment.ofAddress(ptr), errMsgSegment, accessPathSegment, cookieLifeSecond);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 鉴权成功（允许访问）
     * @param accessPath 允许访问的根目录
     * @param cookieLifeSecond 鉴权cookie有效期（秒）
     */
    public void allow(String accessPath, int cookieLifeSecond)  {
        doAuth(null, accessPath, cookieLifeSecond);
    }

    /**
     * 鉴权成功（允许访问，使用默认根目录）
     * @param cookieLifeSecond 鉴权cookie有效期（秒）
     */
    public void allow(int cookieLifeSecond)  {
        doAuth(null, null, cookieLifeSecond);
    }

    /**
     * 鉴权成功（允许访问，永久有效）
     */
    public void allow()  {
        doAuth(null, null, 0);
    }

    /**
     * 鉴权失败（禁止访问）
     * @param errMsg 错误提示信息
     */
    public void deny(String errMsg)  {
        doAuth(errMsg, null, 0);
    }

    /**
     * 鉴权失败（禁止访问，使用默认错误提示）
     */
    public void deny()  {
        deny("Access denied");
    }

    /**
     * 重定向到其他路径
     * @param newAccessPath 新的访问路径
     * @param cookieLifeSecond cookie有效期
     */
    public void redirect(String newAccessPath, int cookieLifeSecond)  {
        doAuth(null, newAccessPath, cookieLifeSecond);
    }

    // ==================== 克隆与销毁 ====================

    /**
     * 克隆 MK_HTTP_ACCESS_PATH_INVOKER 对象
     * 通过克隆对象为堆对象，可以实现跨线程异步执行
     * 如果是同步执行，则没必要克隆对象
     * @return 克隆后的对象
     */
    public MK_HTTP_ACCESS_PATH_INVOKER mk_http_access_path_invoker_clone()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_http_access_path_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public void mk_http_access_path_invoker_clone_release()  {
        try {
            mk_http_access_path_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 便捷方法 ====================

    /**
     * 检查 invoker 是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}
