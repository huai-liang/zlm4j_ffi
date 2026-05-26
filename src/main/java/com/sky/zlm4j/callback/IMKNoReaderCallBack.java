package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_INFO;
import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 无人观看回调
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
@CallbackMeta(value = "NO_READER", returnType = void.class)
public interface IMKNoReaderCallBack  extends BaseCallBack {
    /**
     * 某个流无人消费时触发，目的为了实现无人观看时主动断开拉流等业务逻辑
     * @param sender 该MediaSource对象
     */

     void invoke(MemorySegment sender) ;

    static IMKNoReaderCallBack of(AdapterFunction adapter) {
        return ( sender) ->
                adapter.accept(new MK_MEDIA_SOURCE(sender));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_MEDIA_SOURCE sender) ;
    }


}
