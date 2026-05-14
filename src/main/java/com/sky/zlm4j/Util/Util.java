package com.sky.zlm4j.Util;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.nio.charset.StandardCharsets;

public class Util {

    public static MemorySegment allocateString(Arena arena, String str) {
        if (str == null) return MemorySegment.NULL;
        return arena.allocateFrom(str + "\0", StandardCharsets.UTF_8);
    }
    public static String readCString(MemorySegment segment) {
        if (segment == null || segment.address() == 0) {
            return null;
        }
        try {
            return segment.getString(0, StandardCharsets.UTF_8);
        } catch (IndexOutOfBoundsException e) {
            return "";
        }
    }
}
