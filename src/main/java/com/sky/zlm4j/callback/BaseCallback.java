package com.sky.zlm4j.callback;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

public interface BaseCallback {

    /**
     * 转换为 native upcall stub
     */
    default MemorySegment toUpcall(Arena arena) {
        return CallbackFactory.upcall(this, arena);
    }
}