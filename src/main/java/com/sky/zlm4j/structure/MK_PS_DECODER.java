package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKPsDecoderFrameCallBack;
import com.sky.zlm4j.callback.IMKPsDecoderStreamCallBack;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * PS 流解析器
 * 用于解析 MPEG-PS (Program Stream) 格式的数据，提取出视频和音频帧
 * 需要编译时启用 ENABLE_RTPPROXY 选项
 */
public class MK_PS_DECODER {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_PS_DECODER(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_PS_DECODER of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_PS_DECODER(ptr.address());
    }

    public static MK_PS_DECODER of(long ptr) {
        return ptr == 0 ? null : new MK_PS_DECODER(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建与销毁 ====================

    /**
     * 创建 PS 解析器
     * @param scb Stream 回调（可选），当发现新的流时调用，可用于创建 track
     * @param dcb 数据回调（必填），当解析出帧数据时调用
     * @param userData 用户自定义数据指针
     * @return PS 解析器对象
     */
    public static MK_PS_DECODER create(IMKPsDecoderStreamCallBack scb,
                                       IMKPsDecoderFrameCallBack dcb,
                                       MemorySegment userData) throws Throwable {
        MemorySegment scbSegment = scb != null ? scb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment dcbSegment = dcb != null ? dcb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_ps_decoder_create.invokeExact(scbSegment, dcbSegment, userData);
        return of(result);
    }

    /**
     * 创建 PS 解析器（仅数据回调）
     * @param dcb 数据回调（必填）
     * @param userData 用户自定义数据指针
     * @return PS 解析器对象
     */
    public static MK_PS_DECODER create(IMKPsDecoderFrameCallBack dcb, MemorySegment userData) throws Throwable {
        return create(null, dcb, userData);
    }

    /**
     * 释放 PS 解析器
     */
    public void release() throws Throwable {
        mk_ps_decoder_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 数据输入 ====================

    /**
     * 输入 PS 数据
     * @param data PS 数据指针
     * @param bytes 数据长度
     */
    public void input(MemorySegment data, long bytes) throws Throwable {
        mk_ps_decoder_input.invokeExact(MemorySegment.ofAddress(ptr), data, bytes);
    }

    /**
     * 输入 PS 数据（字节数组）
     * @param data 字节数组
     */
//    public void input(byte[] data) throws Throwable {
//        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
//        input(dataSegment, data.length);
//    }

    /**
     * 输入 PS 数据（字符串）
     * @param data 字符串数据
     */
    public void input(String data) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        input(dataSegment, data.length());
    }

    /**
     * 输入 PS 数据分包输入（流式）
     * @param chunk 数据块
     * @param offset 偏移量
     * @param length 长度
     */
//    public void inputChunk(byte[] chunk, int offset, int length) throws Throwable {
//        byte[] data = new byte[length];
//        System.arraycopy(chunk, offset, data, 0, length);
//        input(data);
//    }

    // ==================== 便捷方法 ====================

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}