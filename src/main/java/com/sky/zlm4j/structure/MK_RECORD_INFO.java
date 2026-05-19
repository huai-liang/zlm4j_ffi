package com.sky.zlm4j.structure;

import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 录制信息对象
 * 对应 RecordInfo 对象的 C 映射（兼容旧版 mp4_info）
 * 用于描述录像文件的相关信息
 */
public class MK_RECORD_INFO extends  Struct<MK_RECORD_INFO>{
    private MK_RECORD_INFO(long ptr) {
        super(ptr);
    }

    public static MK_RECORD_INFO of(MemorySegment ptr) {
        return of(ptr, MK_RECORD_INFO::new);
    }

    public static MK_RECORD_INFO of(long ptr) {
        return of(ptr, MK_RECORD_INFO::new);
    }

    // ==================== 基本信息获取 ====================

    /**
     * 获取录像开始时间（GMT 标准时间，单位秒）
     * @return Unix 时间戳（秒）
     */
    public long mk_record_info_get_start_time()  {
        try {
            return (long) mk_record_info_get_start_time.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取录像长度（单位秒）
     * @return 录像时长（秒）
     */
    public float mk_record_info_get_time_len()  {
        try {
            return (float) mk_record_info_get_time_len.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取文件大小（单位字节）
     * @return 文件大小（字节）
     */
    public long mk_record_info_get_file_size()  {
        try {
            return (long) mk_record_info_get_file_size.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取文件完整路径
     * @return 文件路径
     */
    public String mk_record_info_get_file_path()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_record_info_get_file_path.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取文件名
     * @return 文件名
     */
    public String mk_record_info_get_file_name()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_record_info_get_file_name.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取文件夹路径
     * @return 文件夹路径
     */
    public String mk_record_info_get_folder()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_record_info_get_folder.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取播放路径（HTTP 访问 URL）
     * @return 播放 URL
     */
    public String mk_record_info_get_url()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_record_info_get_url.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取虚拟主机名
     * @return 虚拟主机名
     */
    public String mk_record_info_get_vhost()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_record_info_get_vhost.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取应用名
     * @return 应用名
     */
    public String mk_record_info_get_app()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_record_info_get_app.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取流 ID
     * @return 流 ID
     */
    public String mk_record_info_get_stream()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_record_info_get_stream.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }


    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}