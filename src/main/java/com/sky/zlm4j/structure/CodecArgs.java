package com.sky.zlm4j.structure;

import java.lang.foreign.*;

import static java.lang.foreign.ValueLayout.JAVA_INT;

public class CodecArgs {

    // 联合体的内存布局
    private static final StructLayout VIDEO_LAYOUT = MemoryLayout.structLayout(
            JAVA_INT.withName("width"),
            JAVA_INT.withName("height"),
            JAVA_INT.withName("fps")
    );

    private static final StructLayout AUDIO_LAYOUT = MemoryLayout.structLayout(
            JAVA_INT.withName("channels"),
            JAVA_INT.withName("sample_rate")
    );

    // 使用最大的布局作为联合体大小
    private static final UnionLayout UNION_LAYOUT = MemoryLayout.unionLayout(
            VIDEO_LAYOUT,
            AUDIO_LAYOUT
    );

    private final int codecType; // 0: video, 1: audio
    private final int width;
    private final int height;
    private final int fps;
    private final int channels;
    private final int sampleRate;

    private CodecArgs(Builder builder) {
        this.codecType = builder.codecType;
        this.width = builder.width;
        this.height = builder.height;
        this.fps = builder.fps;
        this.channels = builder.channels;
        this.sampleRate = builder.sampleRate;
    }

    public MemorySegment getPointer(Arena arena) {
        MemorySegment segment = arena.allocate(UNION_LAYOUT);

        if (codecType == 0) { // video
            segment.set(JAVA_INT, 0, width);
            segment.set(JAVA_INT, 4, height);
            segment.set(JAVA_INT, 8, fps);
        } else { // audio
            segment.set(JAVA_INT, 0, channels);
            segment.set(JAVA_INT, 4, sampleRate);
        }

        return segment;
    }

    public static class Builder {
        private int codecType;
        private int width;
        private int height;
        private int fps;
        private int channels;
        private int sampleRate;

        public Builder video(int width, int height, int fps) {
            this.codecType = 0;
            this.width = width;
            this.height = height;
            this.fps = fps;
            return this;
        }

        public Builder audio(int channels, int sampleRate) {
            this.codecType = 1;
            this.channels = channels;
            this.sampleRate = sampleRate;
            return this;
        }

        public CodecArgs build() {
            return new CodecArgs(this);
        }
    }
}