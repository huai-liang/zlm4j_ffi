package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_FRAME;
import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

/**
 * 请求头回调
 */
@CallbackMeta(value = "PARSER_HEADER", returnType = void.class)
public interface IMKParserHeaderCallBack  extends BaseCallBack{
    /**
     * 请求头回调
     */
     void invoke(MemorySegment user_data, MemorySegment frame);



    static IMKParserHeaderCallBack of(AdapterFunction adapter) {
        return ( user_data,frame) ->
                adapter.accept(user_data, new MK_FRAME(frame));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, MK_FRAME frame) ;
    }



}