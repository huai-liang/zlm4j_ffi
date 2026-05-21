package com.sky.zlm4j.core;

import com.sky.zlm4j.structure.MK_AUTH_INVOKER;
import com.sky.zlm4j.structure.MK_CONFIG;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.nio.charset.StandardCharsets;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.structure.MK_CONFIG.*;

public interface ZLMApi {

    /**
     * 初始化环境参数
     *  thread_num    线程数
     *  log_level     日志等级 0：TRACE 1：DEBUG 2：INFO 3：WARN 4：ERROR
     *  log_mask      日志输入 1：LOG_CONSOLE输出到控制台  2：LOG_FILE输入到文件 4：LOG_CALLBACK输出到回调函数
     *  log_file_path 文件日志保存路径,路径可以不存在(内部可以创建文件夹)，设置为NULL关闭日志输出至文件
     *  log_file_days 文件日志保存天数,设置为0关闭日志文件
     *  ini_is_path   配置文件是内容还是路径
     *  ini           配置文件内容或路径，可以为NULL,如果该文件不存在，那么将导出默认配置至该文件
     *  ssl_is_path   ssl证书是内容还是路径
     *  ssl           ssl证书内容或路径，可以为NULL
     *  ssl_pwd       证书密码，可以为NULL
     */
     static void mk_env_init(MK_CONFIG mk_config) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment config = arena.allocate(MK_CONFIG);
            // 设置整数字段
            config.setAtIndex(ValueLayout.JAVA_INT, THREAD_NUM_INDEX, mk_config.getThread_num());
            config.setAtIndex(ValueLayout.JAVA_INT, LOG_LEVEL_INDEX, mk_config.getLog_level());
            config.setAtIndex(ValueLayout.JAVA_INT, LOG_MASK_INDEX, mk_config.getLog_mask());
            config.setAtIndex(ValueLayout.JAVA_INT, LOG_FILE_DAYS_INDEX, mk_config.getLog_file_days());
            config.setAtIndex(ValueLayout.JAVA_INT, INI_IS_PATH_INDEX, mk_config.getIni_is_path());
            config.setAtIndex(ValueLayout.JAVA_INT, SSL_IS_PATH_INDEX, mk_config.getSsl_is_path());
            // 设置字符串字段
            setStringField(config, LOG_FILE_PATH_INDEX, mk_config.getLog_file_path(), arena);
            setStringField(config, INI_INDEX, mk_config.getIni(), arena);
            setStringField(config, SSL_INDEX, mk_config.getSsl(), arena);
            setStringField(config, SSL_PWD_INDEX, mk_config.getSsl_pwd(), arena);
            mk_env_init.invokeExact(config);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_env_init]:", e);
        }
    }

    /**
     * 初始化 ZLMediaKit 环境（使用参数直接传递方式）
     */
    static  void mk_env_init2(int threadNum, int logLevel, int logMask,
                                    String logFilePath, int logFileDays,
                                    int iniIsPath, String ini,
                                    int sslIsPath, String ssl, String sslPwd) {
        try (Arena arena = Arena.ofConfined()) {
            mk_env_init2.invokeExact(
                    threadNum, logLevel, logMask,
                    writeCString(arena, logFilePath),
                    logFileDays,
                    iniIsPath,
                    writeCString(arena, ini),
                    sslIsPath,
                    writeCString(arena, ssl),
                    writeCString(arena, sslPwd)
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_env_init2]: " + e.getMessage(), e);
        }
    }
    /**
     * 获取本程序可执行文件路径
     *
     * @return 文件路径，使用完后需要自己mk_free
     */
    static MemorySegment mk_util_get_exe_path()  {
        try {
            return (MemorySegment)mk_util_get_exe_path.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException("[mk_util_get_exe_path]:"+e);
        }
    }

    /**
     * 克隆MK_AUTH_INVOKER对象
     * 通过克隆对象为堆对象，可以实现跨线程异步执行
     * 如果是同步执行，则没必要克隆对象
     * @return 克隆后的对象
     */
    static MK_AUTH_INVOKER mk_auth_invoker_clone(MK_AUTH_INVOKER ctx) {
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_auth_invoker_clone.invokeExact(ctx.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return MK_AUTH_INVOKER.of(result);
    }
    /**
     * 执行鉴权结果
     * @param errMsg 为空或null则代表鉴权成功，否则为错误提示
     */
    static void mk_auth_invoker_do(MK_AUTH_INVOKER ctx, String errMsg)  {
        try(Arena arena = Arena.ofConfined()) {
            MemorySegment errMsgSegment = errMsg != null ? arena.allocateFrom(errMsg) : MemorySegment.NULL;
            mk_auth_invoker_do.invokeExact(ctx.getPointer(), errMsgSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
