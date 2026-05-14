package com.sky.zlm4j.structure;


import java.lang.foreign.*;
import static com.sky.zlm4j.core.ZLMediaKit.*;
import static com.sky.zlm4j.Util.Util.allocateString;
import static com.sky.zlm4j.Util.Util.readCString;

/**
 * MK_INI 结构体 - 完整的 Java FFI 实现
 */
public class MK_INI implements AutoCloseable {
    private final MemorySegment ptr;
    private final boolean isDefault;
    private final Arena arena;
    public MK_INI(MemorySegment ptr, boolean isDefault, Arena arena) {
        this.ptr = ptr;
        this.isDefault = isDefault;
        this.arena = arena;
    }

    public static MK_INI mk_ini_create() {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_ini_create.invoke();
            return new MK_INI(ptr, false, arena);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to create ini config", e);
        }
    }

    public static MK_INI mk_ini_default() {
        try {
            Arena arena = Arena.ofShared();
            MemorySegment ptr = (MemorySegment) mk_ini_default.invoke();
            return new MK_INI(ptr, true, arena);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to get default ini config", e);
        }
    }


    public MK_INI set(String key, String value) {
        try (Arena tempArena = Arena.ofConfined()) {
            mk_ini_set_option.invoke(ptr, allocateString(tempArena, key), allocateString(tempArena, value));
            return this;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to set option: " + key, e);
        }
    }

    public MK_INI setInt(String key, int value) {
        try (Arena tempArena = Arena.ofConfined()) {
            mk_ini_set_option_int.invoke(ptr, allocateString(tempArena, key), value);
            return this;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to set int option: " + key, e);
        }
    }

    public String get(String key) {
        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment keySegment = allocateString(tempArena, key);
            MemorySegment result = (MemorySegment) mk_ini_get_option.invoke(ptr, keySegment);
            return readCString(result);
        } catch (Throwable e) {
            return null;
        }
    }

    public Integer getInt(String key) {
        String value = get(key);
        if (value == null) return null;
        try { return Integer.parseInt(value); } catch (NumberFormatException e) { return null; }
    }

    public boolean delete(String key) {
        try (Arena tempArena = Arena.ofConfined()) {
            return (int) mk_ini_del_option.invoke(ptr, allocateString(tempArena, key)) == 1;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to delete option: " + key, e);
        }
    }
    public MK_INI loadFile(String filePath) {
        try (Arena tempArena = Arena.ofConfined()) {
            mk_ini_load_file.invoke(ptr, allocateString(tempArena, filePath));
            return this;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to load file: " + filePath, e);
        }
    }

    public void loadString(String content) {
        if (content == null || content.isEmpty()) {
            return;
        }

        try (Arena tempArena = Arena.ofConfined()) {
            MemorySegment contentSegment = allocateString(tempArena, content);
            mk_ini_load_string.invoke(ptr, contentSegment);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to load string", e);
        }
    }

//    public MK_INI loadDefault() {
//        String content = getDefaultConfigContent();
//        assert content != null;
//        if (!content.isEmpty()) {
//            loadString(content);
//        }
//        return this;
//    }

    public String dumpString() {
        try {
            MemorySegment result = (MemorySegment) mk_ini_dump_string.invoke(ptr);
            String content = readCString(result);
            if (result != null && result.address() != 0) {
                try { mk_free.invoke(result); } catch (Throwable e) {}
            }
            return content;
        } catch (Throwable e) {
            throw new RuntimeException("Failed to dump string", e);
        }
    }

    public void dumpFile(String filePath) {
        try (Arena tempArena = Arena.ofConfined()) {
            mk_ini_dump_file.invoke(ptr, allocateString(tempArena, filePath));
        } catch (Throwable e) {
            throw new RuntimeException("Failed to dump file: " + filePath, e);
        }
    }

    public MemorySegment getPointer() { return ptr; }
    public boolean isDefault() { return isDefault; }

    @Override
    public void close() {
        if (!isDefault && ptr != null && ptr.address() != 0) {
            try {
                mk_ini_release.invoke(ptr);
            } catch (Throwable _) {}
        }
        if (arena != null) {
            arena.close();
        }
    }

}