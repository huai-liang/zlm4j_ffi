package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 获取内存数据统计
 *
 **/
public interface IMKGetStatisticCallBack  {

     void invokeExact(MemorySegment user_data, MemorySegment ini);

}
