package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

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
    public String mk_media_info_get_params()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_info_get_params.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取协议类型
     * @return 协议名称，例如 "rtsp", "rtmp", "http", "hls"
     */
    public String mk_media_info_get_schema()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_info_get_schema.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取虚拟主机名
     * @return 虚拟主机名，一般为 __defaultVhost__
     */
    public String mk_media_info_get_vhost()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_info_get_vhost.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取应用名
     * @return 应用名，例如 "live"
     */
    public String mk_media_info_get_app()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_info_get_app.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取流ID
     * @return 流ID，例如 "camera"
     */
    public String mk_media_info_get_stream()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_info_get_stream.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取主机名/域名
     * @return 主机名
     */
    public String mk_media_info_get_host()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_info_get_host.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取端口号
     * @return 端口号
     */
    public short mk_media_info_get_port()  {
        try {
            return (short) mk_media_info_get_port.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 便捷方法 ====================

    /**
     * 获取完整的媒体标识符 (schema://vhost/app/stream)
     * @return 完整标识符
     */
    public String getFullIdentifier()  {
        String schema = mk_media_info_get_schema();
        String vhost = mk_media_info_get_vhost();
        String app = mk_media_info_get_app();
        String stream = mk_media_info_get_stream();

        return schema + "://" + vhost + "/" + app + "/" + stream;
    }

    /**
     * 获取带参数的完整媒体标识符
     * @return 带参数的完整标识符
     */
    public String getFullIdentifierWithParams()  {
        String fullId = getFullIdentifier();
        String params = mk_media_info_get_params();
        if (params != null && !params.isEmpty()) {
            return fullId + params;
        }
        return fullId;
    }

    /**
     * 获取 URL 路径格式
     * @return /app/stream 格式
     */
    public String getUrlPath()  {
        String app = mk_media_info_get_app();
        String stream = mk_media_info_get_stream();
        return "/" + app + "/" + stream;
    }

    /**
     * 检查是否为 RTSP 协议
     */
    public boolean isRtsp()  {
        String schema = mk_media_info_get_stream();
        return "rtsp".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为 RTMP 协议
     */
    public boolean isRtmp()  {
        String schema = mk_media_info_get_stream();
        return "rtmp".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为 HTTP 协议
     */
    public boolean isHttp()  {
        String schema = mk_media_info_get_stream();
        return "http".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为 HLS 协议
     */
    public boolean isHls()  {
        String schema = mk_media_info_get_stream();
        return "hls".equalsIgnoreCase(schema);
    }

    /**
     * 检查是否为默认虚拟主机
     */
    public boolean isDefaultVhost()  {
        String vhost = mk_media_info_get_vhost();
        return "__defaultVhost__".equals(vhost);
    }

    /**
     * 获取 URL 参数中的指定值
     * @param key 参数名
     * @return 参数值，不存在返回 null
     */
    public String getParamValue(String key)  {
        String params = mk_media_info_get_params();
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
    public java.util.Map<String, String> getAllParams()  {
        java.util.Map<String, String> result = new java.util.HashMap<>();
        String params = mk_media_info_get_params();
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
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }


}