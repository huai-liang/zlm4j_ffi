package com.sky.zlm4j.core;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public final class InitEnv {

    private static final String TEMP_FILE_PREFIX = "zlm4j_";
    private static volatile boolean loaded;
    private static final String[] CONFIG_RESOURCE_PATHS = {
            "/conf.ini",
            "conf.ini",
            "/default.conf.ini",
            "/config/conf.ini"
    };

    private InitEnv() {
        // 工具类，禁止实例化
    }

    /**
     * 加载原生库
     */
    public static void loadLibrary() {
        if (loaded) {
            return;
        }
        synchronized (InitEnv.class) {
            if (loaded) {
                return;
            }
            doLoadLibrary();
            loaded = true;
        }
    }

    private static void doLoadLibrary() {
        try {
            //System.loadLibrary("mk_api");
            String os = getOsName();
            String arch = getArchitecture();
            String resourcePath = getLibraryResourcePath(os, arch);
            Path tempLib = extractLibraryToTemp(resourcePath);
            System.load(tempLib.toAbsolutePath().toString());
            System.out.println("Library loaded successfully");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load ZLMediaKit library", e);
        }
    }



    /**
     * 获取操作系统名称（标准化）
     */
    private static String getOsName() {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) return "windows";
        if (os.contains("mac")) return "darwin";
        if (os.contains("linux")) return "linux";
        throw new UnsupportedOperationException("Unsupported OS: " + os);
    }

    /**
     * 获取系统架构（标准化）
     */
    private static String getArchitecture() {
        String arch = System.getProperty("os.arch").toLowerCase();
        if (arch.contains("64")) {
            if (arch.contains("aarch64") || arch.contains("arm64")) {
                return "aarch64";
            }
            return "x86-64";
        }
        throw new UnsupportedOperationException("Unsupported architecture: " + arch);
    }

    /**
     * 根据操作系统和架构获取库资源路径
     */
    private static String getLibraryResourcePath(String os, String arch) {
        switch (os) {
            case "windows":
                return "/win32-x86-64/mk_api.dll";
            case "linux":
                return arch.equals("aarch64") ? "/linux-aarch64/libmk_api.so" : "/linux-x86-64/libmk_api.so";
            case "darwin":
                return arch.equals("aarch64") ? "/darwin-aarch64/libmk_api.dylib" : "/darwin-x86-64/libmk_api.dylib";
            default:
                throw new UnsupportedOperationException("Unsupported platform: " + os + "-" + arch);
        }
    }

    /**
     * 将库文件从资源复制到临时目录
     */
    private static Path extractLibraryToTemp(String resourcePath) throws IOException {
        Path tempLib = Paths.get(System.getProperty("java.io.tmpdir"),
                TEMP_FILE_PREFIX + resourcePath.replace('/', '_').replace('\\', '_'));

        try (InputStream in = InitEnv.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new FileNotFoundException("Library not found in resources: " + resourcePath);
            }
            if (Files.notExists(tempLib) || Files.size(tempLib) != in.available()) {
                Files.copy(in, tempLib, StandardCopyOption.REPLACE_EXISTING);
            }
        }

        tempLib.toFile().deleteOnExit();
        return tempLib;
    }

    /**
     * 获取默认配置文件内容
     */
    public static String getDefaultConfigContent() {
        for (String path : CONFIG_RESOURCE_PATHS) {
            try (InputStream in = InitEnv.class.getResourceAsStream(path)) {
                if (in != null) {
                    System.out.println("Found config at: " + path);
                    return new String(in.readAllBytes(), StandardCharsets.UTF_8);
                }
            } catch (IOException e) {
                System.out.println("Failed to read config from " + path + ": " + e.getMessage());
            }
        }

        System.err.println("No config file found in resources");
        return null;
    }

    /**
     * 保存默认配置文件到指定路径
     */
    public static void saveDefaultConfig(String filePath) throws IOException {
        String content = getDefaultConfigContent();
        if (content != null && !content.isEmpty()) {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            Files.writeString(path, content, StandardCharsets.UTF_8);
            System.out.println("Default config saved to: " + filePath);
        } else {
            throw new IOException("No default configuration content available");
        }
    }
}
