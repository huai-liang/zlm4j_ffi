package com.sky.zlm4j.Util;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.nio.charset.StandardCharsets;

public class Util {

    public static MemorySegment writeCString(Arena arena, String str) {
        if (str == null) {
            return MemorySegment.NULL;
        }
        return arena.allocateFrom(str, StandardCharsets.UTF_8);
    }

    public static long utf8Length(String str) {
        return str == null ? 0 : str.getBytes(StandardCharsets.UTF_8).length;
    }

    private static final long DEFAULT_MAX = 4096;   // 默认 4KB
    private static final long EXTENDED_MAX = 65536; // 扩展 64KB
    public static String readCString(MemorySegment segment) {
        try {
            if (segment == null || segment.address() == 0) return null;
            // 先用默认大小尝试
            try {
                return segment.reinterpret(DEFAULT_MAX).getString(0, StandardCharsets.UTF_8);
            } catch (IndexOutOfBoundsException e) {
                // 字符串比预期长，使用扩展大小
                MemorySegment expanded = segment.reinterpret(EXTENDED_MAX);
                return expanded.getString(0, StandardCharsets.UTF_8);
            }
        } catch (Throwable e) {
            return null;
        }
    }
}
