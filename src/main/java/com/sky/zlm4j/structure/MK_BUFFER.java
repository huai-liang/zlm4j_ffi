package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKBufferFreeCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_BUFFER extends  Struct<MK_BUFFER> {
    private MK_BUFFER(long ptr) {
        super(ptr);
    }

    public static MK_BUFFER of(MemorySegment ptr) {
        return of(ptr, MK_BUFFER::new);
    }

    public static MK_BUFFER of(long ptr) {
        return of(ptr, MK_BUFFER::new);
    }

    /**
     * 创建buffer对象（会拷贝数据）
     * @param data 数据
     * @return buffer对象
     */
    public static MK_BUFFER fromString(String data)  {
        MemorySegment dataSegment = writeCString(SHARED_ARENA,data);
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_buffer_from_char.invokeExact(dataSegment, data.length(), MemorySegment.NULL, MemorySegment.NULL);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 创建buffer对象（零拷贝，带释放回调）
     * @param data 数据指针
     * @param len 数据长度
     * @param freeCb 释放回调
     * @param userData 用户数据
     */
    public static MK_BUFFER mk_buffer_from_char(MemorySegment data, long len, IMKBufferFreeCallBack freeCb, MemorySegment userData)  {
        MemorySegment result = null;
        try {
            result = (MemorySegment)mk_buffer_from_char.invokeExact(data, len, freeCb.toUpcall(SHARED_ARENA), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 增加引用
     */
    public MK_BUFFER mk_buffer_ref()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_buffer_ref.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 减少引用
     */
    public void mk_buffer_unref()  {
        try {
            mk_buffer_unref.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取数据指针
     */
    public MemorySegment mk_buffer_get_data()  {
        try {
            return (MemorySegment) mk_buffer_get_data.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取数据大小
     */
    public long mk_buffer_get_size()  {
        try {
            return (long) mk_buffer_get_size.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }


}
