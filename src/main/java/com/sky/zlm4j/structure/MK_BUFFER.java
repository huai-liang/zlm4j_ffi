package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKBufferFreeCallBack;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import  com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
public final class MK_BUFFER extends  Struct<MK_BUFFER> {
    private MK_BUFFER(MemorySegment ptr) {
        super(ptr,null);
    }

    public static MK_BUFFER of(MemorySegment ptr) {
        return of(ptr, MK_BUFFER::new);
    }
    @Override
    protected void freeNative() {

    }
    /**
     * 创建buffer对象（从字符串）
     * @param data 数据
     * @return buffer对象
     */
    public  MK_BUFFER mk_buffer_from_char(String data, Arena arena) {
        MemorySegment dataSegment = writeCString(arena, data);
        MemorySegment result;
        try {
            result = (MemorySegment) mk_buffer_from_char.invokeExact(dataSegment, data.length(), MemorySegment.NULL, MemorySegment.NULL);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_from_char]: " + e.getMessage(), e);
        }
        return MK_BUFFER.of(result);
    }

    /**
     * 创建buffer对象（零拷贝，带释放回调）
     * @param data 数据指针
     * @param len 数据长度
     * @param freeCb 释放回调
     * @param userData 用户数据
     */
    public  MK_BUFFER mk_buffer_from_char_with_cb(MemorySegment data, long len, IMKBufferFreeCallBack freeCb, MemorySegment userData, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_buffer_from_char.invokeExact(data, len, freeCb.toUpcall(arena), userData);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_from_char_with_cb]: " + e.getMessage(), e);
        }
        return MK_BUFFER.of(result);
    }

    /**
     * 增加引用
     */
    public  MK_BUFFER mk_buffer_ref() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_buffer_ref.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_ref]: " + e.getMessage(), e);
        }
        return MK_BUFFER.of(result);
    }

    /**
     * 减少引用
     */
    public  void mk_buffer_unref() {
        try {
            mk_buffer_unref.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_unref]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取数据指针
     */
    public  MemorySegment mk_buffer_get_data() {
        try {
            return (MemorySegment) mk_buffer_get_data.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_get_data]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取数据大小
     */
    public  long mk_buffer_get_size() {
        try {
            return (long) mk_buffer_get_size.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_buffer_get_size]: " + e.getMessage(), e);
        }
    }

}
