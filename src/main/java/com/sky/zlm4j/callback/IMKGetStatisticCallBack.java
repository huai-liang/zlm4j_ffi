package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 获取内存数据统计
 *
 * @author lidaofu
 * @since 2024/5/20
 **/
public interface IMKGetStatisticCallBack  {


    public void invoke(MemorySegment user_data, MemorySegment ini);

}
