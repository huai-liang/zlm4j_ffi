package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 响应 Invoker
 * 对应 HttpSession::HttpResponseInvoker
 * 用于返回 HTTP 响应给客户端
 */
public class MK_HTTP_RESPONSE_INVOKER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_HTTP_RESPONSE_INVOKER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_HTTP_RESPONSE_INVOKER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_HTTP_RESPONSE_INVOKER(ptr.address());
    }

    public static MK_HTTP_RESPONSE_INVOKER of(long ptr) {
        return ptr == 0 ? null : new MK_HTTP_RESPONSE_INVOKER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 响应方法 ====================

    /**
     * 发送 HTTP 响应（使用 HttpBody 对象）
     * @param responseCode HTTP 状态码，例如 200
     * @param responseHeader 响应头数组，例如 {"Content-Type", "text/html", NULL} 必须以 NULL 结尾
     * @param responseBody Body 对象
     */
    public void doResponse(int responseCode, String[] responseHeader, MK_HTTP_BODY responseBody) throws Throwable {
        MemorySegment headerSegment = buildHeaderArray(responseHeader, SHARED_ARENA);
        MemorySegment bodySegment = responseBody != null ? responseBody.getPointer() : MemorySegment.NULL;
        mk_http_response_invoker_do.invokeExact(MemorySegment.ofAddress(ptr), responseCode, headerSegment, bodySegment);
    }

    /**
     * 发送 HTTP 响应（使用字符串响应体）
     * @param responseCode HTTP 状态码，例如 200
     * @param responseHeader 响应头数组，例如 {"Content-Type", "text/html", NULL} 必须以 NULL 结尾
     * @param responseContent 响应内容字符串
     */
    public void doResponseString(int responseCode, String[] responseHeader, String responseContent) throws Throwable {
        MemorySegment headerSegment = buildHeaderArray(responseHeader, SHARED_ARENA);
        MemorySegment contentSegment = responseContent != null ? SHARED_ARENA.allocateFrom(responseContent) : MemorySegment.NULL;
        mk_http_response_invoker_do_string.invokeExact(MemorySegment.ofAddress(ptr), responseCode, headerSegment, contentSegment);
    }

    /**
     * 发送文件作为响应（支持 Range 请求）
     * @param requestParser 请求的 parser 对象，用于提取 Range 头信息
     * @param responseHeader 响应头数组
     * @param responseFilePath 文件路径
     */
    public void doFile(MK_PARSER requestParser, String[] responseHeader, String responseFilePath) throws Throwable {
        MemorySegment headerSegment = buildHeaderArray(responseHeader, SHARED_ARENA);
        MemorySegment filePathSegment = responseFilePath != null ? SHARED_ARENA.allocateFrom(responseFilePath) : MemorySegment.NULL;
        MemorySegment parserSegment = requestParser != null ? requestParser.getPointer() : MemorySegment.NULL;
        mk_http_response_invoker_do_file.invokeExact(MemorySegment.ofAddress(ptr), parserSegment, headerSegment, filePathSegment);
    }

    // ==================== 便捷响应方法 ====================

    /**
     * 发送 JSON 响应
     * @param statusCode HTTP 状态码
     * @param json JSON 字符串
     */
    public void sendJson(int statusCode, String json) throws Throwable {
        String[] headers = {
                "Content-Type", "application/json; charset=utf-8",
                "Access-Control-Allow-Origin", "*",
                null
        };
        doResponseString(statusCode, headers, json);
    }

    /**
     * 发送成功 JSON 响应（200）
     * @param json JSON 字符串
     */
    public void sendJsonSuccess(String json) throws Throwable {
        sendJson(200, json);
    }

    /**
     * 发送成功响应（200）
     * @param content 响应内容
     */
    public void sendOk(String content) throws Throwable {
        String[] headers = {
                "Content-Type", "text/plain; charset=utf-8",
                null
        };
        doResponseString(200, headers, content);
    }

    /**
     * 发送成功响应（200，HTML格式）
     * @param html HTML 内容
     */
    public void sendHtml(String html) throws Throwable {
        String[] headers = {
                "Content-Type", "text/html; charset=utf-8",
                null
        };
        doResponseString(200, headers, html);
    }

    /**
     * 发送错误响应
     * @param statusCode HTTP 状态码
     * @param errorMsg 错误信息
     */
    public void sendError(int statusCode, String errorMsg) throws Throwable {
        String[] headers = {
                "Content-Type", "text/plain; charset=utf-8",
                null
        };
        doResponseString(statusCode, headers, errorMsg);
    }

    /**
     * 发送 400 Bad Request
     */
    public void sendBadRequest(String message) throws Throwable {
        sendError(400, message != null ? message : "Bad Request");
    }

    /**
     * 发送 401 Unauthorized
     */
    public void sendUnauthorized(String message) throws Throwable {
        String[] headers = {
                "Content-Type", "text/plain; charset=utf-8",
                "WWW-Authenticate", "Basic realm=\"Access to the site\"",
                null
        };
        doResponseString(401, headers, message != null ? message : "Unauthorized");
    }

    /**
     * 发送 403 Forbidden
     */
    public void sendForbidden(String message) throws Throwable {
        sendError(403, message != null ? message : "Forbidden");
    }

    /**
     * 发送 404 Not Found
     */
    public void sendNotFound(String message) throws Throwable {
        sendError(404, message != null ? message : "Not Found");
    }

    /**
     * 发送 405 Method Not Allowed
     */
    public void sendMethodNotAllowed(String allowedMethods) throws Throwable {
        String[] headers = {
                "Content-Type", "text/plain; charset=utf-8",
                "Allow", allowedMethods != null ? allowedMethods : "GET, POST",
                null
        };
        doResponseString(405, headers, "Method Not Allowed");
    }

    /**
     * 发送 500 Internal Server Error
     */
    public void sendInternalError(String message) throws Throwable {
        sendError(500, message != null ? message : "Internal Server Error");
    }

    /**
     * 发送 302 重定向
     * @param location 重定向地址
     */
    public void sendRedirect(String location) throws Throwable {
        String[] headers = {
                "Location", location,
                "Content-Type", "text/plain",
                null
        };
        doResponseString(302, headers, "Redirecting to " + location);
    }

    /**
     * 发送文件（支持 Range 请求）
     * @param requestParser 请求 parser
     * @param filePath 文件路径
     * @param contentType MIME 类型
     */
    public void sendFile(MK_PARSER requestParser, String filePath, String contentType) throws Throwable {
        String[] headers = {
                "Content-Type", contentType != null ? contentType : "application/octet-stream",
                "Accept-Ranges", "bytes",
                "Cache-Control", "no-cache",
                null
        };
        doFile(requestParser, headers, filePath);
    }

    /**
     * 发送文件下载（强制下载）
     * @param requestParser 请求 parser
     * @param filePath 文件路径
     * @param downloadFileName 下载文件名
     */
    public void sendFileDownload(MK_PARSER requestParser, String filePath, String downloadFileName) throws Throwable {
        String[] headers = {
                "Content-Type", "application/octet-stream",
                "Content-Disposition", "attachment; filename=\"" + downloadFileName + "\"",
                "Accept-Ranges", "bytes",
                null
        };
        doFile(requestParser, headers, filePath);
    }

    /**
     * 发送图片
     * @param requestParser 请求 parser
     * @param imagePath 图片路径
     */
    public void sendImage(MK_PARSER requestParser, String imagePath) throws Throwable {
        String contentType = getContentTypeByExtension(imagePath);
        sendFile(requestParser, imagePath, contentType);
    }

    /**
     * 发送视频（支持拖拽播放）
     * @param requestParser 请求 parser
     * @param videoPath 视频路径
     */
    public void sendVideo(MK_PARSER requestParser, String videoPath) throws Throwable {
        String[] headers = {
                "Content-Type", "video/mp4",
                "Accept-Ranges", "bytes",
                "Cache-Control", "no-cache",
                null
        };
        doFile(requestParser, headers, videoPath);
    }

    /**
     * 发送跨域响应头（CORS）
     */
    public void sendCorsResponse() throws Throwable {
        String[] headers = {
                "Access-Control-Allow-Origin", "*",
                "Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS",
                "Access-Control-Allow-Headers", "Content-Type, Authorization",
                "Access-Control-Max-Age", "86400",
                "Content-Type", "text/plain",
                null
        };
        doResponseString(204, headers, "");
    }

    // ==================== 克隆与销毁 ====================

    /**
     * 克隆 MK_HTTP_RESPONSE_INVOKER 对象
     * 通过克隆对象为堆对象，可以实现跨线程异步执行
     * 如果是同步执行，则没必要克隆对象
     * @return 克隆后的对象
     */
    public MK_HTTP_RESPONSE_INVOKER mk_http_response_invoker_clone() throws Throwable {
        MemorySegment result = (MemorySegment) mk_http_response_invoker_clone.invokeExact(MemorySegment.ofAddress(ptr));
        return of(result);
    }

    /**
     * 销毁堆上的克隆对象
     */
    public void cloneRelease() throws Throwable {
        mk_http_response_invoker_clone_release.invokeExact(MemorySegment.ofAddress(ptr));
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