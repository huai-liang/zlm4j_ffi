package com.sky.zlm4j.structure;



import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP Body 对象
 * 用于表示 HTTP 请求或响应的消息体
 */
public class MK_HTTP_BODY {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_HTTP_BODY(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_HTTP_BODY of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_HTTP_BODY(ptr.address());
    }

    public static MK_HTTP_BODY of(long ptr) {
        return ptr == 0 ? null : new MK_HTTP_BODY(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建 HttpBody ====================

    /**
     * 从字符串创建 HttpBody（自动拷贝数据）
     * @param str 字符串内容
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY fromString(String str) throws Throwable {
        MemorySegment strSegment = str != null ? SHARED_ARENA.allocateFrom(str) : MemorySegment.NULL;
        long len = str != null ? str.length() : 0;
        MemorySegment result = (MemorySegment) mk_http_body_from_string.invokeExact(strSegment, len);
        return of(result);
    }

    /**
     * 从字符串创建 HttpBody（指定长度）
     * @param str 字符串内容
     * @param len 字符串长度（为0时使用strlen）
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY fromString(String str, long len) throws Throwable {
        MemorySegment strSegment = str != null ? SHARED_ARENA.allocateFrom(str) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_http_body_from_string.invokeExact(strSegment, len);
        return of(result);
    }

    /**
     * 从 Buffer 创建 HttpBody
     * @param buffer MK_BUFFER 对象
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY fromBuffer(MK_BUFFER buffer) throws Throwable {
        MemorySegment result = (MemorySegment) mk_http_body_from_buffer.invokeExact(buffer.getPointer());
        return of(result);
    }

    /**
     * 从文件创建 HttpBody
     * @param filePath 文件完整路径
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY fromFile(String filePath) throws Throwable {
        MemorySegment filePathSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_http_body_from_file.invokeExact(filePathSegment);
        return of(result);
    }

    /**
     * 从 Multipart Form 创建 HttpBody
     * @param keyVal 参数 key-value 数组，以 NULL 结尾，例如: {"name", "value", "age", "18", NULL}
     * @param filePath 文件完整路径
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY fromMultiForm(String[] keyVal, String filePath) throws Throwable {
        // 构建 C 风格的字符串数组（以 NULL 结尾）
        MemorySegment keyValSegment = buildStringArray(keyVal, SHARED_ARENA);
        MemorySegment filePathSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_http_body_from_multi_form.invokeExact(keyValSegment, filePathSegment);
        return of(result);
    }

    /**
     * 从简单键值对创建 Multipart Form
     * @param params 参数键值对
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY fromFormData(java.util.Map<String, String> params) throws Throwable {
        // 构建 key-value 数组
        String[] keyVal = new String[params.size() * 2 + 1];
        int i = 0;
        for (java.util.Map.Entry<String, String> entry : params.entrySet()) {
            keyVal[i++] = entry.getKey();
            keyVal[i++] = entry.getValue();
        }
        keyVal[i] = null; // NULL 结尾
        return fromMultiForm(keyVal, null);
    }

    /**
     * 从文件上传创建 Multipart Form
     * @param params 普通参数
     * @param filePath 文件路径
     * @return HttpBody 对象
     */
    public static MK_HTTP_BODY fromFileUpload(java.util.Map<String, String> params, String filePath) throws Throwable {
        String[] keyVal = new String[params.size() * 2 + 1];
        int i = 0;
        for (java.util.Map.Entry<String, String> entry : params.entrySet()) {
            keyVal[i++] = entry.getKey();
            keyVal[i++] = entry.getValue();
        }
        keyVal[i] = null;
        return fromMultiForm(keyVal, filePath);
    }

    // ==================== 销毁 ====================

    /**
     * 销毁 HttpBody 对象
     */
    public void release() throws Throwable {
        mk_http_body_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 便捷方法 ====================

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }

    // ==================== 辅助方法 ====================

    /**
     * 构建 C 风格的字符串数组
     * @param strings 字符串数组（必须以 null 结尾）
     * @param arena 内存分配器
     * @return MemorySegment 指针数组
     */
    private static MemorySegment buildStringArray(String[] strings, Arena arena) {
        if (strings == null || strings.length == 0) {
            return MemorySegment.NULL;
        }

        // 分配指针数组（每个指针8字节）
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
}
