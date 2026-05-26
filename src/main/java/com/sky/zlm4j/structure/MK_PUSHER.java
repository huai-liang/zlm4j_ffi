package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;
/**
 * 推流器
 * 用于将本地媒体流推送到 RTMP/RTSP 服务器
 */
public record MK_PUSHER(MemorySegment segment) implements SegmentHolder {}
