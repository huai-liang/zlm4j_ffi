package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;

import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.Util.Util.allocateString;

/**
 * 负责管理播放器的生命周期和基本操作
 */
public final class MK_PLAYER implements AutoCloseable {
    private final MemorySegment ptr;
    private final Arena playerArena;
    private volatile boolean closed = false;

    // 私有构造器，禁止外部直接实例化
    private MK_PLAYER(MemorySegment ptr, Arena arena) {
        this.ptr = Objects.requireNonNull(ptr, "Player pointer cannot be null");
        this.playerArena = Objects.requireNonNull(arena, "Arena cannot be null");
    }

    /**
     * 创建一个新的播放器实例
     *
     * @return 播放器实例
     * @throws IllegalStateException 如果创建失败
     */
    public static MK_PLAYER mk_player_create() {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_player_create.invoke();
            return new MK_PLAYER(ptr, arena);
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
    public MK_PLAYER setOption(String key, String value) {
        checkNotClosed();
        try (Arena tempArena = Arena.ofConfined()) {
            mk_player_set_option.invoke(ptr,
                    allocateString(tempArena, key),
                    allocateString(tempArena, value));
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to set player option: " + key, e);
        }
        return this;
    }

    /**
     * 开始播放指定 URL
     *
     * @param url 媒体流地址
     * @throws IllegalStateException 如果播放器已关闭或播放失败
     */
    public void play(String url) {
        checkNotClosed();
        Objects.requireNonNull(url, "URL cannot be null");
        try (Arena tempArena = Arena.ofConfined()) {
            mk_player_play.invoke(ptr, allocateString(tempArena, url));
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
    public void setPaused(boolean pause) {
        checkNotClosed();
        try {
            mk_player_pause.invoke(ptr, pause ? 1 : 0);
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
    public void setSpeed(float speed) {
        if (speed <= 0) {
            throw new IllegalArgumentException("Speed must be positive, got: " + speed);
        }
        checkNotClosed();
        try {
            mk_player_speed.invoke(ptr, speed);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to set speed: " + speed, e);
        }
    }

    /**
     * 按比例跳转
     *
     * @param progress 进度比例，范围 [0.0, 1.0]
     * @throws IllegalArgumentException 如果 progress 无效
     * @throws IllegalStateException    如果播放器已关闭或操作失败
     */
    public void seekTo(float progress) {
        if (progress < 0 || progress > 1.0f) {
            throw new IllegalArgumentException("Progress must be between 0 and 1, got: " + progress);
        }
        checkNotClosed();
        try {
            mk_player_seekto.invoke(ptr, progress);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to seek to progress: " + progress, e);
        }
    }

    /**
     * 按绝对时间跳转（秒）
     *
     * @param seconds 目标时间（秒）
     * @throws IllegalArgumentException 如果 seconds 为负数
     * @throws IllegalStateException    如果播放器已关闭或操作失败
     */
    public void seekToPos(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("Seconds cannot be negative: " + seconds);
        }
        checkNotClosed();
        try {
            mk_player_seekto_pos.invoke(ptr, seconds);
        } catch (Throwable e) {
            throw new IllegalStateException("Failed to seek to position: " + seconds, e);
        }
    }

    /**
     * 获取媒体总时长（秒）
     *
     * @return 总时长（秒），失败时返回 0
     */
    public float getDuration() {
        if (closed) return 0;
        try {
            return (float) mk_player_duration.invoke(ptr);
        } catch (Throwable e) {
            return 0f;
        }
    }

    /**
     * 获取当前播放进度（比例）
     *
     * @return 进度比例 [0.0, 1.0]，失败时返回 0
     */
    public float getProgress() {
        if (closed) return 0;
        try {
            return (float) mk_player_progress.invoke(ptr);
        } catch (Throwable e) {
            return 0f;
        }
    }

    /**
     * 获取当前播放时间（秒）
     *
     * @return 当前时间（秒），失败时返回 0
     */
    public int getProgressPos() {
        if (closed) return 0;
        try {
            return (int) mk_player_progress_pos.invoke(ptr);
        } catch (Throwable e) {
            return 0;
        }
    }

    /**
     * 获取丢包率
     *
     * @param video true 获取视频流丢包率，false 获取音频流丢包率
     * @return 丢包率，失败时返回 0
     */
    public float getLossRate(boolean video) {
        if (closed) return 0;
        try {
            return (float) mk_player_loss_rate.invoke(ptr, video ? 0 : 1);
        } catch (Throwable e) {
            return 0f;
        }
    }

    /**
     * 检查播放器是否已关闭
     *
     * @return true 表示已关闭
     */
    public boolean isClosed() {
        return closed;
    }

    /**
     * 释放播放器资源
     */
    @Override
    public void close() {
        if (closed) return;
        closed = true;
        playerArena.close();
    }

    /**
     * 获取原生指针（仅供内部使用）
     *
     * @return 原生 MemorySegment 指针
     */
    public MemorySegment getPointer() {
        return ptr;
    }

    // 检查播放器是否已关闭
    private void checkNotClosed() {
        if (closed) {
            throw new IllegalStateException("Player has already been closed");
        }
    }
}