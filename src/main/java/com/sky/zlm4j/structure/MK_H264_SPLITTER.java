package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKH264SplitterFrameCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * H264/H265 分帧器
 * 用于从H264/H265码流中提取完整的一帧数据
 */
public class MK_H264_SPLITTER  extends  Struct<MK_H264_SPLITTER>{
    private MK_H264_SPLITTER(long ptr) {
        super(ptr);
    }

    public static MK_H264_SPLITTER of(MemorySegment ptr) {
        return of(ptr, MK_H264_SPLITTER::new);
    }

    public static MK_H264_SPLITTER of(long ptr) {
        return of(ptr, MK_H264_SPLITTER::new);
    }

    // ==================== 创建与销毁 ====================

    /**
     * 创建H264/H265分帧器
     * @param cb 分帧回调函数
     * @param userData 回调用户数据指针
     * @param isH265 是否是H265（true: H265, false: H264）
     * @return 分帧器对象
     */
    public static MK_H264_SPLITTER mk_h264_splitter_create(IMKH264SplitterFrameCallBack cb, MemorySegment userData, int isH265)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_h264_splitter_create.invokeExact(cbSegment, userData, isH265);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 创建H264/H265分帧器（带用户数据释放回调）
     * @param cb 分帧回调函数
     * @param userData 回调用户数据指针
     * @param userDataFree 用户数据释放回调
     * @param isH265 是否是H265
     * @return 分帧器对象
     */
    public static MK_H264_SPLITTER mk_h264_splitter_create2(IMKH264SplitterFrameCallBack cb, MemorySegment userData,
                                           IMKFreeUserDataCallBack  userDataFree, int isH265)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment segment = userData == null ? MemorySegment.NULL : userData;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_h264_splitter_create2.invokeExact(cbSegment, segment, freeSegment, isH265);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }





    /**
     * 删除H264/H265分帧器
     */
    public void mk_h264_splitter_release()  {
        try {
            mk_h264_splitter_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 数据输入 ====================

    /**
     * 输入数据并分帧
     * @param data H264/H265数据
     * @param size 数据长度
     */
    public void inputData(String data, int size)  {
        MemorySegment dataSegment = writeCString(SHARED_ARENA,data);
        try {
            mk_h264_splitter_input_data.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, size);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

//    /**
//     * 输入数据并分帧（字节数组）
//     * @param data 字节数组
//     */
//    public void inputData(byte[] data)  {
//        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
//        mk_h264_splitter_input_data.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, data.length);
//    }

    /**
     * 输入数据并分帧（MemorySegment）
     * @param data 数据指针
     * @param size 数据长度
     */
    public void inputData(MemorySegment data, int size)  {
        try {
            mk_h264_splitter_input_data.invokeExact(MemorySegment.ofAddress(ptr), data, size);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 流式输入 ====================

//    /**
//     * 流式输入数据（自动累积直到分帧完成）
//     * @param data 数据块
//     */
//    public void inputChunk(byte[] data)  {
//        inputData(data);
//    }
//
//    /**
//     * 流式输入数据（自动累积直到分帧完成）
//     * @param data 数据块
//     * @param offset 偏移量
//     * @param length 长度
//     */
//    public void inputChunk(byte[] data, int offset, int length)  {
//        byte[] chunk = new byte[length];
//        System.arraycopy(data, offset, chunk, 0, length);
//        inputData(chunk);
//    }

    // ==================== 便捷方法 ====================

    public boolean isValid() {
        return ptr != 0;
    }
}