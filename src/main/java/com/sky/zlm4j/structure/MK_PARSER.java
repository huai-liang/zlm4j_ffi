package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKParserHeaderCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP 请求解析器
 * 对应 Parser 对象的 C 映射
 * 用于解析 HTTP 请求，获取请求方法、URL、参数、头部等信息
 */
public class MK_PARSER extends  Struct<MK_PARSER>{
   private MK_PARSER(long ptr) {
        super(ptr);
    }

    public static MK_PARSER of(MemorySegment ptr) {
        return of(ptr, MK_PARSER::new);
    }

    public static MK_PARSER of(long ptr) {
        return of(ptr, MK_PARSER::new);
    }


    // ==================== 请求基本信息 ====================

    /**
     * 获取请求方法
     * @return 请求方法，例如 GET、POST、PUT、DELETE 等
     */
    public String mk_parser_get_method()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_parser_get_method.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取请求 URL（不包括 ? 后面的参数）
     * @return URL 路径
     */
    public String mk_parser_get_url()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_parser_get_url.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取 URL 参数部分（? 后面的字符串）
     * @return 参数字符串，例如 "key1=value1&key2=value2"
     */
    public String mk_parser_get_url_params()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_parser_get_url_params.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取协议尾部信息
     * @return 例如 HTTP/1.1
     */
    public String mk_parser_get_tail()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_parser_get_tail.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    // ==================== URL 参数获取 ====================

    /**
     * 获取 URL 参数中指定 key 的值
     * @param key 参数名
     * @return 参数值，不存在则返回 null
     */
    public String mk_parser_get_url_param(String key)  {
        MemorySegment keySegment = writeCString(SHARED_ARENA,key);
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_parser_get_url_param.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    // ==================== HTTP 头部获取 ====================

    /**
     * 获取指定 HTTP 头字段的值
     * @param key 头字段名，例如 "Content-Type", "Host" 等
     * @return 头字段值，不存在则返回 null
     */
    public String mk_parser_get_header(String key)  {
        MemorySegment keySegment =writeCString(SHARED_ARENA,key);
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_parser_get_header.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取所有 HTTP 头
     * @param callback 回调函数，遍历每个头字段
     * @param userData 用户数据指针
     */
    public void forEachHeader(IMKParserHeaderCallBack  callback, MemorySegment userData)  {
        MemorySegment cbSegment = callback != null ? callback.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        try {
            mk_parser_headers_for_each.invokeExact(MemorySegment.ofAddress(ptr), cbSegment, userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== HTTP Body 获取 ====================

    /**
     * 获取 HTTP Body 内容
     * @param length 返回 body 长度（通过数组传回）
     * @return body 内容的 MemorySegment
     */
    public MemorySegment getContent(long[] length)  {
        // 创建长度参数的 MemorySegment
        MemorySegment lengthSegment = MemorySegment.ofArray(new long[]{0});
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_parser_get_content.invokeExact(MemorySegment.ofAddress(ptr), lengthSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        if (length != null && length.length > 0) {
            length[0] = lengthSegment.get(ValueLayout.JAVA_LONG, 0);
        }
        return result;
    }

    /**
     * 获取 HTTP Body 字符串
     * @return Body 内容字符串
     */
    public String getContentString()  {
        long[] length = new long[1];
        MemorySegment content = getContent(length);
        if (content == null || length[0] == 0) {
            return null;
        }
        return readCString(content);
    }





    /**
     * 检查 invoker 是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}