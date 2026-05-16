package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * WebRTC 数据通道传输对象
 * 对应 WebRtcTransport 对象的 C 映射
 * 用于 WebRTC 数据通道的发送和接收
 */
public class MK_RTC_TRANSPORT {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    private MK_RTC_TRANSPORT(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_RTC_TRANSPORT of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_RTC_TRANSPORT(ptr.address());
    }

    public static MK_RTC_TRANSPORT of(long ptr) {
        return ptr == 0 ? null : new MK_RTC_TRANSPORT(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 数据通道发送 ====================

    /**
     * 发送 RTC 数据通道消息
     * @param streamId 流 ID
     * @param ppid 协议 ID (WebRTC Data Channel Protocol ID)
     *             - 50: 字符串/文本 (DataChannelProtocolString)
     *             - 51: 二进制数据 (DataChannelProtocolBinary)
     * @param msg 消息内容
     * @param len 消息长度
     */
    public void sendDataChannel(int streamId, int ppid, MemorySegment msg, long len) throws Throwable {
        mk_rtc_send_datachannel.invokeExact(MemorySegment.ofAddress(ptr), streamId, ppid, msg, len);
    }

    /**
     * 发送文本数据（UTF-8 字符串）
     * @param streamId 流 ID
     * @param text 文本内容
     */
    public void sendText(int streamId, String text) throws Throwable {
        MemorySegment textSegment = text != null ? SHARED_ARENA.allocateFrom(text) : MemorySegment.NULL;
        long len = text != null ? text.length() : 0;
        sendDataChannel(streamId, 50, textSegment, len);  // 50 = DataChannelProtocolString
    }

//    /**
//     * 发送二进制数据
//     * @param streamId 流 ID
//     * @param data 二进制数据
//     */
//    public void sendBinary(int streamId, byte[] data) throws Throwable {
//        if (data == null || data.length == 0) return;
//        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
//        sendDataChannel(streamId, 51, dataSegment, data.length);  // 51 = DataChannelProtocolBinary
//    }

    /**
     * 发送二进制数据（MemorySegment）
     * @param streamId 流 ID
     * @param data 数据指针
     * @param len 数据长度
     */
    public void sendBinary(int streamId, MemorySegment data, long len) throws Throwable {
        sendDataChannel(streamId, 51, data, len);
    }

    // ==================== 便捷方法 ====================

    /**
     * 发送 JSON 数据
     * @param streamId 流 ID
     * @param json JSON 字符串
     */
    public void sendJson(int streamId, String json) throws Throwable {
        sendText(streamId, json);
    }

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }

    // ==================== 静态常量 ====================

    /**
     * WebRTC Data Channel Protocol ID
     */
    public static class DataChannelProtocol {
        /** 字符串/文本协议 */
        public static final int STRING = 50;
        /** 二进制数据协议 */
        public static final int BINARY = 51;
    }
}