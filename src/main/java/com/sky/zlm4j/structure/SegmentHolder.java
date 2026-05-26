package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

@FunctionalInterface
public interface SegmentHolder {
    MemorySegment segment();

    default MemorySegment getMemorySegment() {
        return segment();
    }
}