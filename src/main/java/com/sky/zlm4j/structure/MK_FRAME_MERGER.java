package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFrameMergerCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 帧合并器
 * 用于将多个帧合并成完整帧
 */
public record MK_FRAME_MERGER(MemorySegment segment) implements SegmentHolder {}