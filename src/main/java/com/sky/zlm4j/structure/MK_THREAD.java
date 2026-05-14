package com.sky.zlm4j.structure;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

public class MK_THREAD {
    private final MemorySegment ptr;
    private final Arena sharedArena;
    public MemorySegment getPointer() { return ptr; }
    public MK_THREAD(MemorySegment threadPtr, Arena sharedArena) {
        this.ptr = threadPtr;
        this.sharedArena = sharedArena;
    }


}
