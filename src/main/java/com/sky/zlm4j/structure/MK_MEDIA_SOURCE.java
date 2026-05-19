package com.sky.zlm4j.structure;

import com.sky.zlm4j.Util.Util;
import com.sky.zlm4j.callback.IMKSourceFindCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.nio.charset.StandardCharsets;
import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_MEDIA_SOURCE extends  Struct<MK_MEDIA_SOURCE>{
    private MK_MEDIA_SOURCE(long ptr) {
        super(ptr);
    }

    public static MK_MEDIA_SOURCE of(MemorySegment ptr) {
        return of(ptr, MK_MEDIA_SOURCE::new);
    }

    public static MK_MEDIA_SOURCE of(long ptr) {
        return of(ptr, MK_MEDIA_SOURCE::new);
    }



    public String mk_media_source_get_schema() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_schema.invokeExact(MemorySegment.ofAddress(ptr));
            return result == null ? null : result.reinterpret(4096).getString(0, StandardCharsets.UTF_8);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }


    public String mk_media_source_get_vhost() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_vhost.invokeExact(MemorySegment.ofAddress(ptr));
            return result == null ? null : result.reinterpret(4096).getString(0, StandardCharsets.UTF_8);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public String mk_media_source_get_app() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_app.invokeExact(MemorySegment.ofAddress(ptr));
            return result == null ? null :readCString(result);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // MediaSource::getId() / getStream()
    public String mk_media_source_get_stream() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_stream.invokeExact(MemorySegment.ofAddress(ptr));
            return result == null ? null : result.reinterpret(4096).getString(0, StandardCharsets.UTF_8);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public int mk_media_source_get_reader_count() {
        try {
            return (int) mk_media_source_get_reader_count.invokeExact(ptr);
        } catch (Throwable e) {
            return 0;
        }
    }

    public int mk_media_source_get_track_count() {
        try {
            return (int) mk_media_source_get_track_count.invokeExact(ptr);
        } catch (Throwable e) {
            return 0;
        }
    }

    public MK_TRACK mk_media_source_get_track(int index) {
        try {
            MemorySegment trackPtr = (MemorySegment) mk_media_source_get_track.invokeExact(ptr, index);
            return MK_TRACK.of(trackPtr);
        } catch (Throwable e) {
            return null;
        }
    }

    public float mk_media_source_get_track_loss(MK_TRACK track) {
        try {
            return (float) mk_media_source_get_track_loss.invokeExact(ptr, track.getPointer());
        } catch (Throwable e) {
            return 0.0f;
        }
    }

    public int mk_media_source_broadcast_msg(String msg) {
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment msgSeg = writeCString(tempArena,msg);
            return (int) mk_media_source_broadcast_msg.invokeExact(ptr, msgSeg, (long) msg.length());
        } catch (Throwable e) {
            return 0;
        }
    }

    public String mk_media_source_get_origin_url() {
        try {
            MemorySegment result = (MemorySegment) mk_media_source_get_origin_url.invokeExact(ptr);
            return result == null ? null : readCString(result);
        } catch (Throwable e) {
            return null;
        }
    }

    public int mk_media_source_get_origin_type() {
        try {
            return (int) mk_media_source_get_origin_type.invokeExact(ptr);
        } catch (Throwable e) {
            return -1;
        }
    }

    public String mk_media_source_get_origin_type_str()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) mk_media_source_get_origin_type_str.invokeExact(ptr);
            if (result == null) return null;
            return readCString(result);
        } catch (Throwable e) {
            return null;
        } finally {
            if (result != null) {
                try {
                    mk_free.invokeExact(result);
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
    public long mk_media_source_get_create_stamp() {
        try {
            return (long) mk_media_source_get_create_stamp.invokeExact(ptr);
        } catch (Throwable e) {
            return 0;
        }
    }

    public boolean mk_media_source_is_recording(int type) {
        try {
            return (int) mk_media_source_is_recording.invokeExact(ptr, type) != 0;
        } catch (Throwable e) {
            return false;
        }
    }

    public int mk_media_source_get_bytes_speed() {
        try {
            return (int) mk_media_source_get_bytes_speed.invokeExact(ptr);
        } catch (Throwable e) {
            return 0;
        }
    }

    public long mk_media_source_get_alive_second() {
        try {
            return (long) mk_media_source_get_alive_second.invokeExact(ptr);
        } catch (Throwable e) {
            return 0;
        }
    }

    public boolean mk_media_source_close(boolean force) {
        try {
            return (int) mk_media_source_close.invokeExact(ptr, force ? 1 : 0) != 0;
        } catch (Throwable e) {
            return false;
        }
    }

    public boolean mk_media_source_seek_to(int stamp) {
        try {
            return (int) mk_media_source_seek_to.invokeExact(ptr, stamp) != 0;
        } catch (Throwable e) {
            return false;
        }
    }

    public void mk_media_source_set_speed(float speed) {
        try {
            mk_media_source_set_speed.invokeExact(ptr, speed);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public static MK_MEDIA_SOURCE mk_media_source_find(String schema, String vhost, String app, String stream, int from_mp4,MemorySegment user_data, IMKSourceFindCallBack cb)  {
        MemorySegment segment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_source_find.invokeExact(
                    Util.writeCString(SHARED_ARENA, schema),
                    Util.writeCString(SHARED_ARENA, vhost),
                    Util.writeCString(SHARED_ARENA, app),
                    Util.writeCString(SHARED_ARENA, stream),
                    from_mp4, user_data,segment
            );
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return new MK_MEDIA_SOURCE(result.address());

    }

    public static MK_MEDIA_SOURCE mk_media_source_find2(String schema, String vhost, String app, String stream, int from_mp4)  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_media_source_find2.invokeExact(
                    Util.writeCString(SHARED_ARENA, schema),
                    Util.writeCString(SHARED_ARENA, vhost),
                    Util.writeCString(SHARED_ARENA, app),
                    Util.writeCString(SHARED_ARENA, stream),
                    from_mp4);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

        return new MK_MEDIA_SOURCE(result.address());

    }


}
