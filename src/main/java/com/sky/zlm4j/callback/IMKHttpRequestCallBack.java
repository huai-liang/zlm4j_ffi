package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_HTTP_RESPONSE_INVOKER;
import com.sky.zlm4j.structure.MK_PARSER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 收到http api请求广播(包括GET/POST)
 */
@CallbackMeta(value = "HTTP_REQUEST", returnType = void.class)
public interface IMKHttpRequestCallBack  {
    /**
     * 收到http api请求广播(包括GET/POST)
     * @param parser http请求内容对象
     * @param invoker 执行该invoker返回http回复
     * @param consumed 置1则说明我们要处理该事件
     * @param sender http客户端相关信息
     */
    void invoke(MemorySegment parser, MemorySegment invoker, MemorySegment consumed, MemorySegment sender);

    static IMKHttpRequestCallBack of(AdapterFunction adapter) {
        return (parser, invoker,consumed,sender) ->{
            int consumedValue = consumed.get(ValueLayout.JAVA_INT, 0);
            adapter.accept(new MK_PARSER(parser),new MK_HTTP_RESPONSE_INVOKER(invoker),consumedValue,new MK_SOCK_INFO(sender));
        };
    }

    @FunctionalInterface
    interface AdapterFunction {
        void accept(MK_PARSER parser, MK_HTTP_RESPONSE_INVOKER invoker, int consumed, MK_SOCK_INFO sender) ;
    }




}
