package com.sky.zlm4j.callback.adapter;
import com.sky.zlm4j.callback.IMKStreamChangeCallBack;
import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;
import java.lang.foreign.MemorySegment;
/**
 * 流变化回调适配器
 * 用户继承这个类，只需实现 onStreamChange 方法
 */
public abstract class AdapterStreamChangeCallback implements IMKStreamChangeCallBack {

    @Override
    public void invokeExact(int regist, MemorySegment sender) throws Throwable {
        adapter(regist, MK_MEDIA_SOURCE.of(sender));
    }


    /**
     * 用户实现这个方法处理业务逻辑
     */
    public abstract void adapter(int regist, MK_MEDIA_SOURCE sender) throws Throwable;
}
