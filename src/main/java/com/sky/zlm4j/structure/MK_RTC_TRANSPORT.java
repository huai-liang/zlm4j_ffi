package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

/**
 * WebRTC 数据通道传输对象
 * 对应 WebRtcTransport 对象的 C 映射
 * 用于 WebRTC 数据通道的发送和接收
 */
public record MK_RTC_TRANSPORT(MemorySegment segment) implements SegmentHolder {}
