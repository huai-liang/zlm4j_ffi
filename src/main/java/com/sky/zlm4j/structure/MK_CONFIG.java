package com.sky.zlm4j.structure;
import java.lang.foreign.*;
import java.nio.charset.StandardCharsets;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.mk_env_init;
import static com.sky.zlm4j.core.ZLMediaKit.mk_env_init2;


/**
 * ZLMediaKit 初始化配置结构体
 * 对应 C 结构体: mk_config
 */
public class MK_CONFIG  {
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
    // 定义结构体布局
    public static final StructLayout MK_CONFIG_LAYOUT = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withName("thread_num"),           // int thread_num  
            ValueLayout.JAVA_INT.withName("log_level"),            // int log_level
            ValueLayout.JAVA_INT.withName("log_mask"),             // int log_mask
            ValueLayout.JAVA_INT.withName("log_file_days"),        // int log_file_days
            ValueLayout.JAVA_INT.withName("ini_is_path"),          // int ini_is_path
            ValueLayout.JAVA_INT.withName("ssl_is_path"),          // int ssl_is_path
            ValueLayout.ADDRESS.withName("log_file_path"),         // const char *log_file_path
            ValueLayout.ADDRESS.withName("ini"),                   // const char *ini
            ValueLayout.ADDRESS.withName("ssl"),                   // const char *ssl
            ValueLayout.ADDRESS.withName("ssl_pwd")                // const char *ssl_pwd
    );

    // 获取各字段的偏移量（用于访问）
    public static final long THREAD_NUM_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("thread_num"));
    public static final long LOG_LEVEL_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("log_level"));
    public static final long LOG_MASK_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("log_mask"));
    public static final long LOG_FILE_PATH_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("log_file_path"));
    public static final long LOG_FILE_DAYS_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("log_file_days"));
    public static final long INI_IS_PATH_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("ini_is_path"));
    public static final long INI_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("ini"));
    public static final long SSL_IS_PATH_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("ssl_is_path"));
    public static final long SSL_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("ssl"));
    public static final long SSL_PWD_OFFSET = MK_CONFIG_LAYOUT.byteOffset(MemoryLayout.PathElement.groupElement("ssl_pwd"));
    
    public static void mk_env_init( int thread_num, int log_level, int log_mask, String log_file_path, int log_file_days, int ini_is_path, String ini, int ssl_is_path, String ssl, String ssl_pwd) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment configSegment = arena.allocate(MK_CONFIG_LAYOUT);
            configSegment.setAtIndex(ValueLayout.JAVA_INT, THREAD_NUM_OFFSET / 4, thread_num);
            configSegment.setAtIndex(ValueLayout.JAVA_INT, LOG_LEVEL_OFFSET / 4, log_level);
            configSegment.setAtIndex(ValueLayout.JAVA_INT, LOG_MASK_OFFSET / 4, log_mask);
            configSegment.setAtIndex(ValueLayout.JAVA_INT, LOG_FILE_DAYS_OFFSET / 4, log_file_days);
            configSegment.setAtIndex(ValueLayout.JAVA_INT, INI_IS_PATH_OFFSET / 4, ini_is_path);
            configSegment.setAtIndex(ValueLayout.JAVA_INT, SSL_IS_PATH_OFFSET / 4, ssl_is_path);
            // 设置字符串字段（需要分配C字符串）
            if (log_file_path != null) {
                MemorySegment logPathStr = arena.allocateFrom(log_file_path, StandardCharsets.UTF_8);
                configSegment.setAtIndex(ValueLayout.ADDRESS,LOG_FILE_PATH_OFFSET / 8, logPathStr);
            } else {
                configSegment.setAtIndex(ValueLayout.ADDRESS,LOG_FILE_PATH_OFFSET / 8, MemorySegment.NULL);
            }

            if (ini != null) {
                MemorySegment iniStr = arena.allocateFrom(ini, StandardCharsets.UTF_8);
                configSegment.setAtIndex(ValueLayout.ADDRESS,INI_OFFSET / 8, iniStr);
            } else {
                configSegment.setAtIndex(ValueLayout.ADDRESS,INI_OFFSET / 8, MemorySegment.NULL);
            }

            if (ssl != null) {
                MemorySegment sslStr = arena.allocateFrom(ssl, StandardCharsets.UTF_8);
                configSegment.setAtIndex(ValueLayout.ADDRESS,SSL_OFFSET / 8, sslStr);
            } else {
                configSegment.setAtIndex(ValueLayout.ADDRESS,SSL_OFFSET / 8, MemorySegment.NULL);
            }
            if (ssl_pwd != null) {
                MemorySegment sslPwdStr = arena.allocateFrom(ssl_pwd, StandardCharsets.UTF_8);
                configSegment.setAtIndex(ValueLayout.ADDRESS,SSL_PWD_OFFSET / 8, sslPwdStr);
            } else {
                configSegment.setAtIndex(ValueLayout.ADDRESS,SSL_PWD_OFFSET / 8, MemorySegment.NULL);
            }
            mk_env_init.invokeExact(configSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }


    public  static void  mk_env_init2(int thread_num, int log_level, int log_mask, String log_file_path, int log_file_days, int ini_is_path, String ini, int ssl_is_path, String ssl, String ssl_pwd) {
        try (Arena arena = Arena.ofConfined()) {
            mk_env_init2.invokeExact(
                    thread_num, log_level, log_mask,
                    writeCString(arena, log_file_path), log_file_days, ini_is_path,
                    writeCString(arena, ini), ssl_is_path,  writeCString(arena,ssl), writeCString(arena,ssl_pwd)
            );
        } catch (Throwable e) {
            throw new RuntimeException("配置异常"+e);
        }

    }

}


