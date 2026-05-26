package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKMpegMuxerFrameCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * MPEG-PS/TS 打包器
 */
public record MK_MPEG_MUXER(MemorySegment segment) implements SegmentHolder {}

