package com.sky.zlm4j.structure;
import java.lang.foreign.MemorySegment;
/**
 * 媒体信息对象
 * 对应 MediaInfo 对象的 C 映射
 * 用于描述媒体流的相关信息，包括协议、虚拟主机、应用名、流ID等
 */
public record MK_MEDIA_INFO(MemorySegment segment) implements SegmentHolder {}