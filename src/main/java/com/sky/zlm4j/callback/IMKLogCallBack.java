package com.sky.zlm4j.callback;


import com.sky.zlm4j.structure.MK_PARSER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 日志输出广播
 */
@CallbackMeta(value = "LOG", returnType = void.class)
public interface IMKLogCallBack  {
    /**
     * 日志输出广播
     *
     * @param level    日志级别
     * @param file     源文件名
     * @param line     源文件行
     * @param function 源文件函数名
     * @param message  日志内容
     */
    void invoke(int level, MemorySegment file, int line, MemorySegment function, MemorySegment message);

    static IMKLogCallBack of(AdapterFunction adapter) {
        return (level, file,line,function,message) ->
                adapter.accept(level,readCString(file),line,readCString(function),readCString(message));
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(int level, String file, int line, String function, String message) ;
    }


}