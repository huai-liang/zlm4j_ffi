package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.MemorySegment;
import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.core.ZLMediaKit.mk_frame_get_flags;

public class MK_FRAME extends Struct<MK_FRAME>{
    // 帧标志位常量
    public static final int FLAG_IS_KEY = 1;           // 关键帧
    public static final int FLAG_IS_CONFIG = 1 << 1;        // 配置帧(sps/pps/vps等)
    public static final int FLAG_DROP_ABLE = 1 << 2;        // 可丢弃的帧(sei/aud)
    public static final int FLAG_NOT_DECODE_ABLE = 1 << 3;  // 不可单独解码的帧(多slice的非vcl帧)

    private MK_FRAME(long ptr) {
        super(ptr);
    }

    public static MK_FRAME of(MemorySegment ptr) {
        return of(ptr, MK_FRAME::new);
    }

    public static MK_FRAME of(long ptr) {
        return of(ptr, MK_FRAME::new);
    }



    // ==================== 创建与销毁 ====================

    /**
     * 创建frame对象
     * @param codecId 编解码类型，参考 MKCodecXXX 常量
     * @param dts 解码时间戳，单位毫秒
     * @param pts 显示时间戳，单位毫秒
     * @param data 单帧数据
     * @param size 单帧数据长度
     * @param cb data指针free释放回调，如果为空，内部会拷贝数据
     * @param userData data指针free释放回调用户指针
     * @return frame对象
     */
//    public static MK_FRAME mk_frame_create(int codecId, long dts, long pts,
//                                  MemorySegment data, long size,
//                                  IMKFrameDataReleaseCallBack  cb, MemorySegment userData)  {
//        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
//        MemorySegment segment = userData == null ? MemorySegment.NULL : userData;
//        MemorySegment result;
//        try {
//            result = (MemorySegment) ZLMediaKit.mk_frame_create.invokeExact(codecId, dts, pts, data, size, cbSegment, segment);
//        } catch (Throwable e) {
//            throw new RuntimeException(e);
//        }
//        return of(result);
//    }
    public static MemorySegment mk_frame_create(int codecId, long dts, long pts,
                                                MemorySegment data, long size,
                                                IMKFrameDataReleaseCallBack  cb, MemorySegment userData)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment segment = userData == null ? MemorySegment.NULL : userData;
        MemorySegment result;
        try {
            return (MemorySegment) ZLMediaKit.mk_frame_create.invokeExact(codecId, dts, pts, data, size, cbSegment, segment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }


    /**
     * 创建frame对象（带用户数据释放回调）
     */
    public static MK_FRAME mk_frame_create2(int codecId, long dts, long pts,
                                   MemorySegment data, long size,
                                   IMKFrameDataReleaseCallBack cb, MemorySegment userData,
                                   IMKFreeUserDataCallBack userDataFree)  {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_frame_create2.invokeExact(codecId, dts, pts, data, size, cbSegment, userData, freeSegment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }





    /**
     * 创建frame对象（自动拷贝字节数组）
     * @param codecId 编解码类型
     * @param dts 解码时间戳
     * @param pts 显示时间戳
     * @param data 字节数组
     * @return frame对象
     */
//    public static MK_FRAME createFromBytes(int codecId, long dts, long pts, byte[] data)  {
//        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
//        MemorySegment result = (MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, dataSegment, data.length, MemorySegment.NULL, MemorySegment.NULL);
//        return of(result);
//    }

    /**
     * 减引用frame对象
     */
    public void mk_frame_unref()  {
        try {
            mk_frame_unref.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
    public static void mk_frame_unref(MemorySegment frame)  {
        try {
            mk_frame_unref.invokeExact(frame);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 引用frame对象
     * @return 新的对象引用
     */
    public MK_FRAME mk_frame_ref()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_frame_ref.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    // ==================== 帧信息获取 ====================

    /**
     * 获取frame编码codec类型
     */
    public int mk_frame_codec_id()  {
        try {
            return (int) mk_frame_codec_id.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取帧编码codec名称
     */
    public String mk_frame_codec_name()  {
        MemorySegment result = null;
        try {
            result = (MemorySegment) ZLMediaKit.mk_frame_codec_name.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result != null ? readCString(result) : null;
    }

    /**
     * 帧是否为视频
     * @return 1:视频, 0:音频
     */
    public int mk_frame_is_video()  {
        try {
            return (int) mk_frame_is_video.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取帧数据指针
     */
    public MemorySegment mk_frame_get_data()  {
        try {
            return (MemorySegment) mk_frame_get_data.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取帧数据指针长度
     */
    public long mk_frame_get_data_size()  {
        try {
            return (long) mk_frame_get_data_size.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }



    /**
     * 获取帧数据字节数组
     */
//    public byte[] getDataBytes()  {
//        MemorySegment data = getData();
//        long size = getDataSize();
//        if (data == null || size == 0) return new byte[0];
//        return data.toArray(new byte[(int) size]);
//    }

    /**
     * 返回帧数据前缀长度
     * 譬如H264/H265前缀一般是0x00 00 00 01，本函数返回4
     */
    public long mk_frame_get_data_prefix_size()  {
        try {
            return (long) mk_frame_get_data_prefix_size.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取解码时间戳，单位毫秒
     */
    public long mk_frame_get_dts()  {
        try {
            return (long) mk_frame_get_dts.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取显示时间戳，单位毫秒
     */
    public long mk_frame_get_pts()  {
        try {
            return (long) mk_frame_get_pts.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取帧标志位
     */
    public int mk_frame_get_flags()  {
        try {
            return (int) mk_frame_get_flags.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 标志位判断便捷方法 ====================

    /**
     * 是否为关键帧
     */
    public boolean isKeyFrame()  {
        return (mk_frame_get_flags() & FLAG_IS_KEY) != 0;
    }

    /**
     * 是否为配置帧（sps/pps/vps等）
     */
    public boolean isConfigFrame()  {
        return (mk_frame_get_flags() & FLAG_IS_CONFIG) != 0;
    }

    /**
     * 是否可丢弃的帧（sei/aud）
     */
    public boolean isDropAble()  {
        return (mk_frame_get_flags() & FLAG_DROP_ABLE) != 0;
    }

    /**
     * 是否不可单独解码的帧（多slice的非vcl帧）
     */
    public boolean isNotDecodeAble()  {
        return (mk_frame_get_flags() & FLAG_NOT_DECODE_ABLE) != 0;
    }

    // ==================== 便捷方法 ====================

    public boolean isValid() {
        return ptr != 0;
    }
}