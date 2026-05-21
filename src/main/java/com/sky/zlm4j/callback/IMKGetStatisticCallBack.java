package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_FRAME;
import com.sky.zlm4j.structure.MK_INI;

import java.lang.foreign.MemorySegment;

/**
 * 获取内存数据统计
 *
 **/
@CallbackMeta(value = "GET_STATISTIC", returnType = void.class)
public interface IMKGetStatisticCallBack  {

     void invokeExact(MemorySegment user_data, MemorySegment ini);

     // 辅助方法：接收 MK_MEDIA_SOURCE 类型
     static IMKGetStatisticCallBack of(AdapterFunction adapter) {
          return (user_data, ini) -> adapter.accept(user_data, MK_INI.of(ini));
     }

     @FunctionalInterface
     interface AdapterFunction {
          void accept(MemorySegment user_data,  MK_INI ini) ;
     }

}
