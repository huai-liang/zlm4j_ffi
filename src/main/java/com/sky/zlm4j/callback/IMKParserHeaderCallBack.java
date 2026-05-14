package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 请求头回调
 */
public interface IMKParserHeaderCallBack  {
    /**
     * 请求头回调
     */
    public void invoke(MemorySegment user_data, MemorySegment frame);
}