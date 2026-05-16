package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKBufferFreeCallback;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_BUFFER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_BUFFER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_BUFFER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_BUFFER(ptr.address());
    }

    public static MK_BUFFER of(long ptr) {
        return ptr == 0 ? null : new MK_BUFFER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    /**
     * 创建buffer对象（会拷贝数据）
     * @param data 数据
     * @return buffer对象
     */
    public static MK_BUFFER fromString(String data) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        MemorySegment result = (MemorySegment) mk_buffer_from_char.invokeExact(dataSegment, data.length(), MemorySegment.NULL, MemorySegment.NULL);
        return of(result);
    }

    /**
     * 创建buffer对象（零拷贝，带释放回调）
     * @param data 数据指针
     * @param len 数据长度
     * @param freeCb 释放回调
     * @param userData 用户数据
     */
    public static MK_BUFFER fromPointer(MemorySegment data, long len, IMKBufferFreeCallback freeCb, MemorySegment userData) throws Throwable {
        MemorySegment result = (MemorySegment) mk_buffer_from_char.invokeExact(data, len, freeCb.toUpcall(SHARED_ARENA), userData);
        return of(result);
    }

    /**
     * 增加引用
     */
    public MK_BUFFER ref() throws Throwable {
        MemorySegment result = (MemorySegment) mk_buffer_ref.invokeExact(MemorySegment.ofAddress(ptr));
        return of(result);
    }

    /**
     * 减少引用
     */
    public void unref() throws Throwable {
        mk_buffer_unref.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取数据指针
     */
    public MemorySegment getData() throws Throwable {
        return (MemorySegment) mk_buffer_get_data.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取数据大小
     */
    public long getSize() throws Throwable {
        return (long) mk_buffer_get_size.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取数据字符串
     */
    public String getDataString() throws Throwable {
        MemorySegment data = getData();
        long size = getSize();
        if (data == null || size == 0) return null;
        return data.getString(0);
    }
}
