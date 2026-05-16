package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * INI 配置对象
 * 用于管理和操作配置项
 */
public class MK_INI {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;
    private boolean isDefault = false;  // 标记是否为默认配置（不可释放）

    private MK_INI(long ptr) {
        this.ptr = ptr;
    }

    private MK_INI(long ptr, boolean isDefault) {
        this.ptr = ptr;
        this.isDefault = isDefault;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_INI of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_INI(ptr.address());
    }

    public static MK_INI of(long ptr) {
        return ptr == 0 ? null : new MK_INI(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 创建与销毁 ====================

    /**
     * 创建 INI 配置对象
     * @return INI 配置对象
     */
    public static MK_INI mk_ini_create() throws Throwable {
        MemorySegment result = (MemorySegment) mk_ini_create.invokeExact();
        return of(result);
    }

    /**
     * 获取全局默认 INI 配置
     * @return 全局默认 INI 配置（请勿释放）
     */
    public static MK_INI mk_ini_default() throws Throwable {
        MemorySegment result = (MemorySegment) mk_ini_default.invokeExact();
        return new MK_INI(result.address(), true);
    }

    /**
     * 销毁 INI 配置对象
     */
    public void mk_ini_release() throws Throwable {
        if (isDefault) {
            // 默认配置不可释放
            System.err.println("Warning: Cannot release default INI configuration");
            return;
        }
        mk_ini_release.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 加载配置 ====================

    /**
     * 从字符串加载配置内容
     * @param str 配置文件内容
     */
    public void mk_ini_load_string(String str) throws Throwable {
        MemorySegment strSegment = str != null ? SHARED_ARENA.allocateFrom(str) : MemorySegment.NULL;
        mk_ini_load_string.invokeExact(MemorySegment.ofAddress(ptr), strSegment);
    }

    /**
     * 从文件加载配置
     * @param filePath 配置文件路径
     */
    public void mk_ini_load_file(String filePath) throws Throwable {
        MemorySegment fileSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;
        mk_ini_load_file.invokeExact(MemorySegment.ofAddress(ptr), fileSegment);
    }

    // ==================== 设置配置项 ====================

    /**
     * 添加或覆盖配置项
     * @param key 配置名，两段式，如：field.key
     * @param value 配置值
     */
    public void mk_ini_set_option(String key, String value) throws Throwable {
        MemorySegment keySegment = key != null ? SHARED_ARENA.allocateFrom(key) : MemorySegment.NULL;
        MemorySegment valueSegment = value != null ? SHARED_ARENA.allocateFrom(value) : MemorySegment.NULL;
        mk_ini_set_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment, valueSegment);
    }

    /**
     * 添加或覆盖整型配置项
     * @param key 配置名，两段式，如：field.key
     * @param value 整型配置值
     */
    public void mk_ini_set_option_int(String key, int value) throws Throwable {
        MemorySegment keySegment = key != null ? SHARED_ARENA.allocateFrom(key) : MemorySegment.NULL;
        mk_ini_set_option_int.invokeExact(MemorySegment.ofAddress(ptr), keySegment, value);
    }

    /**
     * 添加或覆盖布尔型配置项
     * @param key 配置名
     * @param value 布尔值
     */
    public void setOptionBool(String key, boolean value) throws Throwable {
        mk_ini_set_option(key, value ? "1" : "0");
    }

    // ==================== 获取配置项 ====================

    /**
     * 获取配置项
     * @param key 配置名，两段式，如：field.key
     * @return 配置值，不存在返回 null
     */
    public String getOption(String key) throws Throwable {
        MemorySegment keySegment = key != null ? SHARED_ARENA.allocateFrom(key) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_ini_get_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取整型配置项
     * @param key 配置名
     * @param defaultValue 默认值
     * @return 配置值，不存在返回默认值
     */
    public int getOptionInt(String key, int defaultValue) throws Throwable {
        String val = getOption(key);
        if (val == null) return defaultValue;
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * 获取布尔型配置项
     * @param key 配置名
     * @param defaultValue 默认值
     * @return 配置值，不存在返回默认值
     */
    public boolean getOptionBool(String key, boolean defaultValue) throws Throwable {
        String val = getOption(key);
        if (val == null) return defaultValue;
        return "1".equals(val) || "true".equalsIgnoreCase(val) || "yes".equalsIgnoreCase(val);
    }

    /**
     * 获取配置项，带默认值
     * @param key 配置名
     * @param defaultValue 默认值
     * @return 配置值，不存在返回默认值
     */
    public String getOption(String key, String defaultValue) throws Throwable {
        String val = getOption(key);
        return val != null ? val : defaultValue;
    }

    // ==================== 删除配置项 ====================

    /**
     * 删除配置项
     * @param key 配置名，两段式，如：field.key
     * @return true 表示成功，false 表示该配置不存在
     */
    public boolean delOption(String key) throws Throwable {
        MemorySegment keySegment = key != null ? SHARED_ARENA.allocateFrom(key) : MemorySegment.NULL;
        int result = (int) mk_ini_del_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        return result == 1;
    }

    // ==================== 导出配置 ====================

    /**
     * 导出为配置内容字符串
     * @return 配置文件内容字符串，用完后需要自行 mk_free
     */
    public String dumpString() throws Throwable {
        MemorySegment result = (MemorySegment) mk_ini_dump_string.invokeExact(MemorySegment.ofAddress(ptr));
        if (result == null) return null;
        String content = readCString(result);
        // 释放 C 层分配的内存
        mk_free.invokeExact(result);
        return content;
    }

    /**
     * 导出配置文件到文件
     * @param filePath 配置文件路径
     */
    public void dumpFile(String filePath) throws Throwable {
        MemorySegment fileSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;
        mk_ini_dump_file.invokeExact(MemorySegment.ofAddress(ptr), fileSegment);
    }

    // ==================== 便捷方法 ====================

    /**
     * 批量设置配置项
     * @param options 配置项键值对
     */
    public void setOptions(java.util.Map<String, String> options) throws Throwable {
        for (java.util.Map.Entry<String, String> entry : options.entrySet()) {
            mk_ini_set_option(entry.getKey(), entry.getValue());
        }
    }

    /**
     * 批量获取配置项
     * @param keys 配置项键列表
     * @return 配置项值映射
     */
    public java.util.Map<String, String> getOptions(String... keys) throws Throwable {
        java.util.Map<String, String> result = new java.util.HashMap<>();
        for (String key : keys) {
            String val = getOption(key);
            if (val != null) {
                result.put(key, val);
            }
        }
        return result;
    }

    /**
     * 获取所有配置项（通过遍历常用字段）
     * 注意：此方法无法获取所有配置项，仅用于演示
     */
    public java.util.Map<String, String> getAllOptions() throws Throwable {
        java.util.Map<String, String> result = new java.util.HashMap<>();
        // 常见的配置项前缀
        String[] commonSections = {"general", "rtsp", "rtmp", "hls", "http", "record"};
        for (String section : commonSections) {
            // 实际使用时需要知道具体的配置项名称
        }
        return result;
    }

    /**
     * 从资源文件加载配置
     * @param resourcePath 资源路径（如 /config/default.ini）
     */
    public void loadResource(String resourcePath) throws Throwable {
        java.io.InputStream is = getClass().getResourceAsStream(resourcePath);
        if (is == null) {
            throw new java.io.FileNotFoundException("Resource not found: " + resourcePath);
        }
        java.util.Scanner scanner = new java.util.Scanner(is, "UTF-8").useDelimiter("\\A");
        String content = scanner.hasNext() ? scanner.next() : "";
        scanner.close();
        mk_ini_load_string(content);
    }

    /**
     * 检查是否包含配置项
     * @param key 配置名
     * @return true 如果存在
     */
    public boolean hasOption(String key) throws Throwable {
        return getOption(key) != null;
    }

    /**
     * 获取配置项数量（通过计数常用配置项）
     * @return 配置项数量
     */
    public int size() throws Throwable {
        // 此方法需要知道所有可能的配置项，这里返回 -1 表示不支持
        return -1;
    }

    /**
     * 清空所有配置项
     * 注意：此方法需要遍历删除，可能比较耗时
     */
    public void clear() throws Throwable {
        // 由于 API 没有提供获取所有 key 的方法，此方法需要用户自行实现
        System.err.println("Warning: clear() method requires knowing all configuration keys");
    }

    /**
     * 输出所有配置（用于调试）
     */
    public void dump() throws Throwable {
        String content = dumpString();
        if (content != null) {
            System.out.println("=== INI Configuration ===");
            System.out.println(content);
            System.out.println("=========================");
        }
    }

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}