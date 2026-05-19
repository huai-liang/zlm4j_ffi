package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.io.FileNotFoundException;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * INI 配置对象
 * 用于管理和操作配置项
 */
public class MK_INI  extends Struct<MK_INI>{
    //private static final Arena SHARED_ARENA = Arena.ofShared();
    private boolean isDefault = false;  // 标记是否为默认配置（不可释放）

    private MK_INI(long ptr) {
        super(ptr);
    }

    private MK_INI(long ptr, boolean isDefault) {
        super(ptr);
        this.isDefault = isDefault;
    }



    public static MK_INI of(MemorySegment ptr) {
        return of(ptr, MK_INI::new);
    }

    public static MK_INI of(long ptr) {
        return of(ptr, MK_INI::new);
    }



    // ==================== 创建与销毁 ====================

    /**
     * 创建 INI 配置对象
     * @return INI 配置对象
     */
    public static MK_INI mk_ini_create()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_ini_create.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 获取全局默认 INI 配置
     * @return 全局默认 INI 配置（请勿释放）
     */
    public static MK_INI mk_ini_default()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_ini_default.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return new MK_INI(result.address(), true);
    }

    /**
     * 销毁 INI 配置对象
     */
    public void mk_ini_release()  {
        if (isDefault) {
            // 默认配置不可释放
            System.err.println("Warning: Cannot release default INI configuration");
            return;
        }
        try {
            mk_ini_release.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 加载配置 ====================

    /**
     * 从字符串加载配置内容
     * @param str 配置文件内容
     */
    public void mk_ini_load_string(String str)  {
        MemorySegment strSegment = writeCString(SHARED_ARENA,str);
        try {
            mk_ini_load_string.invokeExact(MemorySegment.ofAddress(ptr), strSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 从文件加载配置
     * @param filePath 配置文件路径
     */
    public void mk_ini_load_file(String filePath)  {
        MemorySegment fileSegment = filePath != null ? SHARED_ARENA.allocateFrom(filePath) : MemorySegment.NULL;
        try {
            mk_ini_load_file.invokeExact(MemorySegment.ofAddress(ptr), fileSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 设置配置项 ====================

    /**
     * 添加或覆盖配置项
     * @param key 配置名，两段式，如：field.key
     * @param value 配置值
     */
    public void mk_ini_set_option(String key, String value)  {
        MemorySegment keySegment = writeCString(SHARED_ARENA,key);
        MemorySegment valueSegment = writeCString(SHARED_ARENA,value);
        try {
            mk_ini_set_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment, valueSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 添加或覆盖整型配置项
     * @param key 配置名，两段式，如：field.key
     * @param value 整型配置值
     */
    public void mk_ini_set_option_int(String key, int value)  {
        MemorySegment keySegment = writeCString(SHARED_ARENA,key);
        try {
            mk_ini_set_option_int.invokeExact(MemorySegment.ofAddress(ptr), keySegment, value);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 添加或覆盖布尔型配置项
     * @param key 配置名
     * @param value 布尔值
     */
    public void setOptionBool(String key, boolean value)  {
        mk_ini_set_option(key, value ? "1" : "0");
    }

    // ==================== 获取配置项 ====================

    /**
     * 获取配置项
     * @param key 配置名，两段式，如：field.key
     * @return 配置值，不存在返回 null
     */
    public String getOption(String key)  {
        MemorySegment keySegment = writeCString(SHARED_ARENA,key);
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_ini_get_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取整型配置项
     * @param key 配置名
     * @param defaultValue 默认值
     * @return 配置值，不存在返回默认值
     */
    public int getOptionInt(String key, int defaultValue)  {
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
    public boolean getOptionBool(String key, boolean defaultValue)  {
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
    public String getOption(String key, String defaultValue)  {
        String val = getOption(key);
        return val != null ? val : defaultValue;
    }

    // ==================== 删除配置项 ====================

    /**
     * 删除配置项
     * @param key 配置名，两段式，如：field.key
     * @return true 表示成功，false 表示该配置不存在
     */
    public boolean delOption(String key)  {
        MemorySegment keySegment = writeCString(SHARED_ARENA,key);
        int result = 0;
        try {
            result = (int) ZLMediaKit.mk_ini_del_option.invokeExact(MemorySegment.ofAddress(ptr), keySegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result == 1;
    }

    // ==================== 导出配置 ====================

    /**
     * 导出为配置内容字符串
     * @return 配置文件内容字符串，用完后需要自行 mk_free
     */
    public String dumpString()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_ini_dump_string.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        if (result == null) return null;
        String content = readCString(result);
        // 释放 C 层分配的内存
        try {
            mk_free.invokeExact(result);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return content;
    }

    /**
     * 导出配置文件到文件
     * @param filePath 配置文件路径
     */
    public void dumpFile(String filePath)  {
        MemorySegment fileSegment = writeCString(SHARED_ARENA,filePath);
        try {
            mk_ini_dump_file.invokeExact(MemorySegment.ofAddress(ptr), fileSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 便捷方法 ====================

    /**
     * 批量设置配置项
     * @param options 配置项键值对
     */
    public void setOptions(java.util.Map<String, String> options)  {
        for (java.util.Map.Entry<String, String> entry : options.entrySet()) {
            mk_ini_set_option(entry.getKey(), entry.getValue());
        }
    }

    /**
     * 批量获取配置项
     * @param keys 配置项键列表
     * @return 配置项值映射
     */
    public java.util.Map<String, String> getOptions(String... keys)  {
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
    public java.util.Map<String, String> getAllOptions()  {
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
    public void loadResource(String resourcePath) throws FileNotFoundException {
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
    public boolean hasOption(String key)  {
        return getOption(key) != null;
    }

    /**
     * 获取配置项数量（通过计数常用配置项）
     * @return 配置项数量
     */
    public int size()  {
        // 此方法需要知道所有可能的配置项，这里返回 -1 表示不支持
        return -1;
    }

    /**
     * 清空所有配置项
     * 注意：此方法需要遍历删除，可能比较耗时
     */
    public void clear()  {
        // 由于 API 没有提供获取所有 key 的方法，此方法需要用户自行实现
        System.err.println("Warning: clear() method requires knowing all configuration keys");
    }

    /**
     * 输出所有配置（用于调试）
     */
    public void dump()  {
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