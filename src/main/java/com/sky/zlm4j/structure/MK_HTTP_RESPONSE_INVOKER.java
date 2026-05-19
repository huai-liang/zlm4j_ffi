package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 响应 Invoker
 * 对应 HttpSession::HttpResponseInvoker
 * 用于返回 HTTP 响应给客户端
 */
public class MK_HTTP_RESPONSE_INVOKER extends  Struct<MK_HTTP_RESPONSE_INVOKER>{
    private MK_HTTP_RESPONSE_INVOKER(long ptr) {
        super(ptr);
    }

    public static MK_HTTP_RESPONSE_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_HTTP_RESPONSE_INVOKER::new);
    }

    public static MK_HTTP_RESPONSE_INVOKER of(long ptr) {
        return of(ptr, MK_HTTP_RESPONSE_INVOKER::new);
    }

    // ==================== 响应方法 ====================

    /**
     * 发送 HTTP 响应（使用 HttpBody 对象）
     * @param responseCode HTTP 状态码，例如 200
     * @param responseHeader 响应头数组，例如 {"Content-Type", "text/html", NULL} 必须以 NULL 结尾
     * @param responseBody Body 对象
     */
    public void mk_http_response_invoker_do(int responseCode, String[] responseHeader, MK_HTTP_BODY responseBody)  {
        MemorySegment headerSegment = buildHeaderArray(responseHeader, SHARED_ARENA);
        MemorySegment bodySegment = responseBody != null ? responseBody.getPointer() : MemorySegment.NULL;
        try {
            mk_http_response_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), responseCode, headerSegment, bodySegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送 HTTP 响应（使用字符串响应体）
     * @param responseCode HTTP 状态码，例如 200
     * @param responseHeader 响应头数组，例如 {"Content-Type", "text/html", NULL} 必须以 NULL 结尾
     * @param responseContent 响应内容字符串
     */
    public void mk_http_response_invoker_do_string(int responseCode, String[] responseHeader, String responseContent)  {
        MemorySegment headerSegment = buildHeaderArray(responseHeader, SHARED_ARENA);
        MemorySegment contentSegment = writeCString(SHARED_ARENA,responseContent);
        try {
            mk_http_response_invoker_do_string.invokeExact(MemorySegment.ofAddress(ptr), responseCode, headerSegment, contentSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 发送文件作为响应（支持 Range 请求）
     * @param requestParser 请求的 parser 对象，用于提取 Range 头信息
     * @param responseHeader 响应头数组
     * @param responseFilePath 文件路径
     */
    public void mk_http_response_invoker_do_file(MK_PARSER requestParser, String[] responseHeader, String responseFilePath)  {
        MemorySegment headerSegment = buildHeaderArray(responseHeader, SHARED_ARENA);
        MemorySegment filePathSegment = writeCString(SHARED_ARENA,responseFilePath);
        MemorySegment parserSegment = requestParser != null ? requestParser.getPointer() : MemorySegment.NULL;
        try {
            mk_http_response_invoker_do_file.invokeExact(MemorySegment.ofAddress(ptr), parserSegment, headerSegment, filePathSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }



    // ==================== 克隆与销毁 ====================

    /**
     * 克隆 MK_HTTP_RESPONSE_INVOKER 对象
     * 通过克隆对象为堆对象，可以实现跨线程异步执行
     * 如果是同步执行，则没必要克隆对象
     * @return 克隆后的对象
     */
    public MK_HTTP_RESPONSE_INVOKER mk_http_response_invoker_clone()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_http_response_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public void mk_http_response_invoker_clone_release()  {
        try {
            mk_http_response_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 辅助方法 ====================

    /**
     * 构建 C 风格的字符串数组（以 NULL 结尾）
     * @param strings 字符串数组
     * @param arena 内存分配器
     * @return MemorySegment 指针数组
     */
    private static MemorySegment buildHeaderArray(String[] strings, Arena arena) {
        if (strings == null || strings.length == 0) {
            return MemorySegment.NULL;
        }

        // 分配指针数组
        MemorySegment ptrArray = arena.allocate(ValueLayout.ADDRESS, strings.length);

        for (int i = 0; i < strings.length; i++) {
            if (strings[i] != null) {
                MemorySegment strSegment = arena.allocateFrom(strings[i]);
                ptrArray.set(ValueLayout.ADDRESS, i * 8, strSegment);
            } else {
                ptrArray.set(ValueLayout.ADDRESS, i * 8, MemorySegment.NULL);
            }
        }

        return ptrArray;
    }

    /**
     * 根据文件扩展名获取 Content-Type
     */
    private static String getContentTypeByExtension(String filePath) {
        if (filePath == null) return "application/octet-stream";

        String ext = filePath.substring(filePath.lastIndexOf('.') + 1).toLowerCase();

        switch (ext) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "webp":
                return "image/webp";
            case "svg":
                return "image/svg+xml";
            case "mp4":
                return "video/mp4";
            case "webm":
                return "video/webm";
            case "mp3":
                return "audio/mpeg";
            case "wav":
                return "audio/wav";
            case "pdf":
                return "application/pdf";
            case "json":
                return "application/json";
            case "xml":
                return "application/xml";
            case "css":
                return "text/css";
            case "js":
                return "application/javascript";
            case "html":
            case "htm":
                return "text/html";
            case "txt":
                return "text/plain";
            default:
                return "application/octet-stream";
        }
    }

    /**
     * 检查 invoker 是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}