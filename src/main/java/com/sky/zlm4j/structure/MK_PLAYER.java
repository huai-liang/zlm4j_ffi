package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;

import static com.sky.zlm4j.Util.Util.writeCString;
import static com.sky.zlm4j.core.ZLMediaKit.*;


/**
 * 负责管理播放器的生命周期和基本操作
 */
public final class MK_PLAYER extends  Struct<MK_PLAYER> {


    private MK_PLAYER(long ptr) {
        super(ptr);
    }

    public static MK_PLAYER of(MemorySegment ptr) {
        return of(ptr, MK_PLAYER::new);
    }

    public static MK_PLAYER of(long ptr) {
        return of(ptr, MK_PLAYER::new);
    }

    /**
     * 创建一个新的播放器实例
     *
     * @return 播放器实例
     * @throws IllegalStateException 如果创建失败
     */
    public static MK_PLAYER mk_player_create() {
        try {
            MemorySegment ptr = (MemorySegment) mk_player_create.invokeExact();
            return new MK_PLAYER(ptr.address());
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to create player", e);
        }
    }

    /**
     * 设置播放器选项
     *
     * @param key   选项键
     * @param value 选项值
     * @return 当前播放器实例，支持链式调用
     * @throws IllegalStateException 如果播放器已关闭或操作失败
     */
    public MK_PLAYER mk_player_set_option(String key, String value) {
        try {
            mk_player_set_option.invokeExact(MemorySegment.ofAddress(ptr),
                    writeCString(SHARED_ARENA, key),
                    writeCString(SHARED_ARENA, value));
        } catch (Throwable ex) {
            throw new RuntimeException(ex);
        }

        return this;
    }

    /**
     * 开始播放指定 URL
     *
     * @param url 媒体流地址
     * @throws IllegalStateException 如果播放器已关闭或播放失败
     */
    public void mk_player_play(String url) {
        try (Arena tempArena = Arena.ofConfined()) {
            mk_player_play.invokeExact(MemorySegment.ofAddress(ptr), writeCString(tempArena, url));
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to start play: " + url, e);
        }
    }

    /**
     * 暂停/恢复播放
     *
     * @param pause true 暂停，false 恢复
     * @throws IllegalStateException 如果播放器已关闭或操作失败
     */
    public void mk_player_pause(boolean pause) {
        try {
            mk_player_pause.invokeExact(MemorySegment.ofAddress(ptr), pause ? 1 : 0);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to pause/resume", e);
        }
    }

    /**
     * 设置播放速度
     *
     * @param speed 播放速度（倍速），范围通常为 0.5 - 2.0
     * @throws IllegalArgumentException 如果 speed 无效
     * @throws IllegalStateException    如果播放器已关闭或操作失败
     */
    public void mk_player_speed(float speed)  {
        try {
            mk_player_speed.invokeExact(MemorySegment.ofAddress(ptr), speed);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * 按比例跳转
     *
     * @param progress 进度比例，范围 [0.0, 1.0]
     * @throws IllegalArgumentException 如果 progress 无效
     * @throws IllegalStateException    如果播放器已关闭或操作失败
     */
    public void mk_player_seekto(float progress)  {
        try {
            mk_player_seekto.invokeExact(MemorySegment.ofAddress(ptr), progress);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * 按绝对时间跳转（秒）
     *
     * @param seconds 目标时间（秒）
     * @throws IllegalArgumentException 如果 seconds 为负数
     * @throws IllegalStateException    如果播放器已关闭或操作失败
     */
    public void mk_player_seekto_pos(int seconds)  {
        try {
            mk_player_seekto_pos.invokeExact(MemorySegment.ofAddress(ptr), seconds);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * 获取媒体总时长（秒）
     *
     * @return 总时长（秒），失败时返回 0
     */
    public float mk_player_duration()  {
        try {
            return (float) mk_player_duration.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * 获取当前播放进度（比例）
     *
     * @return 进度比例 [0.0, 1.0]，失败时返回 0
     */
    public float mk_player_progress()  {
        try {
            return (float) mk_player_progress.invokeExact(ptr);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * 获取当前播放时间（秒）
     *
     * @return 当前时间（秒），失败时返回 0
     */
    public int invokeExact()  {
        try {
            return (int) mk_player_progress_pos.invokeExact(MemorySegment.ofAddress(ptr));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * 获取丢包率
     *
     * @param video true 获取视频流丢包率，false 获取音频流丢包率
     * @return 丢包率，失败时返回 0
     */
    public float mk_player_loss_rate(boolean video)  {
        try {
            return (float) mk_player_loss_rate.invokeExact(ptr, video ? 0 : 1);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }


}