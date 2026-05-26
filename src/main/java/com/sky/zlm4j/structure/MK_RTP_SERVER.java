package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

/**
 * GB28181 RTP 服务器
 * 用于接收 GB28181 的 RTP 推流
 */
public record MK_RTP_SERVER(MemorySegment segment) implements SegmentHolder {}
