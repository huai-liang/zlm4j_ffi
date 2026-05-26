package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

public record MK_FLV_RECORDER(MemorySegment segment) implements SegmentHolder {}