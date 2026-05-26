package com.sky.zlm4j.callback;
import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

/**
 * 寻找流回调
 */
@CallbackMeta(value = "SOURCE_FIND", returnType = void.class)
public interface IMKSourceFindCallBack extends BaseCallBack  {


     void invokeExact(MemorySegment user_data, MemorySegment ctx);

     static IMKSourceFindCallBack of(AdapterFunction adapter) {
          return ( user_data,ctx) ->
                  adapter.accept(user_data,new MK_MEDIA_SOURCE(ctx));
     }

     @FunctionalInterface
     interface AdapterFunction {
          void accept(MemorySegment user_data, MK_MEDIA_SOURCE ctx) ;
     }


}