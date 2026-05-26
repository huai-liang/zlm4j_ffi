package com.sky.zlm4j.callback;

import com.sky.zlm4j.structure.MK_H264_SPLITTER;
import com.sky.zlm4j.structure.MK_HTTP_ACCESS_PATH_INVOKER;
import com.sky.zlm4j.structure.MK_PARSER;
import com.sky.zlm4j.structure.MK_SOCK_INFO;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;

/**
 * 在http文件服务器中,收到http访问文件或目录的广播,通过该事件控制访问http目录的权限
 */
@CallbackMeta(value = "HTTP_ACCESS", returnType = void.class)
public interface IMKHttpAccessCallBack  {
    /**
     * 在http文件服务器中,收到http访问文件或目录的广播,通过该事件控制访问http目录的权限
     * @param parser http请求内容对象
     * @param path 文件绝对路径
     * @param is_dir path是否为文件夹
     * @param invoker 执行invoker返回本次访问文件的结果
     * @param sender http客户端相关信息
     */
     void invoke(MemorySegment parser, MemorySegment path, int is_dir, MemorySegment invoker, MemorySegment sender);

     static IMKHttpAccessCallBack of(AdapterFunction adapter) {
        return (parser, path,is_dir,invoker,sender) ->
                adapter.accept(new MK_PARSER(parser),readCString(path),is_dir,new MK_HTTP_ACCESS_PATH_INVOKER(invoker),new MK_SOCK_INFO(sender));
     }
     @FunctionalInterface
     interface AdapterFunction {
        void accept(MK_PARSER parser, String path, int is_dir, MK_HTTP_ACCESS_PATH_INVOKER invoker, MK_SOCK_INFO sender) ;
     }




}