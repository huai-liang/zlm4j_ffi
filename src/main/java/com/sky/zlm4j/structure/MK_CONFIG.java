package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;
import lombok.Data;

import java.lang.foreign.*;
import java.nio.charset.StandardCharsets;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.mk_env_init;
import static com.sky.zlm4j.core.ZLMediaKit.mk_env_init2;

/**
 * ZLMediaKit 初始化配置结构体
 * 对应 C 结构体: mk_config
 *
 * 配置参数说明：
 * - thread_num: 线程数
 * - log_level: 日志等级 (0:TRACE, 1:DEBUG, 2:INFO, 3:WARN, 4:ERROR)
 * - log_mask: 日志输出 (1:控制台, 2:文件, 4:回调函数)
 * - log_file_path: 文件日志保存路径，为null则关闭文件日志
 * - log_file_days: 文件日志保存天数，0表示关闭
 * - ini_is_path: ini配置是内容(0)还是路径(1)
 * - ini: 配置文件内容或路径，为null则使用默认配置
 * - ssl_is_path: SSL证书是内容(0)还是路径(1)
 * - ssl: SSL证书内容或路径
 * - ssl_pwd: 证书密码
 */
@Data
public class MK_CONFIG {

    // 线程数
    private int thread_num;
    // 日志级别,支持0~4
    private int log_level;
    //控制日志输出的掩模，请查看LOG_CONSOLE、LOG_FILE、LOG_CALLBACK等宏
    private int log_mask;
    //文件日志保存路径,路径可以不存在(内部可以创建文件夹)，设置为NULL关闭日志输出至文件
    private String log_file_path;
    //文件日志保存天数,设置为0关闭日志文件
    private int log_file_days;
    // 配置文件是内容还是路径
    private int ini_is_path;
    // 配置文件内容或路径，可以为NULL,如果该文件不存在，那么将导出默认配置至该文件
    private String ini;
    // ssl证书是内容还是路径
    private int ssl_is_path;
    // ssl证书内容或路径，可以为NULL
    private String ssl;
    // 证书密码，可以为NULL
    private String ssl_pwd;

    // 结构体布局定义
    public static final StructLayout MK_CONFIG = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withName("thread_num"),
            ValueLayout.JAVA_INT.withName("log_level"),
            ValueLayout.JAVA_INT.withName("log_mask"),
            ValueLayout.JAVA_INT.withName("log_file_days"),
            ValueLayout.JAVA_INT.withName("ini_is_path"),
            ValueLayout.JAVA_INT.withName("ssl_is_path"),
            ValueLayout.ADDRESS.withName("log_file_path"),
            ValueLayout.ADDRESS.withName("ini"),
            ValueLayout.ADDRESS.withName("ssl"),
            ValueLayout.ADDRESS.withName("ssl_pwd")
    );

    // 字段偏移量（懒加载）
    private static final long THREAD_NUM_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("thread_num"));
    private static final long LOG_LEVEL_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("log_level"));
    private static final long LOG_MASK_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("log_mask"));
    private static final long LOG_FILE_DAYS_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("log_file_days"));
    private static final long INI_IS_PATH_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("ini_is_path"));
    private static final long SSL_IS_PATH_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("ssl_is_path"));
    private static final long LOG_FILE_PATH_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("log_file_path"));
    private static final long INI_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("ini"));
    private static final long SSL_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("ssl"));
    private static final long SSL_PWD_OFFSET = MK_CONFIG.byteOffset(MemoryLayout.PathElement.groupElement("ssl_pwd"));

    // 整数类型字段的索引偏移量（除以4）
    public static final long THREAD_NUM_INDEX = THREAD_NUM_OFFSET / 4;
    public static final long LOG_LEVEL_INDEX = LOG_LEVEL_OFFSET / 4;
    public static final long LOG_MASK_INDEX = LOG_MASK_OFFSET / 4;
    public static final long LOG_FILE_DAYS_INDEX = LOG_FILE_DAYS_OFFSET / 4;
    public static final long INI_IS_PATH_INDEX = INI_IS_PATH_OFFSET / 4;
    public static final long SSL_IS_PATH_INDEX = SSL_IS_PATH_OFFSET / 4;

    // 指针类型字段的索引偏移量（除以8）
    public static final long LOG_FILE_PATH_INDEX = LOG_FILE_PATH_OFFSET / 8;
    public static final long INI_INDEX = INI_OFFSET / 8;
    public static final long SSL_INDEX = SSL_OFFSET / 8;
    public static final long SSL_PWD_INDEX = SSL_PWD_OFFSET / 8;


    public MK_CONFIG(int thread_num, int log_level, int log_mask, String log_file_path, int log_file_days, int ini_is_path, String ini, int ssl_is_path, String ssl, String ssl_pwd) {
        this.thread_num = thread_num;
        this.log_level = log_level;
        this.log_mask = log_mask;
        this.log_file_path = log_file_path;
        this.log_file_days = log_file_days;
        this.ini_is_path = ini_is_path;
        this.ini = ini;
        this.ssl_is_path = ssl_is_path;
        this.ssl = ssl;
        this.ssl_pwd = ssl_pwd;
    }

    /**
     * 设置结构体中的字符串字段
     */
    public static void setStringField(MemorySegment struct, long index, String value, Arena arena) {
        MemorySegment strSegment = value != null
                ? arena.allocateFrom(value, StandardCharsets.UTF_8)
                : MemorySegment.NULL;
        struct.setAtIndex(ValueLayout.ADDRESS, index, strSegment);
    }
}