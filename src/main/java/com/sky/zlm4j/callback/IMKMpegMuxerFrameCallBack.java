package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_MPEG_MUXER;
import com.sky.zlm4j.structure.MK_PARSER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

/**
 * 打包器输出回调函数
 */
@CallbackMeta(value = "MPEG_MUXER_FRAME", returnType = void.class)
public interface IMKMpegMuxerFrameCallBack  extends BaseCallBack {
    /**
     * mpeg-ps/ts 打包器输出回调函数
     *
     * @param user_data 设置回调时的用户数据指针
     * @param muxer     对象
     * @param frame     帧数据
     * @param size      帧数据长度
     * @param timestamp 时间戳
     * @param key_pos   是否关键帧
     */
     void invoke(MemorySegment user_data, MemorySegment muxer, MemorySegment frame, long size, long timestamp, int key_pos);


    static IMKMpegMuxerFrameCallBack of(AdapterFunction adapter) {
        return (user_data, muxer,frame,size,timestamp,key_pos) ->
                adapter.accept(user_data,new MK_MPEG_MUXER(muxer),frame,size,timestamp,key_pos);
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MemorySegment user_data, MK_MPEG_MUXER muxer, MemorySegment frame, long size, long timestamp, int key_pos) ;
    }





}