package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import  com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public final class MK_AUTH_INVOKER extends  Struct<MK_AUTH_INVOKER>{
    private MK_AUTH_INVOKER(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_AUTH_INVOKER of(MemorySegment ptr) {
        return of(ptr, MK_AUTH_INVOKER::new);
    }


    @Override
    protected void freeNative() {
        try {
            mk_auth_invoker_clone_release.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_auth_invoker_clone_release]: " + e.getMessage(), e);
        }
    }
    /**
     * 执行鉴权结果
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     */
    public  void mk_auth_invoker_do( String errMsg, Arena arena) {
        MemorySegment errMsgSegment =  writeCString(arena, errMsg) ;
        try {
            mk_auth_invoker_do.invokeExact(ptr, errMsgSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_auth_invoker_do]: " + e.getMessage(), e);
        }
    }

    /**
     * 克隆MK_AUTH_INVOKER对象
     * @return 克隆后的对象
     */
    public  MK_AUTH_INVOKER mk_auth_invoker_clone() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_auth_invoker_clone.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_auth_invoker_clone]: " + e.getMessage(), e);
        }
        return MK_AUTH_INVOKER.of(result);
    }

//    /**
//     * 销毁堆上的克隆对象
//     */
//    public  void mk_auth_invoker_clone_release() {
//        try {
//            mk_auth_invoker_clone_release.invokeExact(ptr);
//        } catch (Throwable e) {
//            throw new RuntimeException("[mk_auth_invoker_clone_release]: " + e.getMessage(), e);
//        }
//    }


}
