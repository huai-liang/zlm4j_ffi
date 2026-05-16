package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKParserHeaderCallBack;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 请求解析器
 * 对应 Parser 对象的 C 映射
 * 用于解析 HTTP 请求，获取请求方法、URL、参数、头部等信息
 */
public class MK_PARSER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_PARSER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_PARSER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_PARSER(ptr.address());
    }

    public static MK_PARSER of(long ptr) {
        return ptr == 0 ? null : new MK_PARSER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 请求基本信息 ====================

    /**
     * 获取请求方法
     * @return 请求方法，例如 GET、POST、PUT、DELETE 等
     */
    public String getMethod() throws Throwable {
        MemorySegment result = (MemorySegment) mk_parser_get_method.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取请求 URL（不包括 ? 后面的参数）
     * @return URL 路径
     */
    public String getUrl() throws Throwable {
        MemorySegment result = (MemorySegment) mk_parser_get_url.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取 URL 参数部分（? 后面的字符串）
     * @return 参数字符串，例如 "key1=value1&key2=value2"
     */
    public String getUrlParams() throws Throwable {
        MemorySegment result = (MemorySegment) mk_parser_get_url_params.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取协议尾部信息
     * @return 例如 HTTP/1.1
     */
    public String getTail() throws Throwable {
        MemorySegment result = (MemorySegment) mk_parser_get_tail.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    // ==================== URL 参数获取 ====================

    /**
     * 获取 URL 参数中指定 key 的值
     * @param key 参数名
     * @return 参数值，不存在则返回 null
     */
    public String getUrlParam(String key) throws Throwable {
        MemorySegment keySegment = key != null ? SHARED_ARENA.allocateFrom(key) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_parser_get_url_param.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        return result != null ? readCString(result) : null;
    }

    // ==================== HTTP 头部获取 ====================

    /**
     * 获取指定 HTTP 头字段的值
     * @param key 头字段名，例如 "Content-Type", "Host" 等
     * @return 头字段值，不存在则返回 null
     */
    public String getHeader(String key) throws Throwable {
        MemorySegment keySegment = key != null ? SHARED_ARENA.allocateFrom(key) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_parser_get_header.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取所有 HTTP 头
     * @param callback 回调函数，遍历每个头字段
     * @param userData 用户数据指针
     */
    public void forEachHeader(IMKParserHeaderCallBack  callback, MemorySegment userData) throws Throwable {
        MemorySegment cbSegment = callback != null ? callback.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        mk_parser_headers_for_each.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
    }

    // ==================== HTTP Body 获取 ====================

    /**
     * 获取 HTTP Body 内容
     * @param length 返回 body 长度（通过数组传回）
     * @return body 内容的 MemorySegment
     */
    public MemorySegment getContent(long[] length) throws Throwable {
        // 创建长度参数的 MemorySegment
        MemorySegment lengthSegment = MemorySegment.ofArray(new long[]{0});
        MemorySegment result = (MemorySegment) mk_parser_get_content.invokeExact(MemorySegment.ofAddress(ptr), lengthSegment);
        if (length != null && length.length > 0) {
            length[0] = lengthSegment.get(ValueLayout.JAVA_LONG, 0);
        }
        return result;
    }

    /**
     * 获取 HTTP Body 字符串
     * @return Body 内容字符串
     */
    public String getContentString() throws Throwable {
        long[] length = new long[1];
        MemorySegment content = getContent(length);
        if (content == null || length[0] == 0) {
            return null;
        }
        return readCString(content);
    }

    /**
     * 获取 HTTP Body 字节数组
     * @return Body 内容字节数组
     */
//    public byte[] getContentBytes() throws Throwable {
//        long[] length = new long[1];
//        MemorySegment content = getContent(length);
//        if (content == null || length[0] == 0) {
//            return new byte[0];
//        }
//        return content.toArray(new byte[(int) length[0]]);
//    }

    // ==================== 便捷方法 ====================

    /**
     * 检查是否是 GET 请求
     */
    public boolean isGet() throws Throwable {
        String method = getMethod();
        return "GET".equals(method);
    }

    /**
     * 检查是否是 POST 请求
     */
    public boolean isPost() throws Throwable {
        String method = getMethod();
        return "POST".equals(method);
    }

    /**
     * 检查是否是 PUT 请求
     */
    public boolean isPut() throws Throwable {
        String method = getMethod();
        return "PUT".equals(method);
    }

    /**
     * 检查是否是 DELETE 请求
     */
    public boolean isDelete() throws Throwable {
        String method = getMethod();
        return "DELETE".equals(method);
    }

    /**
     * 检查是否是 OPTIONS 请求
     */
    public boolean isOptions() throws Throwable {
        String method = getMethod();
        return "OPTIONS".equals(method);
    }

    /**
     * 检查是否是 HEAD 请求
     */
    public boolean isHead() throws Throwable {
        String method = getMethod();
        return "HEAD".equals(method);
    }

    /**
     * 获取 Content-Type 头
     */
    public String getContentType() throws Throwable {
        return getHeader("Content-Type");
    }

    /**
     * 获取 Content-Length 头
     */
    public long getContentLength() throws Throwable {
        String len = getHeader("Content-Length");
        if (len == null) return 0;
        try {
            return Long.parseLong(len);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 获取 Host 头
     */
    public String getHost() throws Throwable {
        return getHeader("Host");
    }

    /**
     * 获取 User-Agent 头
     */
    public String getUserAgent() throws Throwable {
        return getHeader("User-Agent");
    }

    /**
     * 获取 Authorization 头
     */
    public String getAuthorization() throws Throwable {
        return getHeader("Authorization");
    }

    /**
     * 获取 Cookie 头
     */
    public String getCookie() throws Throwable {
        return getHeader("Cookie");
    }

    /**
     * 获取 Referer 头
     */
    public String getReferer() throws Throwable {
        return getHeader("Referer");
    }

    /**
     * 获取 Accept 头
     */
    public String getAccept() throws Throwable {
        return getHeader("Accept");
    }

    /**
     * 获取 Accept-Language 头
     */
    public String getAcceptLanguage() throws Throwable {
        return getHeader("Accept-Language");
    }

    /**
     * 获取 Accept-Encoding 头
     */
    public String getAcceptEncoding() throws Throwable {
        return getHeader("Accept-Encoding");
    }

    /**
     * 获取 Origin 头（用于 CORS）
     */
    public String getOrigin() throws Throwable {
        return getHeader("Origin");
    }

    /**
     * 获取请求的完整 URL（含参数）
     * @return 完整 URL 路径
     */
    public String getFullUrl() throws Throwable {
        String url = getUrl();
        String params = getUrlParams();
        if (params != null && !params.isEmpty()) {
            return url + "?" + params;
        }
        return url;
    }

    /**
     * 获取客户端 IP（需要从 MK_SOCK_INFO 获取，此方法仅用于提示）
     * @deprecated 客户端 IP 应从 MK_SOCK_INFO 获取
     */
    @Deprecated
    public String getClientIp() {
        return "Use MK_SOCK_INFO.peerIp() instead";
    }

    // ==================== 参数解析辅助方法 ====================

    /**
     * 将 URL 参数字符串解析为 Map
     * @return 参数键值对 Map
     */
    public java.util.Map<String, String> parseUrlParamsToMap() throws Throwable {
        java.util.Map<String, String> result = new java.util.HashMap<>();
        String params = getUrlParams();
        if (params == null || params.isEmpty()) {
            return result;
        }

        String[] pairs = params.split("&");
        for (String pair : pairs) {
            int idx = pair.indexOf('=');
            if (idx > 0) {
                String key = decodeUrl(pair.substring(0, idx));
                String value = idx < pair.length() - 1 ? decodeUrl(pair.substring(idx + 1)) : "";
                result.put(key, value);
            } else if (!pair.isEmpty()) {
                result.put(decodeUrl(pair), "");
            }
        }
        return result;
    }

    /**
     * 简单的 URL 解码
     */
    private static String decodeUrl(String str) {
        if (str == null) return null;
        try {
            return java.net.URLDecoder.decode(str, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            return str;
        }
    }

    /**
     * 解析请求体中的表单数据（application/x-www-form-urlencoded）
     * @return 表单键值对 Map
     */
    public java.util.Map<String, String> parseFormData() throws Throwable {
        java.util.Map<String, String> result = new java.util.HashMap<>();
        String contentType = getContentType();

        if (contentType != null && contentType.contains("application/x-www-form-urlencoded")) {
            String body = getContentString();
            if (body != null && !body.isEmpty()) {
                String[] pairs = body.split("&");
                for (String pair : pairs) {
                    int idx = pair.indexOf('=');
                    if (idx > 0) {
                        String key = decodeUrl(pair.substring(0, idx));
                        String value = idx < pair.length() - 1 ? decodeUrl(pair.substring(idx + 1)) : "";
                        result.put(key, value);
                    }
                }
            }
        }

        return result;
    }

    /**
     * 获取 Bearer Token（从 Authorization 头）
     * @return Bearer Token，如果没有则返回 null
     */
    public String getBearerToken() throws Throwable {
        String auth = getAuthorization();
        if (auth != null && auth.startsWith("Bearer ")) {
            return auth.substring(7);
        }
        return null;
    }

    /**
     * 获取 Basic Auth 的用户名和密码
     * @return 长度为 2 的数组，[0]=用户名, [1]=密码，解析失败返回 null
     */
    public String[] getBasicAuth() throws Throwable {
        String auth = getAuthorization();
        if (auth != null && auth.startsWith("Basic ")) {
            String base64 = auth.substring(6);
            try {
                String decoded = new String(java.util.Base64.getDecoder().decode(base64), "UTF-8");
                int idx = decoded.indexOf(':');
                if (idx > 0) {
                    return new String[]{decoded.substring(0, idx), decoded.substring(idx + 1)};
                }
            } catch (Exception e) {
                // 解析失败
            }
        }
        return null;
    }

    // ==================== 输出信息 ====================

    /**
     * 输出请求信息（用于调试）
     */
    public void dumpRequest() throws Throwable {
        System.out.println("=== HTTP Request ===");
        System.out.println("Method: " + getMethod());
        System.out.println("URL: " + getUrl());
        System.out.println("URL Params: " + getUrlParams());
        System.out.println("Full URL: " + getFullUrl());
        System.out.println("Tail: " + getTail());

        System.out.println("--- Headers ---");
//        forEachHeader((userData, key, val) -> {
//            System.out.println(key + ": " + val);
//        }, MemorySegment.NULL);

        String body = getContentString();
        if (body != null && !body.isEmpty()) {
            System.out.println("--- Body ---");
            System.out.println(body);
        }
        System.out.println("==================");
    }

    /**
     * 检查 invoker 是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}