package com.sky.zlm4j.callback;
import java.lang.foreign.MemorySegment;

/**
 * 寻找流回调
 */
public interface IMKSourceFindCallBack extends BaseCallback  {


     void invokeExact(MemorySegment user_data, MemorySegment ctx);
}