package com.sky.zlm4j.structure;

import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * 录制信息对象
 * 对应 RecordInfo 对象的 C 映射（兼容旧版 mp4_info）
 * 用于描述录像文件的相关信息
 */
public class MK_RECORD_INFO {
    private final long ptr;

    private MK_RECORD_INFO(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_RECORD_INFO of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_RECORD_INFO(ptr.address());
    }

    public static MK_RECORD_INFO of(long ptr) {
        return ptr == 0 ? null : new MK_RECORD_INFO(ptr);
    }

    public long getAddress() {
        return ptr;
    }

    // ==================== 基本信息获取 ====================

    /**
     * 获取录像开始时间（GMT 标准时间，单位秒）
     * @return Unix 时间戳（秒）
     */
    public long getStartTime() throws Throwable {
        return (long) mk_record_info_get_start_time.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取录像长度（单位秒）
     * @return 录像时长（秒）
     */
    public float getTimeLen() throws Throwable {
        return (float) mk_record_info_get_time_len.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取文件大小（单位字节）
     * @return 文件大小（字节）
     */
    public long getFileSize() throws Throwable {
        return (long) mk_record_info_get_file_size.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取文件完整路径
     * @return 文件路径
     */
    public String getFilePath() throws Throwable {
        MemorySegment result = (MemorySegment) mk_record_info_get_file_path.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取文件名
     * @return 文件名
     */
    public String getFileName() throws Throwable {
        MemorySegment result = (MemorySegment) mk_record_info_get_file_name.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取文件夹路径
     * @return 文件夹路径
     */
    public String getFolder() throws Throwable {
        MemorySegment result = (MemorySegment) mk_record_info_get_folder.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取播放路径（HTTP 访问 URL）
     * @return 播放 URL
     */
    public String getUrl() throws Throwable {
        MemorySegment result = (MemorySegment) mk_record_info_get_url.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取虚拟主机名
     * @return 虚拟主机名
     */
    public String getVhost() throws Throwable {
        MemorySegment result = (MemorySegment) mk_record_info_get_vhost.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取应用名
     * @return 应用名
     */
    public String getApp() throws Throwable {
        MemorySegment result = (MemorySegment) mk_record_info_get_app.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 获取流 ID
     * @return 流 ID
     */
    public String getStream() throws Throwable {
        MemorySegment result = (MemorySegment) mk_record_info_get_stream.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    // ==================== 便捷方法 ====================

    /**
     * 获取开始时间的 Date 对象
     * @return java.util.Date 对象
     */
    public java.util.Date getStartDate() throws Throwable {
        long startTime = getStartTime();
        return new java.util.Date(startTime * 1000);
    }

    /**
     * 获取开始时间的本地化字符串
     * @param format 时间格式，如 "yyyy-MM-dd HH:mm:ss"
     * @return 格式化的时间字符串
     */
    public String getStartTimeString(String format) throws Throwable {
        long startTime = getStartTime();
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(format);
        return sdf.format(new java.util.Date(startTime * 1000));
    }

    /**
     * 获取开始时间字符串（默认格式）
     * @return yyyy-MM-dd HH:mm:ss 格式的时间字符串
     */
    public String getStartTimeString() throws Throwable {
        return getStartTimeString("yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 获取文件大小格式化字符串
     * @return 格式化后的文件大小（如 "1.23 MB"）
     */
    public String getFileSizeFormatted() throws Throwable {
        long size = getFileSize();
        if (size < 1024) return size + " B";
        if (size < 1024 * 1024) return String.format("%.2f KB", size / 1024.0);
        if (size < 1024 * 1024 * 1024) return String.format("%.2f MB", size / (1024.0 * 1024));
        return String.format("%.2f GB", size / (1024.0 * 1024 * 1024));
    }

    /**
     * 获取录像时长格式化字符串
     * @return 格式化的时长（如 "01:23:45"）
     */
    public String getTimeLenFormatted() throws Throwable {
        float len = getTimeLen();
        int totalSeconds = (int) len;
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        if (hours > 0) {
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%02d:%02d", minutes, seconds);
        }
    }

    /**
     * 获取完整的流标识符
     * @return schema://vhost/app/stream 格式
     */
    public String getFullStreamIdentifier() throws Throwable {
        return getVhost() + "/" + getApp() + "/" + getStream();
    }

    /**
     * 获取录制时间范围字符串
     * @return 开始时间 - 结束时间
     */
    public String getTimeRangeString() throws Throwable {
        long startTime = getStartTime();
        float duration = getTimeLen();
        long endTime = startTime + (long) duration;

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String startStr = sdf.format(new java.util.Date(startTime * 1000));
        String endStr = sdf.format(new java.util.Date(endTime * 1000));

        return startStr + " - " + endStr;
    }

    /**
     * 检查文件是否存在
     * @return true 如果文件存在
     */
    public boolean fileExists() throws Throwable {
        String path = getFilePath();
        if (path == null) return false;
        java.io.File file = new java.io.File(path);
        return file.exists();
    }

    /**
     * 删除录像文件
     * @return true 如果删除成功
     */
    public boolean deleteFile() throws Throwable {
        String path = getFilePath();
        if (path == null) return false;
        java.io.File file = new java.io.File(path);
        return file.delete();
    }

    /**
     * 输出录制信息（用于调试）
     */
    public void dumpInfo() throws Throwable {
        System.out.println("=== Record Info ===");
        System.out.println("Vhost: " + getVhost());
        System.out.println("App: " + getApp());
        System.out.println("Stream: " + getStream());
        System.out.println("Start Time: " + getStartTimeString());
        System.out.println("Duration: " + getTimeLenFormatted() + " (" + getTimeLen() + "s)");
        System.out.println("File Size: " + getFileSizeFormatted() + " (" + getFileSize() + " bytes)");
        System.out.println("File Path: " + getFilePath());
        System.out.println("File Name: " + getFileName());
        System.out.println("Folder: " + getFolder());
        System.out.println("URL: " + getUrl());
        System.out.println("==================");
    }

    /**
     * 检查对象是否有效
     */
    public boolean isValid() {
        return ptr != 0;
    }
}