package com.sky.zlm4j.callback;

import java.lang.foreign.MemorySegment;

/**
 * 收到http api请求广播(包括GET/POST)
 */
public interface IMKHttpRequestCallBack  {
    /**
     * 收到http api请求广播(包括GET/POST)
     * @param parser http请求内容对象
     * @param invoker 执行该invoker返回http回复
     * @param consumed 置1则说明我们要处理该事件
     * @param sender http客户端相关信息
     */
    public void invoke(MemorySegment parser, MemorySegment invoker, MemorySegment consumed, MemorySegment sender);
}
