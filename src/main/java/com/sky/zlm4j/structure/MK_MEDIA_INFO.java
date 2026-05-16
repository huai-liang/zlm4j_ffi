package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 媒体信息对象
 * 对应 MediaInfo 对象的 C 映射
 * 用于描述媒体流的相关信息，包括协议、虚拟主机、应用名、流ID等
 */
public class MK_MEDIA_INFO {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_MEDIA_INFO(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_MEDIA_INFO of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_MEDIA_INFO(ptr.address());
    }

    public static MK_MEDIA_INFO of(long ptr) {
        return ptr == 0 ? null : new MK_MEDIA_INFO(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 基本信息获取 ====================

    /**
     * 获取参数字符串
     * @return 参数串，例如 "?token=xxx&sign=yyy"
     */
    public String getParams() throws Throwable {
        MemorySegment result = (MemorySegment) mk_media_info_get_params.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取协议类型
     * @return 协议名称，例如 "rtsp", "rtmp", "http", "hls"
     */
    public String getSchema() throws Throwable {
        MemorySegment result = (MemorySegment) mk_media_info_get_schema.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取虚拟主机名
     * @return 虚拟主机名，一般为 __defaultVhost__
     */
    public String getVhost() throws Throwable {
        MemorySegment result = (MemorySegment) mk_media_info_get_vhost.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取应用名
     * @return 应用名，例如 "live"
     */
    public String getApp() throws Throwable {
        MemorySegment result = (MemorySegment) mk_media_info_get_app.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取流ID
     * @return 流ID，例如 "camera"
     */
    public String getStream() throws Throwable {
        MemorySegment result = (MemorySegment) mk_media_info_get_stream.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取主机名/域名
     * @return 主机名
     */
    public String getHost() throws Throwable {
        MemorySegment result = (MemorySegment) mk_media_info_get_host.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取端口号
     * @return 端口号
     */
    public short getPort() throws Throwable {
        return (short) mk_media_info_get_port.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 便捷方法 ====================

    /**
     * 获取完整的媒体标识符 (schema://vhost/app/stream)
     * @return 完整标识符
     */
    public String getFullIdentifier() throws Throwable {
        String schema = getSchema();
        String vhost = getVhost();
        String app = getApp();
        String stream = getStream();

        return schema + "://" + vhost + "/" + app + "/" + stream;
    }

    /**
     * 获取带参数的完整媒体标识符
     * @return 带参数的完整标识符
     */
    public String getFullIdentifierWithParams() throws Throwable {
        String fullId = getFullIdentifier();
        String params = getParams();
        if (params != null && !params.isEmpty()) {
            return fullId + params;
        }
        return fullId;
    }

    /**
     * 获取 URL 路径格式
     * @return /app/stream 格式
     */
    public String getUrlPath() throws Throwable {
        String app = getApp();
        String stream = getStream();
        return "/" + app + "/" + stream;
    }

    /**
     * 检查是否为 RTSP 协议
     */
    public boolean isRtsp() throws Throwable {
        String schema = getSchema();
        return "rtsp".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为 RTMP 协议
     */
    public boolean isRtmp() throws Throwable {
        String schema = getSchema();
        return "rtmp".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为 HTTP 协议
     */
    public boolean isHttp() throws Throwable {
        String schema = getSchema();
        return "http".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为 HLS 协议
     */
    public boolean isHls() throws Throwable {
        String schema = getSchema();
        return "hls".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为默认虚拟主机
     */
    public boolean isDefaultVhost() throws Throwable {
        String vhost = getVhost();
        return "__defaultVhost__".equals(vhost);
    }

    /**
     * 获取 URL 参数中的指定值
     * @param key 参数名
     * @return 参数值，不存在返回 null
     */
    public String getParamValue(String key) throws Throwable {
        String params = getParams();
        if (params == null || params.isEmpty()) {
            return null;
        }

        // 去掉开头的 ? 如果有
        if (params.startsWith("?")) {
            params = params.substring(1);
        }

        String[] pairs = params.split("&");
        for (String pair : pairs) {
            int idx = pair.indexOf('=');
            if (idx > 0) {
                if (pair.substring(0, idx).equals(key)) {
                    return decodeUrl(pair.substring(idx + 1));
                }
            } else if (pair.equals(key)) {
                return "";
            }
        }
        return null;
    }

    /**
     * 获取所有 URL 参数
     * @return 参数键值对 Map
     */
    public java.util.Map<String, String> getAllParams() throws Throwable {
        java.util.Map<String, String> result = new java.util.HashMap<>();
        String params = getParams();
        if (params == null || params.isEmpty()) {
            return result;
        }

        // 去掉开头的 ? 如果有
        if (params.startsWith("?")) {
            params = params.substring(1);
        }

        String[] pairs = params.split("&");
        for (String pair : pairs) {
            int idx = pair.indexOf('=');
            if (idx > 0) {
                String key = decodeUrl(pair.substring(0, idx));
                String value = decodeUrl(pair.substring(idx + 1));
                result.put(key, value);
            } else if (!pair.isEmpty()) {
                result.put(decodeUrl(pair), "");
            }
        }
        return result;
    }

    /**
     * URL 解码辅助方法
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
     * 输出媒体信息（用于调试）
     */
    public void dumpInfo() throws Throwable {
        System.out.println("=== Media Info ===");
        System.out.println("Schema: " + getSchema());
        System.out.println("Vhost: " + getVhost());
        System.out.println("App: " + getApp());
        System.out.println("Stream: " + getStream());
        System.out.println("Host: " + getHost());
        System.out.println("Port: " + getPort());
        System.out.println("Params: " + getParams());
        System.out.println("Full Identifier: " + getFullIdentifier());
        System.out.println("Full Identifier (with params): " + getFullIdentifierWithParams());
        System.out.println("URL Path: " + getUrlPath());
        System.out.println("=================");
    }

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }

    // ==================== 静态工厂方法 ====================

    /**
     * 创建 MediaInfo 对象（通过参数）
     * 注意：此方法需要调用底层 native 函数创建，但 ZLMediaKit API 中没有提供直接创建的函数
     * MediaInfo 对象通常由事件回调提供，不需要手动创建
     * 如果需要手动构建，建议使用 Builder 模式
     */
    public static class Builder {
        private String schema = "rtmp";
        private String vhost = "__defaultVhost__";
        private String app = "live";
        private String stream = "";
        private String host = "";
        private short port = 0;
        private String params = "";

        public Builder schema(String schema) {
            this.schema = schema;
            return this;
        }

        public Builder vhost(String vhost) {
            this.vhost = vhost;
            return this;
        }

        public Builder app(String app) {
            this.app = app;
            return this;
        }

        public Builder stream(String stream) {
            this.stream = stream;
            return this;
        }

        public Builder host(String host) {
            this.host = host;
            return this;
        }

        public Builder port(short port) {
            this.port = port;
            return this;
        }

        public Builder params(String params) {
            this.params = params;
            return this;
        }

        public Builder addParam(String key, String value) {
            if (params == null || params.isEmpty()) {
                params = "?" + key + "=" + encodeUrl(value);
            } else {
                params += "&" + key + "=" + encodeUrl(value);
            }
            return this;
        }

        private static String encodeUrl(String str) {
            if (str == null) return "";
            try {
                return java.net.URLEncoder.encode(str, "UTF-8");
            } catch (java.io.UnsupportedEncodingException e) {
                return str;
            }
        }

        /**
         * 注意：此方法需要底层 API 支持创建 MediaInfo 对象
         * 目前 ZLMediaKit C API 没有提供创建函数，此方法仅供示意
         */
        public MK_MEDIA_INFO build() {
            // 由于没有底层创建函数，这里返回 null
            // 实际使用时，MediaInfo 对象由 ZLMediaKit 回调提供
            throw new UnsupportedOperationException("MK_MEDIA_INFO cannot be created manually, it is provided by callbacks only");
        }
    }
}