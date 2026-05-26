package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
public record MK_FRAME(MemorySegment segment) implements SegmentHolder {


    /**
     * 减引用frame对象
     */
    public  void mk_frame_unref() {
        try {
            mk_frame_unref.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_unref]: " + e.getMessage(), e);
        }
    }

    public  void mk_frame_unref3() {
        try {
            mk_frame_unref.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_unref]: " + e.getMessage(), e);
        }
    }

    /**
     * 减引用frame对象（通过MemorySegment）
     */
    public  void mk_frame_unref_segment() {
        try {
            mk_frame_unref.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_unref_segment]: " + e.getMessage(), e);
        }
    }

    /**
     * 引用frame对象
     * @return 新的对象引用
     */
    public  MK_FRAME mk_frame_ref() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_frame_ref.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_ref]: " + e.getMessage(), e);
        }
        return new MK_FRAME(result);
    }

    /**
     * 获取frame编码codec类型
     */
    public  int mk_frame_codec_id() {
        try {
            return (int) mk_frame_codec_id.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_codec_id]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧编码codec名称
     */
    public  String mk_frame_codec_name() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_frame_codec_name.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_codec_name]: " + e.getMessage(), e);
        }
        return readCString(result) ;
    }

    /**
     * 帧是否为视频
     * @return 1:视频, 0:音频
     */
    public  int mk_frame_is_video() {
        try {
            return (int) mk_frame_is_video.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_is_video]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧数据指针
     */
    public  MemorySegment mk_frame_get_data() {
        try {
            return (MemorySegment) mk_frame_get_data.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_data]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧数据指针长度
     */
    public  long mk_frame_get_data_size() {
        try {
            return (long) mk_frame_get_data_size.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_data_size]: " + e.getMessage(), e);
        }
    }

    /**
     * 返回帧数据前缀长度
     */
    public  long mk_frame_get_data_prefix_size() {
        try {
            return (long) mk_frame_get_data_prefix_size.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_data_prefix_size]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取解码时间戳，单位毫秒
     */
    public  long mk_frame_get_dts() {
        try {
            return (long) mk_frame_get_dts.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_dts]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取显示时间戳，单位毫秒
     */
    public  long mk_frame_get_pts() {
        try {
            return (long) mk_frame_get_pts.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_pts]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取帧标志位
     */
    public  int mk_frame_get_flags() {
        try {
            return (int) mk_frame_get_flags.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_frame_get_flags]: " + e.getMessage(), e);
        }
    }

}