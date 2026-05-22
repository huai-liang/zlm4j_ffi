package com.sky.zlm4j.structure;


import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.callback.IMKTcpClientCallBack;
import com.sky.zlm4j.core.ZLMediaKit;


import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_tcp_client_get_sock_info;

public final class MK_TCP_CLIENT extends  Struct<MK_TCP_CLIENT> {
    private MK_TCP_CLIENT(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_TCP_CLIENT of(MemorySegment ptr) {
        return of(ptr, MK_TCP_CLIENT::new);
    }
    @Override
    protected void freeNative() {

    }
}
