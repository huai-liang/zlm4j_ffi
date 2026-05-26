package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

public record MK_AUTH_INVOKER(MemorySegment segment) implements SegmentHolder {}