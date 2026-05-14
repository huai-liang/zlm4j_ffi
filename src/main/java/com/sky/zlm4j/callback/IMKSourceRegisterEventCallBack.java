package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * 生成的MediaSource注册或注销事件
 */
public interface IMKSourceRegisterEventCallBack {
    /**
     * 生成的MediaSource注册或注销事件
     *
     * @param user_data 设置回调时的用户数据指针
     * @param sender    生成的MediaSource对象
     * @param regist    1为注册事件，0为注销事件
     */
    public void invoke(MemorySegment user_data, MemorySegment sender, int regist);
}