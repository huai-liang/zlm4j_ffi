package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

public record MK_THREAD_POOL(MemorySegment segment) implements SegmentHolder {}

