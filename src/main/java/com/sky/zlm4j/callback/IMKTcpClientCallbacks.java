package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_BUFFER;
import com.sky.zlm4j.structure.MK_TCP_CLIENT;

public interface IMKTcpClientCallbacks extends BaseCallback{

    /**
     * 连接服务器成功或失败回调
     * @param client TCP客户端
     * @param code 0为连接成功，否则为失败原因
     * @param msg 连接失败错误提示
     */
    void onConnect(MK_TCP_CLIENT client, int code, String msg);

    /**
     * 与服务器断开回调
     * @param client TCP客户端
     * @param code 错误代码
     * @param msg 错误提示
     */
    void onDisconnect(MK_TCP_CLIENT client, int code, String msg);

    /**
     * 收到服务器数据回调
     * @param client TCP客户端
     * @param buffer 数据
     */
    void onData(MK_TCP_CLIENT client, MK_BUFFER buffer);

    /**
     * 定时器回调（每2秒）
     * @param client TCP客户端
     */
    void onManager(MK_TCP_CLIENT client);
}
