package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;
/**
 * 录制信息对象
 * 对应 RecordInfo 对象的 C 映射（兼容旧版 mp4_info）
 * 用于描述录像文件的相关信息
 */
public record MK_RECORD_INFO(MemorySegment segment) implements SegmentHolder {}
