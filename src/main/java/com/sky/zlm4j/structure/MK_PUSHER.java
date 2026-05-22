package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKPublishCallBack;
import com.sky.zlm4j.core.ZLMediaKit;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 推流器
 * 用于将本地媒体流推送到 RTMP/RTSP 服务器
 */
public final class MK_PUSHER extends  Struct<MK_PUSHER>{
    private MK_PUSHER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_PUSHER of(MemorySegment ptr) {
        return of(ptr, MK_PUSHER::new);
    }
    @Override
    protected void freeNative() {

    }
}