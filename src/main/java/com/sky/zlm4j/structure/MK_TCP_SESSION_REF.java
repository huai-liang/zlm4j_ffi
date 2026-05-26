package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;
/**
 * TCP会话强引用对象
 */
public record MK_TCP_SESSION_REF(MemorySegment segment) implements SegmentHolder {}

