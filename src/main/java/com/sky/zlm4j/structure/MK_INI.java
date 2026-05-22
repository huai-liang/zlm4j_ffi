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
public final class MK_INI  extends Struct<MK_INI> {

    private MK_INI(MemorySegment ptr) {
        super(ptr,null);
    }
    public static MK_INI of(MemorySegment ptr) {
        return of(ptr, MK_INI::new);
    }
    @Override
    protected void freeNative() {

    }

    /**
     * 销毁 INI 配置对象
     */
    public  void mk_ini_release() {
        try {
            mk_ini_release.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_release]: " + e.getMessage(), e);
        }
    }

    /**
     * 从字符串加载配置内容
     */
    public  void mk_ini_load_string( String str) {
        try (Arena arena=Arena.ofConfined()){
            MemorySegment strSegment = writeCString(arena, str);
            mk_ini_load_string.invokeExact(ptr, strSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_load_string]: " + e.getMessage(), e);
        }
    }

    /**
     * 从文件加载配置
     */
    public  void mk_ini_load_file(String filePath) {
        try (Arena arena=Arena.ofConfined()){
            MemorySegment fileSegment = writeCString(arena, filePath);
            mk_ini_load_file.invokeExact(ptr, fileSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_load_file]: " + e.getMessage(), e);
        }
    }

    /**
     * 添加或覆盖配置项（字符串）
     */
    public  void mk_ini_set_option( String key, String value) {
        try(Arena arena=Arena.ofConfined()) {
            mk_ini_set_option.invokeExact(ptr, writeCString(arena, key), writeCString(arena, value));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_set_option]: " + e.getMessage(), e);
        }
    }

    /**
     * 添加或覆盖配置项（整型）
     */
    public  void mk_ini_set_option_int( String key, int value) {
        try(Arena arena=Arena.ofConfined()) {
            mk_ini_set_option_int.invokeExact(ptr, writeCString(arena, key), value);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_set_option_int]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取配置项
     */
    public  String mk_ini_get_option( String key) {
        MemorySegment result;
        try (Arena arena=Arena.ofConfined()){
            MemorySegment keySegment = writeCString(arena, key);
            result = (MemorySegment) ZLMediaKit.mk_ini_get_option.invokeExact(ptr, keySegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_get_option]: " + e.getMessage(), e);
        }
        return  readCString(result) ;
    }

    /**
     * 删除配置项
     * @return true 表示成功，false 表示该配置不存在
     */
    public  boolean mk_ini_del_option( String key) {
        int result;
        try (Arena arena=Arena.ofConfined()){
            MemorySegment keySegment = writeCString(arena, key);
            result = (int) ZLMediaKit.mk_ini_del_option.invokeExact(ptr, keySegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_del_option]: " + e.getMessage(), e);
        }
        return result == 1;
    }

    /**
     * 导出为配置内容字符串
     */
    public  String mk_ini_dump_string() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_ini_dump_string.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_dump_string]: " + e.getMessage(), e);
        }
        if (result == null) return null;
        String content = readCString(result);
        // 释放 C 层分配的内存
        try {
            mk_free.invokeExact(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_dump_string:free]: " + e.getMessage(), e);
        }
        return content;
    }

    /**
     * 导出配置文件到文件
     */
    public  void mk_ini_dump_file( String filePath) {
        try (Arena arena=Arena.ofConfined()){
            MemorySegment fileSegment = writeCString(arena, filePath);
            mk_ini_dump_file.invokeExact(ptr, fileSegment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_ini_dump_file]: " + e.getMessage(), e);
        }
    }

    /**
     * 释放 C 层分配的内存
     */
    public  void mk_free(MemorySegment ptr) {
        try {
            mk_free.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_free]: " + e.getMessage(), e);
        }
    }
   
}