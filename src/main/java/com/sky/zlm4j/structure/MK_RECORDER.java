package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

/**
 * 录制器工具类
 * 用于 HLS/MP4 录制
 * 注意：FLV 录制请使用 MK_FLV_RECORDER
 */
public record MK_RECORDER(MemorySegment segment) implements SegmentHolder {}

