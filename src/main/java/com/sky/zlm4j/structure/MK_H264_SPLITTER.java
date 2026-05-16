package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKH264SplitterFrameCallback;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * H264/H265 分帧器
 * 用于从H264/H265码流中提取完整的一帧数据
 */
public class MK_H264_SPLITTER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_H264_SPLITTER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_H264_SPLITTER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_H264_SPLITTER(ptr.address());
    }

    public static MK_H264_SPLITTER of(long ptr) {
        return ptr == 0 ? null : new MK_H264_SPLITTER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建与销毁 ====================

    /**
     * 创建H264/H265分帧器
     * @param cb 分帧回调函数
     * @param userData 回调用户数据指针
     * @param isH265 是否是H265（true: H265, false: H264）
     * @return 分帧器对象
     */
    public static MK_H264_SPLITTER create(IMKH264SplitterFrameCallback cb, MemorySegment userData, int isH265) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_h264_splitter_create.invokeExact(cbSegment, userData, isH265);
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
    public static MK_H264_SPLITTER create2(IMKH264SplitterFrameCallback cb, MemorySegment userData,
                                           IMKFreeUserDataCallBack  userDataFree, int isH265) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_h264_splitter_create2.invokeExact(cbSegment, userData, freeSegment, isH265);
        return of(result);
    }

    /**
     * 创建H264分帧器（便捷方法）
     */
    public static MK_H264_SPLITTER createH264(IMKH264SplitterFrameCallback cb, MemorySegment userData) throws Throwable {
        return create(cb, userData, 0);
    }

    /**
     * 创建H265分帧器（便捷方法）
     */
    public static MK_H264_SPLITTER createH265(IMKH264SplitterFrameCallback cb, MemorySegment userData) throws Throwable {
        return create(cb, userData, 1);
    }

    /**
     * 删除H264/H265分帧器
     */
    public void release() throws Throwable {
        mk_h264_splitter_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 数据输入 ====================

    /**
     * 输入数据并分帧
     * @param data H264/H265数据
     * @param size 数据长度
     */
    public void inputData(String data, int size) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        mk_h264_splitter_input_data.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, size);
    }

//    /**
//     * 输入数据并分帧（字节数组）
//     * @param data 字节数组
//     */
//    public void inputData(byte[] data) throws Throwable {
//        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
//        mk_h264_splitter_input_data.invokeExact(MemorySegment.ofAddress(ptr), dataSegment, data.length);
//    }

    /**
     * 输入数据并分帧（MemorySegment）
     * @param data 数据指针
     * @param size 数据长度
     */
    public void inputData(MemorySegment data, int size) throws Throwable {
        mk_h264_splitter_input_data.invokeExact(MemorySegment.ofAddress(ptr), data, size);
    }

    // ==================== 流式输入 ====================

//    /**
//     * 流式输入数据（自动累积直到分帧完成）
//     * @param data 数据块
//     */
//    public void inputChunk(byte[] data) throws Throwable {
//        inputData(data);
//    }
//
//    /**
//     * 流式输入数据（自动累积直到分帧完成）
//     * @param data 数据块
//     * @param offset 偏移量
//     * @param length 长度
//     */
//    public void inputChunk(byte[] data, int offset, int length) throws Throwable {
//        byte[] chunk = new byte[length];
//        System.arraycopy(data, offset, chunk, 0, length);
//        inputData(chunk);
//    }

    // ==================== 便捷方法 ====================

    public boolean isValid() {
        return ptr != 0;
    }
}