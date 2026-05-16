package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.Util.Util.readCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_FRAME {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    private final long ptr;

    // 帧标志位常量
    public static final int FLAG_IS_KEY = 1 << 0;           // 关键帧
    public static final int FLAG_IS_CONFIG = 1 << 1;        // 配置帧(sps/pps/vps等)
    public static final int FLAG_DROP_ABLE = 1 << 2;        // 可丢弃的帧(sei/aud)
    public static final int FLAG_NOT_DECODE_ABLE = 1 << 3;  // 不可单独解码的帧(多slice的非vcl帧)

    private MK_FRAME(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_FRAME of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_FRAME(ptr.address());
    }

    public static MK_FRAME of(long ptr) {
        return ptr == 0 ? null : new MK_FRAME(ptr);
    }

    public long getAddress() {
        return ptr;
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
    public static MK_FRAME create(int codecId, long dts, long pts,
                                  MemorySegment data, long size,
                                  IMKFrameDataRelease  cb, MemorySegment userData) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, data, size, cbSegment, userData);
        return of(result);
    }

    /**
     * 创建frame对象（带用户数据释放回调）
     */
    public static MK_FRAME create2(int codecId, long dts, long pts,
                                   MemorySegment data, long size,
                                   IMKFrameDataRelease cb, MemorySegment userData,
                                   IMKFreeUserDataCallBack userDataFree) throws Throwable {
        MemorySegment cbSegment = cb != null ? cb.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment freeSegment = userDataFree != null ? userDataFree.toUpcall(SHARED_ARENA) : MemorySegment.NULL;
        MemorySegment result = (MemorySegment) mk_frame_create2.invokeExact(codecId, dts, pts, data, size, cbSegment, userData, freeSegment);
        return of(result);
    }

    /**
     * 创建frame对象（自动拷贝数据）
     * @param codecId 编解码类型
     * @param dts 解码时间戳
     * @param pts 显示时间戳
     * @param data 数据字符串
     * @return frame对象
     */
    public static MK_FRAME createFromString(int codecId, long dts, long pts, String data) throws Throwable {
        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
        MemorySegment result = (MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, dataSegment, data.length(), MemorySegment.NULL, MemorySegment.NULL);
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
//    public static MK_FRAME createFromBytes(int codecId, long dts, long pts, byte[] data) throws Throwable {
//        MemorySegment dataSegment = SHARED_ARENA.allocateFrom(data);
//        MemorySegment result = (MemorySegment) mk_frame_create.invokeExact(codecId, dts, pts, dataSegment, data.length, MemorySegment.NULL, MemorySegment.NULL);
//        return of(result);
//    }

    /**
     * 减引用frame对象
     */
    public void unref() throws Throwable {
        mk_frame_unref.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 引用frame对象
     * @return 新的对象引用
     */
    public MK_FRAME ref() throws Throwable {
        MemorySegment result = (MemorySegment) mk_frame_ref.invokeExact(MemorySegment.ofAddress(ptr));
        return of(result);
    }

    // ==================== 帧信息获取 ====================

    /**
     * 获取frame编码codec类型
     */
    public int codecId() throws Throwable {
        return (int) mk_frame_codec_id.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取帧编码codec名称
     */
    public String codecName() throws Throwable {
        MemorySegment result = (MemorySegment) mk_frame_codec_name.invokeExact(MemorySegment.ofAddress(ptr));
        return result != null ? readCString(result) : null;
    }

    /**
     * 帧是否为视频
     * @return 1:视频, 0:音频
     */
    public int isVideo() throws Throwable {
        return (int) mk_frame_is_video.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取帧数据指针
     */
    public MemorySegment getData() throws Throwable {
        return (MemorySegment) mk_frame_get_data.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取帧数据指针长度
     */
    public long getDataSize() throws Throwable {
        return (long) mk_frame_get_data_size.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取帧数据字符串
     */
    public String getDataString() throws Throwable {
        MemorySegment data = getData();
        long size = getDataSize();
        if (data == null || size == 0) return null;
        return data.getString(0);
    }

    /**
     * 获取帧数据字节数组
     */
//    public byte[] getDataBytes() throws Throwable {
//        MemorySegment data = getData();
//        long size = getDataSize();
//        if (data == null || size == 0) return new byte[0];
//        return data.toArray(new byte[(int) size]);
//    }

    /**
     * 返回帧数据前缀长度
     * 譬如H264/H265前缀一般是0x00 00 00 01，本函数返回4
     */
    public long getDataPrefixSize() throws Throwable {
        return (long) mk_frame_get_data_prefix_size.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取解码时间戳，单位毫秒
     */
    public long getDts() throws Throwable {
        return (long) mk_frame_get_dts.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取显示时间戳，单位毫秒
     */
    public long getPts() throws Throwable {
        return (long) mk_frame_get_pts.invokeExact(MemorySegment.ofAddress(ptr));
    }

    /**
     * 获取帧标志位
     */
    public int getFlags() throws Throwable {
        return (int) mk_frame_get_flags.invokeExact(MemorySegment.ofAddress(ptr));
    }

    // ==================== 标志位判断便捷方法 ====================

    /**
     * 是否为关键帧
     */
    public boolean isKeyFrame() throws Throwable {
        return (getFlags() & FLAG_IS_KEY) != 0;
    }

    /**
     * 是否为配置帧（sps/pps/vps等）
     */
    public boolean isConfigFrame() throws Throwable {
        return (getFlags() & FLAG_IS_CONFIG) != 0;
    }

    /**
     * 是否可丢弃的帧（sei/aud）
     */
    public boolean isDropAble() throws Throwable {
        return (getFlags() & FLAG_DROP_ABLE) != 0;
    }

    /**
     * 是否不可单独解码的帧（多slice的非vcl帧）
     */
    public boolean isNotDecodeAble() throws Throwable {
        return (getFlags() & FLAG_NOT_DECODE_ABLE) != 0;
    }

    // ==================== 便捷方法 ====================

    public boolean isValid() {
        return ptr != 0;
    }
}