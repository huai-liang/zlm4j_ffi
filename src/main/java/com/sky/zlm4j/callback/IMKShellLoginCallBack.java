package com.sky.zlm4j.callback;


import java.lang.foreign.MemorySegment;

/**
 * shell登录鉴权
 *
 * @author lidaofu
 * @since 2023/11/23
 **/
public interface IMKShellLoginCallBack  {
    /**
     * shell登录鉴权
     */
    public void invoke(String user_name, String passwd, MemorySegment invoker, MemorySegment sender);
}
