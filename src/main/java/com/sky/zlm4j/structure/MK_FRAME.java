package com.sky.zlm4j.core;

import com.sky.zlm4j.callback.IMKFrameDataRelease;
import com.sky.zlm4j.callback.IMKFreeUserDataCallBack;
import com.sky.zlm4j.structure.MK_PLAYER;

import java.awt.*;
import java.lang.foreign.*;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

import static com.sky.zlm4j.core.ZLMediaKit.*;

/**
 * ZLMediaKit Frame - Java 友好封装
 */
public class MK_FRAME implements AutoCloseable {
    private final MemorySegment ptr;
    private final Arena playerArena;
    private volatile boolean closed = false;
    public MemorySegment getPointer() { return ptr; }
    // 私有构造器，禁止外部直接实例化
    private MK_FRAME(MemorySegment ptr, Arena arena) {
        this.ptr = Objects.requireNonNull(ptr, "Player pointer cannot be null");
        this.playerArena = Objects.requireNonNull(arena, "Arena cannot be null");
    }



    public static MK_FRAME mk_frame_create(int codecId, long dts, long pts, MemorySegment data, long dataLength, IMKFrameDataRelease cb, MemorySegment user_data) {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_frame_create.invoke(codecId, dts, pts,data, dataLength,
                    cb == null ? MemorySegment.NULL : cb.toUpcall(arena),
                    user_data==null?MemorySegment.NULL:user_data);
            return new MK_FRAME(ptr, arena);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create player", e);
        }
    }

    public int mk_frame_codec_id() {
        try {
            return (int)mk_frame_codec_id.invoke(ptr);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public String mk_frame_codec_name() {
        MemorySegment nameSeg = null;
        try {
            nameSeg = (MemorySegment)mk_frame_codec_name.invoke(ptr);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return nameSeg.getString(0);
    }

    public boolean mk_frame_is_video() throws Throwable {
        return (int)mk_frame_is_video.invoke(ptr) != 0;
    }

//    public boolean isKeyFrame() {
//        return (mk_frame_get_flags.invoke(ptr) & MkFrame.MK_FRAME_FLAG_IS_KEY) != 0;
//    }

    public MemorySegment mk_frame_get_data() throws Throwable {
        return (MemorySegment) mk_frame_get_data.invoke(ptr);
    }

    public long mk_frame_get_dts() throws Throwable {
        return (long)mk_frame_get_dts.invoke(ptr);
    }

    public long mk_frame_get_pts() throws Throwable {
        return (long)mk_frame_get_pts.invoke(ptr);
    }




    @Override
    public void close() {
        if (!closed) {
            try {
                mk_frame_unref.invoke(ptr);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
            closed = true;
        }
    }
}