package com.sky.zlm4j.structure;



import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * HTTP Body 对象
 * 用于表示 HTTP 请求或响应的消息体
 */
public record MK_HTTP_BODY(MemorySegment segment) implements SegmentHolder {}
