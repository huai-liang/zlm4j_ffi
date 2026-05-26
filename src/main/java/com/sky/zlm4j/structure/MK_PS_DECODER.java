package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

/**
 * PS 流解析器
 * 用于解析 MPEG-PS (Program Stream) 格式的数据，提取出视频和音频帧
 * 需要编译时启用 ENABLE_RTPPROXY 选项
 */
public record MK_PS_DECODER(MemorySegment segment) implements SegmentHolder {}
