package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKSourceFindCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.utf8Length;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public record MK_MEDIA_SOURCE(MemorySegment segment) implements SegmentHolder {
    private static final Arena CALLBACK_ARENA = Arena.ofShared();
    /**
     * 获取 MediaSource 的 schema
     */
    public  String mk_media_source_get_schema() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_schema.invokeExact(segment);
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_schema]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 vhost
     */
    public  String mk_media_source_get_vhost() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_vhost.invokeExact(segment);
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_vhost]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 app
     */
    public  String mk_media_source_get_app() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_app.invokeExact(segment);
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_app]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 stream
     */
    public  String mk_media_source_get_stream() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_stream.invokeExact(segment);
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_stream]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的读者数量
     */
    public  int mk_media_source_get_reader_count() {
        try {
            return (int) mk_media_source_get_reader_count.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_reader_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的 track 数量
     */
    public  int mk_media_source_get_track_count() {
        try {
            return (int) mk_media_source_get_track_count.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_track_count]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 MediaSource 的指定索引 track
     */
    public  MK_TRACK mk_media_source_get_track(int index) {
        try {
            MemorySegment trackPtr = (MemorySegment) mk_media_source_get_track.invokeExact(segment, index);
            return new MK_TRACK(trackPtr);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_track]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取 track 的丢包率
     */
    public  float mk_media_source_get_track_loss( MK_TRACK track) {
        try {
            return (float) mk_media_source_get_track_loss.invokeExact(segment, track.getMemorySegment());
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_track_loss]: " + e.getMessage(), e);
        }
    }

    /**
     * 广播消息
     */
    public int mk_media_source_broadcast_msg(String msg) {
        try (Arena arena = Arena.ofConfined()) {
            return this.mk_media_source_broadcast_msg(msg, arena);
        }
    }

      int mk_media_source_broadcast_msg(String msg, Arena arena) {
        try {
            MemorySegment msgSeg = writeCString(arena, msg);
            return (int) mk_media_source_broadcast_msg.invokeExact(segment, msgSeg, utf8Length(msg));
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_broadcast_msg]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取原始 URL
     */
    public  String mk_media_source_get_origin_url() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_origin_url.invokeExact(segment);
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_origin_url]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取原始类型
     */
    public  int mk_media_source_get_origin_type() {
        try {
            return (int) mk_media_source_get_origin_type.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_origin_type]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取原始类型字符串
     */
    public  String mk_media_source_get_origin_type_str() {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_media_source_get_origin_type_str.invokeExact(segment);
            if (result == null) return null;
            return readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_origin_type_str]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取创建时间戳
     */
    public  long mk_media_source_get_create_stamp() {
        try {
            return (long) mk_media_source_get_create_stamp.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_create_stamp]: " + e.getMessage(), e);
        }
    }

    /**
     * 检查是否正在录制
     */
    public  boolean mk_media_source_is_recording(int type) {
        try {
            return (int) mk_media_source_is_recording.invokeExact(segment, type) != 0;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_is_recording]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取字节速度
     */
    public  int mk_media_source_get_bytes_speed() {
        try {
            return (int) mk_media_source_get_bytes_speed.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_bytes_speed]: " + e.getMessage(), e);
        }
    }

    /**
     * 获取存活秒数
     */
    public  long mk_media_source_get_alive_second() {
        try {
            return (long) mk_media_source_get_alive_second.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_get_alive_second]: " + e.getMessage(), e);
        }
    }

    /**
     * 关闭 MediaSource
     */
    public  boolean mk_media_source_close( boolean force) {
        try {
            return (int) mk_media_source_close.invokeExact(segment, force ? 1 : 0) != 0;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_close]: " + e.getMessage(), e);
        }
    }

    /**
     * 跳转到指定时间戳
     */
    public  boolean mk_media_source_seek_to( int stamp) {
        try {
            return (int) mk_media_source_seek_to.invokeExact(segment, stamp) != 0;
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_seek_to]: " + e.getMessage(), e);
        }
    }

    /**
     * 设置播放速度
     */
    public  void mk_media_source_set_speed( float speed) {
        try {
            mk_media_source_set_speed.invokeExact(segment, speed);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_set_speed]: " + e.getMessage(), e);
        }
    }

    /**
     * 查找 MediaSource（异步）
     */
    public MK_MEDIA_SOURCE mk_media_source_find(String schema, String vhost, String app, String stream,
                                                 int from_mp4, MemorySegment userData, IMKSourceFindCallBack cb) {
        return this.mk_media_source_find(schema, vhost, app, stream, from_mp4, userData, cb, CALLBACK_ARENA);
    }

    MK_MEDIA_SOURCE mk_media_source_find(String schema, String vhost, String app, String stream,
                                                 int from_mp4, MemorySegment userData, IMKSourceFindCallBack cb, Arena arena) {
        MemorySegment segment = cb != null ? cb.toUpcall(arena) : MemorySegment.NULL;
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_source_find.invokeExact(
                    writeCString(arena, schema),
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    from_mp4, userData, segment
            );
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_find]: " + e.getMessage(), e);
        }
        return new MK_MEDIA_SOURCE(result);
    }

    /**
     * 查找 MediaSource（同步）
     */
    public MK_MEDIA_SOURCE mk_media_source_find2(String schema, String vhost, String app, String stream, int from_mp4) {
        try (Arena arena = Arena.ofConfined()) {
            return this.mk_media_source_find2(schema, vhost, app, stream, from_mp4, arena);
        }
    }

      MK_MEDIA_SOURCE mk_media_source_find2(String schema, String vhost, String app, String stream, int from_mp4, Arena arena) {
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_source_find2.invokeExact(
                    writeCString(arena, schema),
                    writeCString(arena, vhost),
                    writeCString(arena, app),
                    writeCString(arena, stream),
                    from_mp4);
        } catch (Throwable e) {
            throw new RuntimeException("[mk_media_source_find2]: " + e.getMessage(), e);
        }
        return new MK_MEDIA_SOURCE(result);
    }

}

