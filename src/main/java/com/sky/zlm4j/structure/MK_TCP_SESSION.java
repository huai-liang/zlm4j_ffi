package com.sky.zlm4j.structure;


import java.lang.foreign.MemorySegment;

public record MK_TCP_SESSION(MemorySegment segment) implements SegmentHolder {}

