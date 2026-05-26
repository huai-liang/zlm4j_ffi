package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

/**
 * Socket 信息对象
 * 对应 SockInfo 对象的 C 映射
 * 用于获取网络连接的相关信息（IP、端口等）
 */
public record MK_SOCK_INFO(MemorySegment segment) implements SegmentHolder {}

