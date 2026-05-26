package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;

import java.lang.foreign.MemorySegment;

/**
 * 生成的MediaSource注册或注销事件
 */
@CallbackMeta(value = "SOURCE_REGISTER_EVENT", returnType = void.class)
public interface IMKSourceRegisterEventCallBack {
    /**
     * 生成的MediaSource注册或注销事件
     *
     * @param user_data 设置回调时的用户数据指针
     * @param sender    生成的MediaSource对象
     * @param regist    1为注册事件，0为注销事件
     */
     void invokeExact(MemorySegment user_data, MemorySegment sender, int regist);

    static IMKSourceRegisterEventCallBack of(AdapterFunction adapter) {
        return ( user_data,sender,regist) ->
                adapter.accept(user_data,new MK_MEDIA_SOURCE(sender),regist);
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, MK_MEDIA_SOURCE sender, int regist) ;
    }


}