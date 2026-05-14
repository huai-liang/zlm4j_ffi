//package com.sky.zlm4j.core;
//
//import com.sky.zlm4j.structure.MK_INI;
//
//import java.io.*;
//import java.lang.foreign.*;
//import java.lang.invoke.MethodHandle;
//import java.lang.invoke.MethodHandles;
//import java.lang.invoke.MethodType;
//import java.net.URISyntaxException;
//import java.net.URL;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.concurrent.atomic.AtomicBoolean;
//
//import static com.sky.zlm4j.core.Init_Env.getDefaultConfigContent;
//import static com.sky.zlm4j.core.Init_Env.loadLibrary;
//
//public class ZLMediaKitAPI {
//
//    private static final Linker linker = Linker.nativeLinker();
//    private static SymbolLookup libLookup;
//    private static boolean initialized = false;
//
//    // ==================== 常量定义 ====================
//
//    public static final int LOG_CONSOLE = 1 << 0;
//    public static final int LOG_FILE = 1 << 1;
//
//
//    // ==================== 动态库加载 ====================
//
//    static {
//        loadLibrary();
//        libLookup = SymbolLookup.loaderLookup();
//        verifySymbols();
//        initFunctionHandles();
//    }
//
//    private static void verifySymbols() {
//        String[] requiredSymbols = {
//                "mk_ini_create", "mk_ini_default", "mk_ini_release", "mk_ini_set_option",
//                "mk_ini_set_option_int", "mk_ini_get_option", "mk_ini_load_file", "mk_ini_load_string",
//                "mk_ini_dump_string", "mk_ini_dump_file", "mk_ini_del_option", "mk_free",
//                "mk_http_server_start", "mk_rtsp_server_start", "mk_rtmp_server_start",
//                "mk_stop_all_server", "mk_env_init2",
//                "mk_player_create", "mk_player_release", "mk_player_set_option", "mk_player_play",
//                "mk_player_pause", "mk_player_speed", "mk_player_seekto", "mk_player_seekto_pos",
//                "mk_player_duration", "mk_player_progress", "mk_player_progress_pos", "mk_player_loss_rate",
//                "mk_player_set_on_result2", "mk_player_set_on_shutdown2",
//                "mk_proxy_player_create4", "mk_proxy_player_release", "mk_proxy_player_set_option",
//                "mk_proxy_player_play", "mk_proxy_player_set_on_close2", "mk_proxy_player_set_on_play_result",
//                "mk_proxy_player_total_reader_count"
//        };
//
//        for (String symbol : requiredSymbols) {
//            if (libLookup.find(symbol).isEmpty()) {
//                System.err.println("Warning: Symbol not found: " + symbol);
//            } else {
//                System.out.println("Found symbol: " + symbol);
//            }
//        }
//    }
//
//    // ==================== 函数句柄定义 ====================
//    private static MethodHandle MK_INI_CREATE;
//    private static MethodHandle MK_INI_DEFAULT;
//    private static MethodHandle MK_INI_RELEASE;
//    private static MethodHandle MK_INI_SET_OPTION;
//    private static MethodHandle MK_INI_SET_OPTION_INT;
//    private static MethodHandle MK_INI_GET_OPTION;
//    private static MethodHandle MK_INI_LOAD_FILE;
//    private static MethodHandle MK_INI_LOAD_STRING;
//    private static MethodHandle MK_INI_DUMP_STRING;
//    private static MethodHandle MK_INI_DUMP_FILE;
//    private static MethodHandle MK_INI_DEL_OPTION;
//    private static MethodHandle MK_FREE;
//    private static MethodHandle MK_HTTP_SERVER_START;
//    private static MethodHandle MK_RTSP_SERVER_START;
//    private static MethodHandle MK_RTMP_SERVER_START;
//    private static MethodHandle MK_STOP_ALL_SERVER;
//    private static MethodHandle MK_ENV_INIT2;
//
//    // Player 相关
//    private static MethodHandle MK_PLAYER_CREATE;
//    private static MethodHandle MK_PLAYER_RELEASE;
//    private static MethodHandle MK_PLAYER_SET_OPTION;
//    private static MethodHandle MK_PLAYER_PLAY;
//    private static MethodHandle MK_PLAYER_PAUSE;
//    private static MethodHandle MK_PLAYER_SPEED;
//    private static MethodHandle MK_PLAYER_SEEKTO;
//    private static MethodHandle MK_PLAYER_SEEKTO_POS;
//    private static MethodHandle MK_PLAYER_DURATION;
//    private static MethodHandle MK_PLAYER_PROGRESS;
//    private static MethodHandle MK_PLAYER_PROGRESS_POS;
//    private static MethodHandle MK_PLAYER_LOSS_RATE;
//    private static MethodHandle MK_PLAYER_SET_ON_RESULT;
//    private static MethodHandle MK_PLAYER_SET_ON_SHUTDOWN;
//
//    // ProxyPlayer 相关
//    private static MethodHandle MK_PROXY_PLAYER_CREATE4;
//    private static MethodHandle MK_PROXY_PLAYER_RELEASE;
//    private static MethodHandle MK_PROXY_PLAYER_SET_OPTION;
//    private static MethodHandle MK_PROXY_PLAYER_PLAY;
//    private static MethodHandle MK_PROXY_PLAYER_SET_ON_CLOSE2;
//    private static MethodHandle MK_PROXY_PLAYER_SET_ON_PLAY_RESULT;
//    private static MethodHandle MK_PROXY_PLAYER_TOTAL_READER_COUNT;
//
//    private static void initFunctionHandles() {
//        try {
//            // 原有函数
//            MK_INI_CREATE = downcall("mk_ini_create", FunctionDescriptor.of(ValueLayout.ADDRESS));
//            MK_INI_DEFAULT = downcall("mk_ini_default", FunctionDescriptor.of(ValueLayout.ADDRESS));
//            MK_INI_RELEASE = downcall("mk_ini_release", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
//            MK_INI_SET_OPTION = downcall("mk_ini_set_option", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_INI_SET_OPTION_INT = downcall("mk_ini_set_option_int", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT));
//            MK_INI_GET_OPTION = downcall("mk_ini_get_option", FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_INI_LOAD_FILE = downcall("mk_ini_load_file", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_INI_LOAD_STRING = downcall("mk_ini_load_string", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_INI_DUMP_STRING = downcall("mk_ini_dump_string", FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_INI_DUMP_FILE = downcall("mk_ini_dump_file", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_INI_DEL_OPTION = downcall("mk_ini_del_option", FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_FREE = downcall("mk_free", FunctionDescriptor.ofVoid());
//            MK_HTTP_SERVER_START = downcall("mk_http_server_start", FunctionDescriptor.of(ValueLayout.JAVA_SHORT, ValueLayout.JAVA_SHORT, ValueLayout.JAVA_INT));
//            MK_RTSP_SERVER_START = downcall("mk_rtsp_server_start", FunctionDescriptor.of(ValueLayout.JAVA_SHORT, ValueLayout.JAVA_SHORT, ValueLayout.JAVA_INT));
//            MK_RTMP_SERVER_START = downcall("mk_rtmp_server_start", FunctionDescriptor.of(ValueLayout.JAVA_SHORT, ValueLayout.JAVA_SHORT, ValueLayout.JAVA_INT));
//            MK_STOP_ALL_SERVER = downcall("mk_stop_all_server", FunctionDescriptor.ofVoid());
//            MK_ENV_INIT2 = downcall("mk_env_init2", FunctionDescriptor.ofVoid(
//                    ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.ADDRESS,
//                    ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT,
//                    ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//
//            // Player
//            MK_PLAYER_CREATE = downcall("mk_player_create", FunctionDescriptor.of(ValueLayout.ADDRESS));
//            MK_PLAYER_RELEASE = downcall("mk_player_release", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
//            MK_PLAYER_SET_OPTION = downcall("mk_player_set_option", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_PLAYER_PLAY = downcall("mk_player_play", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_PLAYER_PAUSE = downcall("mk_player_pause", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.JAVA_INT));
//            MK_PLAYER_SPEED = downcall("mk_player_speed", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.JAVA_FLOAT));
//            MK_PLAYER_SEEKTO = downcall("mk_player_seekto", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.JAVA_FLOAT));
//            MK_PLAYER_SEEKTO_POS = downcall("mk_player_seekto_pos", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.JAVA_INT));
//            MK_PLAYER_DURATION = downcall("mk_player_duration", FunctionDescriptor.of(ValueLayout.JAVA_FLOAT, ValueLayout.ADDRESS));
//            MK_PLAYER_PROGRESS = downcall("mk_player_progress", FunctionDescriptor.of(ValueLayout.JAVA_FLOAT, ValueLayout.ADDRESS));
//            MK_PLAYER_PROGRESS_POS = downcall("mk_player_progress_pos", FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS));
//            MK_PLAYER_LOSS_RATE = downcall("mk_player_loss_rate", FunctionDescriptor.of(ValueLayout.JAVA_FLOAT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT));
//            MK_PLAYER_SET_ON_RESULT = downcall("mk_player_set_on_result2", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_PLAYER_SET_ON_SHUTDOWN = downcall("mk_player_set_on_shutdown2", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//
//            // ProxyPlayer
//            try {
//                MK_PROXY_PLAYER_CREATE4 = downcall("mk_proxy_player_create4",
//                        FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS,
//                                ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT));
//                System.out.println("Using mk_proxy_player_create4 with standard signature");
//            } catch (Exception e) {
//                System.err.println("Failed to load mk_proxy_player_create4: " + e.getMessage());
//                throw e;
//            }
//
//            MK_PROXY_PLAYER_RELEASE = downcall("mk_proxy_player_release", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
//            MK_PROXY_PLAYER_SET_OPTION = downcall("mk_proxy_player_set_option", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_PROXY_PLAYER_PLAY = downcall("mk_proxy_player_play", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_PROXY_PLAYER_SET_ON_CLOSE2 = downcall("mk_proxy_player_set_on_close2", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_PROXY_PLAYER_SET_ON_PLAY_RESULT = downcall("mk_proxy_player_set_on_play_result", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
//            MK_PROXY_PLAYER_TOTAL_READER_COUNT = downcall("mk_proxy_player_total_reader_count", FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS));
//
//        } catch (Throwable e) {
//            throw new RuntimeException("Failed to initialize function handles", e);
//        }
//    }
//
//    private static MethodHandle downcall(String name, FunctionDescriptor descriptor) {
//        return linker.downcallHandle(findOrThrow(name), descriptor);
//    }
//
//    private static MemorySegment findOrThrow(String name) {
//        return libLookup.find(name)
//                .orElseThrow(() -> new RuntimeException("Symbol not found: " + name));
//    }
//
//    // ==================== 辅助方法 ====================
//
//    private static String readCString(MemorySegment segment) {
//        if (segment == null || segment.address() == 0) {
//            return null;
//        }
//        try {
//            return segment.getString(0, StandardCharsets.UTF_8);
//        } catch (IndexOutOfBoundsException e) {
//            return "";
//        }
//    }
//
//    private static MemorySegment allocateString(Arena arena, String str) {
//        if (str == null) return MemorySegment.NULL;
//        return arena.allocateFrom(str + "\0", StandardCharsets.UTF_8);
//    }
//
//    // ==================== IniConfig 类 ====================
//
//    public static class IniConfig implements AutoCloseable {
//        private final MemorySegment ptr;
//        private final boolean isDefault;
//        private final Arena arena;
//
//        private IniConfig(MemorySegment ptr, boolean isDefault, Arena arena) {
//            this.ptr = ptr;
//            this.isDefault = isDefault;
//            this.arena = arena;
//        }
//
//        public static IniConfig create() {
//            try {
//                Arena arena = Arena.ofShared();
//                MemorySegment ptr = (MemorySegment) MK_INI_CREATE.invoke();
//                return new IniConfig(ptr, false, arena);
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to create ini config", e);
//            }
//        }
//
//        public static IniConfig getDefault() {
//            try {
//                Arena arena = Arena.ofShared();
//                MemorySegment ptr = (MemorySegment) MK_INI_DEFAULT.invoke();
//                return new IniConfig(ptr, true, arena);
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to get default ini config", e);
//            }
//        }
//
//        public IniConfig set(String key, String value) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_INI_SET_OPTION.invoke(ptr, allocateString(tempArena, key), allocateString(tempArena, value));
//                return this;
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to set option: " + key, e);
//            }
//        }
//
//        public IniConfig setInt(String key, int value) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_INI_SET_OPTION_INT.invoke(ptr, allocateString(tempArena, key), value);
//                return this;
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to set int option: " + key, e);
//            }
//        }
//
//        public String get(String key) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MemorySegment keySegment = allocateString(tempArena, key);
//                MemorySegment result = (MemorySegment) MK_INI_GET_OPTION.invoke(ptr, keySegment);
//                return readCString(result);
//            } catch (Throwable e) {
//                return null;
//            }
//        }
//
//        public Integer getInt(String key) {
//            String value = get(key);
//            if (value == null) return null;
//            try { return Integer.parseInt(value); } catch (NumberFormatException e) { return null; }
//        }
//
//        public boolean delete(String key) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                return (int) MK_INI_DEL_OPTION.invoke(ptr, allocateString(tempArena, key)) == 1;
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to delete option: " + key, e);
//            }
//        }
//
//        public IniConfig loadFile(String filePath) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_INI_LOAD_FILE.invoke(ptr, allocateString(tempArena, filePath));
//                return this;
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to load file: " + filePath, e);
//            }
//        }
//
//        public IniConfig loadString(String content) {
//            if (content == null || content.isEmpty()) {
//                return this;
//            }
//
//            try (Arena tempArena = Arena.ofConfined()) {
//                MemorySegment contentSegment = allocateString(tempArena, content);
//                MK_INI_LOAD_STRING.invoke(ptr, contentSegment);
//                return this;
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to load string", e);
//            }
//        }
//
//        public IniConfig loadDefault() {
//            String content = getDefaultConfigContent();
//            if (!content.isEmpty()) {
//                loadString(content);
//            }
//            return this;
//        }
//
//        public String dumpString() {
//            try {
//                MemorySegment result = (MemorySegment) MK_INI_DUMP_STRING.invoke(ptr);
//                String content = readCString(result);
//                if (result != null && result.address() != 0) {
//                    try { MK_FREE.invoke(result); } catch (Throwable e) {}
//                }
//                return content;
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to dump string", e);
//            }
//        }
//
//        public void dumpFile(String filePath) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_INI_DUMP_FILE.invoke(ptr, allocateString(tempArena, filePath));
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to dump file: " + filePath, e);
//            }
//        }
//
//        public MemorySegment getPointer() { return ptr; }
//        public boolean isDefault() { return isDefault; }
//
//        @Override
//        public void close() {
//            if (!isDefault && ptr != null && ptr.address() != 0) {
//                try {
//                    MK_INI_RELEASE.invoke(ptr);
//                } catch (Throwable e) {}
//            }
//            if (arena != null) {
//                arena.close();
//            }
//        }
//    }
//
//    // ==================== 回调接口定义 ====================
//
//    @FunctionalInterface
//    public interface OnPlayEvent {
//        void onEvent(int errCode, String errMsg, List<TrackInfo> tracks);
//    }
//
//    @FunctionalInterface
//    public interface OnShutdownEvent {
//        void onShutdown(int errCode, String errMsg);
//    }
//
//    @FunctionalInterface
//    public interface OnProxyPlayerEvent {
//        void onEvent(int errCode, String what, int sysErr);
//    }
//
//    // ==================== TrackInfo 类 ====================
//
//    public static class TrackInfo {
//        public final int codecId;
//        public final boolean isVideo;
//        public int videoWidth;
//        public int videoHeight;
//        public int audioSampleRate;
//        public int audioChannels;
//
//        public TrackInfo(int codecId, boolean isVideo) {
//            this.codecId = codecId;
//            this.isVideo = isVideo;
//        }
//
//        @Override
//        public String toString() {
//            if (isVideo) {
//                return String.format("Video[codec=%d, %dx%d]", codecId, videoWidth, videoHeight);
//            } else {
//                return String.format("Audio[codec=%d, %dHz, %dch]", codecId, audioSampleRate, audioChannels);
//            }
//        }
//    }
//
//    // ==================== Player 类 ====================
//
//    public static class Player implements AutoCloseable {
//        private final MemorySegment ptr;
//        private final Arena playerArena;
//        private OnPlayEvent onResultCallback;
//        private OnShutdownEvent onShutdownCallback;
//        private MemorySegment resultUpcallStub;
//        private MemorySegment shutdownUpcallStub;
//
//        private Player(MemorySegment ptr, Arena arena) {
//            this.ptr = ptr;
//            this.playerArena = arena;
//        }
//
//        public static Player create() {
//            try {
//                Arena arena = Arena.ofShared();
//                MemorySegment ptr = (MemorySegment) MK_PLAYER_CREATE.invoke();
//                return new Player(ptr, arena);
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to create player", e);
//            }
//        }
//
//        public Player setOption(String key, String value) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_PLAYER_SET_OPTION.invoke(ptr, allocateString(tempArena, key), allocateString(tempArena, value));
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to set player option", e);
//            }
//            return this;
//        }
//
//        public void play(String url) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_PLAYER_PLAY.invoke(ptr, allocateString(tempArena, url));
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to start play", e);
//            }
//        }
//
//        public void pause(boolean pause) {
//            try {
//                MK_PLAYER_PAUSE.invoke(ptr, pause ? 1 : 0);
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to pause/resume", e);
//            }
//        }
//
//        public void speed(float speed) {
//            try {
//                MK_PLAYER_SPEED.invoke(ptr, speed);
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to set speed", e);
//            }
//        }
//
//        public void seekTo(float progress) {
//            try {
//                MK_PLAYER_SEEKTO.invoke(ptr, progress);
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to seek", e);
//            }
//        }
//
//        public void seekToPos(int seconds) {
//            try {
//                MK_PLAYER_SEEKTO_POS.invoke(ptr, seconds);
//            } catch (Throwable e) {
//                throw new RuntimeException("Failed to seek", e);
//            }
//        }
//
//        public float getDuration() {
//            try {
//                return (float) MK_PLAYER_DURATION.invoke(ptr);
//            } catch (Throwable e) {
//                return 0;
//            }
//        }
//
//        public float getProgress() {
//            try {
//                return (float) MK_PLAYER_PROGRESS.invoke(ptr);
//            } catch (Throwable e) {
//                return 0;
//            }
//        }
//
//        public int getProgressPos() {
//            try {
//                return (int) MK_PLAYER_PROGRESS_POS.invoke(ptr);
//            } catch (Throwable e) {
//                return 0;
//            }
//        }
//
//        public float getLossRate(boolean video) {
//            try {
//                return (float) MK_PLAYER_LOSS_RATE.invoke(ptr, video ? 0 : 1);
//            } catch (Throwable e) {
//                return 0;
//            }
//        }
//
//        public void setOnResult(OnPlayEvent callback) {
//            this.onResultCallback = callback;
//            installPlayEventCallback(true);
//        }
//
//        public void setOnShutdown(OnShutdownEvent callback) {
//            this.onShutdownCallback = callback;
//            installPlayEventCallback(false);
//        }
//
//        private void installPlayEventCallback(boolean isResult) {
//            try {
//                if (isResult) {
//                    FunctionDescriptor descriptor = FunctionDescriptor.ofVoid(
//                            ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.ADDRESS,
//                            ValueLayout.ADDRESS, ValueLayout.JAVA_INT);
//
//                    MethodHandle handle = MethodHandles.lookup().findVirtual(Player.class, "onResultUpcall",
//                            MethodType.methodType(void.class, MemorySegment.class, int.class,
//                                    MemorySegment.class, MemorySegment.class, int.class));
//                    handle = handle.bindTo(this);
//                    resultUpcallStub = Linker.nativeLinker().upcallStub(handle, descriptor, playerArena);
//                    MK_PLAYER_SET_ON_RESULT.invoke(ptr, resultUpcallStub, MemorySegment.NULL, MemorySegment.NULL);
//                } else {
//                    FunctionDescriptor descriptor = FunctionDescriptor.ofVoid(
//                            ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.ADDRESS);
//
//                    MethodHandle handle = MethodHandles.lookup().findVirtual(Player.class, "onShutdownUpcall",
//                            MethodType.methodType(void.class, MemorySegment.class, int.class, MemorySegment.class));
//                    handle = handle.bindTo(this);
//                    shutdownUpcallStub = Linker.nativeLinker().upcallStub(handle, descriptor, playerArena);
//                    MK_PLAYER_SET_ON_SHUTDOWN.invoke(ptr, shutdownUpcallStub, MemorySegment.NULL, MemorySegment.NULL);
//                }
//            } catch (Throwable e) {
//                System.err.println("Failed to set player callback: " + e.getMessage());
//            }
//        }
//
//        @SuppressWarnings("unused")
//        private void onResultUpcall(MemorySegment userData, int errCode, MemorySegment errMsgPtr,
//                                    MemorySegment tracksPtr, int trackCount) {
//            String errMsg = readCString(errMsgPtr);
//            List<TrackInfo> tracks = new ArrayList<>();
//            if (onResultCallback != null) {
//                onResultCallback.onEvent(errCode, errMsg, tracks);
//            }
//        }
//
//        @SuppressWarnings("unused")
//        private void onShutdownUpcall(MemorySegment userData, int errCode, MemorySegment errMsgPtr) {
//            String errMsg = readCString(errMsgPtr);
//            if (onShutdownCallback != null) {
//                onShutdownCallback.onShutdown(errCode, errMsg);
//            }
//        }
//
//        public MemorySegment getPointer() { return ptr; }
//
//        @Override
//        public void close() {
//            try {
//                MK_PLAYER_RELEASE.invoke(ptr);
//            } catch (Throwable e) {
//                // ignore
//            }
//            if (playerArena != null) {
//                playerArena.close();
//            }
//        }
//    }
//
//    // ==================== ProxyPlayer 类 - 修复 WrongThreadException ====================
//
//    public static class ProxyPlayer implements AutoCloseable {
//        private final MemorySegment ptr;
//        private final Arena sharedArena;          // 使用共享 Arena 避免线程问题
//        private OnProxyPlayerEvent onCloseCallback;
//        private OnProxyPlayerEvent onPlayResultCallback;
//        private MemorySegment closeUpcallStub;
//        private MemorySegment playResultUpcallStub;
//
//        private ProxyPlayer(MemorySegment ptr, Arena arena) {
//            this.ptr = ptr;
//            this.sharedArena = arena;
//            if (ptr == null || ptr.address() == 0) {
//                throw new RuntimeException("Failed to create proxy player: null pointer");
//            }
//        }
//
//        /**
//         * 创建代理播放器（支持重试次数及 ProtocolOption）
//         */
//        public static ProxyPlayer create(String vhost, String app, String stream, MK_INI option, int retryCount) {
//            // 参数验证和默认值
//            if (vhost == null || vhost.isEmpty()) vhost = "__defaultVhost__";
//            if (app == null || app.isEmpty()) app = "live";
//            if (stream == null || stream.isEmpty()) stream = "stream";
//            // 使用共享 Arena 持久化字符串
//            Arena sharedArena = Arena.ofShared();
//            MemorySegment vhostSeg = allocateString(sharedArena, vhost);
//            MemorySegment appSeg = allocateString(sharedArena, app);
//            MemorySegment streamSeg = allocateString(sharedArena, stream);
//            // 处理配置对象
//            MemorySegment optSeg;
//            if (option != null && option.getPointer() != null && option.getPointer().address() != 0) {
//                optSeg = option.getPointer();
//                System.out.println("Using provided config for proxy player");
//            } else {
//                // 创建默认配置并保持引用
//                try {
//                    option = MK_INI.create();
//                    option.set("rtp.port", "10000");
//                    option.set("rtp.rtp_port_range", "10000-20000");
//                    option.set("hls.fileBufSize", "64");
//                    option.set("hls.segNum", "3");
//                    option.set("hls.segDelay", "0");
//                    optSeg = option.getPointer();
//                    System.out.println("Using default config for proxy player");
//                } catch (Exception e) {
//                    System.err.println("Failed to create default config, using NULL: " + e.getMessage());
//                    optSeg = MemorySegment.NULL;
//                }
//            }
//            MemorySegment result;
//            try {
//                result = (MemorySegment) MK_PROXY_PLAYER_CREATE4.invoke(
//                        vhostSeg, appSeg, streamSeg, optSeg, retryCount);
//            } catch (Throwable e) {
//                sharedArena.close();
//                throw new RuntimeException("Failed to create proxy player", e);
//            }
//
//            if (result == null || result.address() == 0) {
//                sharedArena.close();
//                throw new RuntimeException("mk_proxy_player_create4 returned null");
//            }
//
//
//            return new ProxyPlayer(result, sharedArena);
//        }
//
//        public ProxyPlayer setOption(String key, String value) {
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_PROXY_PLAYER_SET_OPTION.invoke(ptr, allocateString(tempArena, key), allocateString(tempArena, value));
//            } catch (Throwable e) {
//                System.err.println("Failed to set proxy player option: " + e.getMessage());
//            }
//            return this;
//        }
//
//        public void play(String url) {
//            if (url == null || url.isEmpty()) {
//                throw new IllegalArgumentException("URL cannot be null or empty");
//            }
//
//            System.out.println("ProxyPlayer playing: " + url);
//            try (Arena tempArena = Arena.ofConfined()) {
//                MK_PROXY_PLAYER_PLAY.invoke(ptr, allocateString(tempArena, url));
//                System.out.println("ProxyPlayer play called successfully");
//            } catch (Throwable e) {
//                System.err.println("Failed to start proxy play: " + e.getMessage());
//                throw new RuntimeException("Failed to start proxy play", e);
//            }
//        }
//
//        public void setOnClose(OnProxyPlayerEvent callback) {
//            this.onCloseCallback = callback;
//            installProxyCallback(true);
//        }
//
//        public void setOnPlayResult(OnProxyPlayerEvent callback) {
//            this.onPlayResultCallback = callback;
//            installProxyCallback(false);
//        }
//
//        private void installProxyCallback(boolean isClose) {
//            try {
//                if (isClose) {
//                    FunctionDescriptor descriptor = FunctionDescriptor.ofVoid(
//                            ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT);
//
//                    MethodHandle handle = MethodHandles.lookup().findVirtual(ProxyPlayer.class, "onCloseUpcall",
//                            MethodType.methodType(void.class, MemorySegment.class, int.class,
//                                    MemorySegment.class, int.class));
//                    handle = handle.bindTo(this);
//                    closeUpcallStub = Linker.nativeLinker().upcallStub(handle, descriptor, sharedArena);
//                    MK_PROXY_PLAYER_SET_ON_CLOSE2.invoke(ptr, closeUpcallStub, MemorySegment.NULL, MemorySegment.NULL);
//                    System.out.println("ProxyPlayer onClose callback installed");
//                } else {
//                    FunctionDescriptor descriptor = FunctionDescriptor.ofVoid(
//                            ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT);
//
//                    MethodHandle handle = MethodHandles.lookup().findVirtual(ProxyPlayer.class, "onPlayResultUpcall",
//                            MethodType.methodType(void.class, MemorySegment.class, int.class,
//                                    MemorySegment.class, int.class));
//                    handle = handle.bindTo(this);
//                    playResultUpcallStub = Linker.nativeLinker().upcallStub(handle, descriptor, sharedArena);
//                    MK_PROXY_PLAYER_SET_ON_PLAY_RESULT.invoke(ptr, playResultUpcallStub, MemorySegment.NULL, MemorySegment.NULL);
//                    System.out.println("ProxyPlayer onPlayResult callback installed");
//                }
//            } catch (Throwable e) {
//                System.err.println("Failed to set proxy player callback: " + e.getMessage());
//                e.printStackTrace();
//            }
//        }
//
//        @SuppressWarnings("unused")
//        private void onCloseUpcall(MemorySegment userData, int errCode, MemorySegment whatPtr, int sysErr) {
//            String what = readCString(whatPtr);
//            System.out.println("ProxyPlayer onClose: errCode=" + errCode + ", what=" + what + ", sysErr=" + sysErr);
//            if (onCloseCallback != null) {
//                onCloseCallback.onEvent(errCode, what, sysErr);
//            }
//        }
//
//        @SuppressWarnings("unused")
//        private void onPlayResultUpcall(MemorySegment userData, int errCode, MemorySegment whatPtr, int sysErr) {
//            String what = readCString(whatPtr);
//            System.out.println("ProxyPlayer onPlayResult: errCode=" + errCode + ", what=" + what + ", sysErr=" + sysErr);
//            if (onPlayResultCallback != null) {
//                onPlayResultCallback.onEvent(errCode, what, sysErr);
//            }
//        }
//
//        public int getTotalReaderCount() {
//            try {
//                return (int) MK_PROXY_PLAYER_TOTAL_READER_COUNT.invoke(ptr);
//            } catch (Throwable e) {
//                return 0;
//            }
//        }
//
//        public MemorySegment getPointer() { return ptr; }
//
//        public boolean isAlive() {
//            return ptr != null && ptr.address() != 0;
//        }
//
//        @Override
//        public void close() {
//            System.out.println("ProxyPlayer closing...");
//            try {
//                MK_PROXY_PLAYER_RELEASE.invoke(ptr);
//                System.out.println("ProxyPlayer released");
//            } catch (Throwable e) {
//                System.err.println("Error releasing proxy player: " + e.getMessage());
//            }
//            if (sharedArena != null) {
//                sharedArena.close();
//            }
//
//        }
//    }
//
//    // ==================== 公共 API 方法 ====================
//
//    public static void initEnvironment(int threadNum, int logLevel, int logMask,
//                                       String logFilePath, int logFileDays,
//                                       String ini, boolean iniIsPath) {
//        try (Arena arena = Arena.ofConfined()) {
//            MK_ENV_INIT2.invoke(
//                    threadNum, logLevel, logMask,
//                    logFilePath != null ? allocateString(arena, logFilePath) : MemorySegment.NULL,
//                    logFileDays, iniIsPath ? 1 : 0,
//                    ini != null ? allocateString(arena, ini) : MemorySegment.NULL,
//                    0, MemorySegment.NULL, MemorySegment.NULL);
//            initialized = true;
//            System.out.println("Environment initialized successfully");
//        } catch (Throwable e) {
//            throw new RuntimeException("Failed to initialize environment", e);
//        }
//    }
//
//    public static void initEnvironmentWithDefaultConfig(int threadNum, int logLevel, int logMask, String logFilePath, int logFileDays) {
//        String configContent = getDefaultConfigContent();
//        initEnvironment(threadNum, logLevel, logMask, logFilePath, logFileDays, configContent, false);
//    }
//
//    public static int startHttpServer(int port, boolean ssl) {
//        try {
//            int result = ((short) MK_HTTP_SERVER_START.invoke((short) port, ssl ? 1 : 0)) & 0xFFFF;
//            System.out.println("HTTP server started on port: " + result);
//            return result;
//        } catch (Throwable e) {
//            throw new RuntimeException("Failed to start HTTP server", e);
//        }
//    }
//
//    public static int startRtspServer(int port, boolean ssl) {
//        try {
//            int result = ((short) MK_RTSP_SERVER_START.invoke((short) port, ssl ? 1 : 0)) & 0xFFFF;
//            System.out.println("RTSP server started on port: " + result);
//            return result;
//        } catch (Throwable e) {
//            throw new RuntimeException("Failed to start RTSP server", e);
//        }
//    }
//
//    public static int startRtmpServer(int port, boolean ssl) {
//        try {
//            int result = ((short) MK_RTMP_SERVER_START.invoke((short) port, ssl ? 1 : 0)) & 0xFFFF;
//            System.out.println("RTMP server started on port: " + result);
//            return result;
//        } catch (Throwable e) {
//            throw new RuntimeException("Failed to start RTMP server", e);
//        }
//    }
//
//    public static void stopAllServers() {
//        try {
//            MK_STOP_ALL_SERVER.invoke();
//            System.out.println("All servers stopped");
//        } catch (Throwable e) {
//            throw new RuntimeException("Failed to stop servers", e);
//        }
//    }
//
//    public static boolean isInitialized() { return initialized; }
//
//    // ==================== 使用示例 ====================
//
//    public static void main(String[] args) {
//        initEnvironmentWithDefaultConfig(4, 2, LOG_CONSOLE | LOG_FILE, "./logs", 7);
//        System.out.println("环境初始化成功");
//
//        // 测试 IniConfig
//        System.out.println("\n--- 测试 IniConfig ---");
//        try (IniConfig config = IniConfig.create()) {
//            config.loadDefault();
//            config.set("rtp.port", "10000");
//            config.setInt("hls.fileBufSize", 64);
//
//        }
//
//        // 启动服务器
//        System.out.println("\n--- 启动服务器 ---");
//        startHttpServer(8080, false);
//        startRtspServer(554, false);
//        startRtmpServer(1935, false);
//        System.out.println("所有服务器启动成功");
//
//        // 测试 ProxyPlayer - 长时间播放版本
//        System.out.println("\n--- 测试 ProxyPlayer (长时间播放) ---");
//
//        final AtomicBoolean isPlaying = new AtomicBoolean(false);
//        final ProxyPlayer[] proxyHolder = new ProxyPlayer[1];
//
//        Thread proxyThread = new Thread(() -> {
//            try {
//                Thread.sleep(2000); // 等待服务器完全启动
//
//                System.out.println("创建代理播放器...");
//                // 创建代理播放器
//                ProxyPlayer proxy = ProxyPlayer.create("__defaultVhost__", "live", "test_stream", null, 5);
//                proxyHolder[0] = proxy;
//                System.out.println("代理播放器创建成功，ptr: " + proxy.getPointer().address());
//
//                // 设置播放结果回调
//                proxy.setOnPlayResult((errCode, what, sysErr) -> {
//                    System.out.println("代理播放结果: errCode=" + errCode + ", what=" + what + ", sysErr=" + sysErr);
//                    if (errCode == 0) {
//                        System.out.println("✓ 代理播放器启动成功，将一直播放...");
//                        isPlaying.set(true);
//                    } else {
//                        System.out.println("✗ 代理播放器启动失败: " + what);
//                        isPlaying.set(false);
//                    }
//                });
//
//                // 设置关闭回调
//                proxy.setOnClose((errCode, what, sysErr) -> {
//                    System.out.println("代理播放器关闭: errCode=" + errCode + ", what=" + what + ", sysErr=" + sysErr);
//                    isPlaying.set(false);
//                });
//
//                // 开始播放
//                String testUrl = "rtmp://liteavapp.qcloud.com/live/liteavdemoplayerstreamid";
//                System.out.println("开始播放: " + testUrl);
//                proxy.play(testUrl);
//
//                // 等待播放启动
//                int waitCount = 0;
//                while (!isPlaying.get() && waitCount < 30) {
//                    Thread.sleep(1000);
//                    waitCount++;
//                    System.out.println("等待播放启动... " + waitCount + "秒");
//                }
//
//                if (isPlaying.get()) {
//                    System.out.println("播放器运行中，将播放60秒...");
//
//                    // 定期显示观看人数
//                    for (int i = 0; i < 12; i++) {
//                        Thread.sleep(5000);
//                        if (proxy.isAlive()) {
//                            int viewerCount = proxy.getTotalReaderCount();
//                            System.out.println("[" + (i + 1) * 5 + "秒] 当前观看人数: " + viewerCount);
//                        } else {
//                            System.out.println("播放器已停止");
//                            break;
//                        }
//                    }
//                } else {
//                    System.out.println("播放器启动超时或失败");
//                }
//
//                System.out.println("播放测试结束，关闭播放器");
//
//            } catch (InterruptedException e) {
//                System.out.println("播放线程被中断");
//                Thread.currentThread().interrupt();
//            } catch (Exception e) {
//                System.err.println("ProxyPlayer 异常: " + e.getMessage());
//                e.printStackTrace();
//            } finally {
//                if (proxyHolder[0] != null) {
//                    proxyHolder[0].close();
//                }
//            }
//        });
//
//        proxyThread.start();
//
//        // 注册关闭钩子
//        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
//            System.out.println("\n正在关闭服务器...");
//            if (proxyHolder[0] != null) {
//                proxyHolder[0].close();
//            }
//            stopAllServers();
//            System.out.println("服务器已关闭");
//        }));
//
//        System.out.println("\n服务器运行中，按 Ctrl+C 退出...");
//        try {
//            proxyThread.join(360000000); // 等待最多120秒
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//        System.out.println("\n测试完成");
//        System.exit(0);
//    }
//}