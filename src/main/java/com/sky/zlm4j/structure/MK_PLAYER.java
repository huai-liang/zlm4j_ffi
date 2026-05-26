package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;
/**
 * 负责管理播放器的生命周期和基本操作
 */
public record MK_PLAYER(MemorySegment segment) implements SegmentHolder {}

