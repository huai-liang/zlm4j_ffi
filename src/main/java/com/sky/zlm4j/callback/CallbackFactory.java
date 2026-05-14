package com.sky.zlm4j.callback;



import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CallbackFactory {

    private static final Linker LINKER = Linker.nativeLinker();
    private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();

    // 缓存每个回调接口的元信息
    private static final Map<Class<?>, CallbackMeta> CACHE = new ConcurrentHashMap<>();

    record CallbackMeta(MethodHandle handle, FunctionDescriptor descriptor, Class<?>[] paramTypes) {}

    /**
     * 创建回调的 upcall stub
     * @param callback 回调接口实例（通常是 Lambda）
     * @param arena 用于管理内存生命周期
     * @return MemorySegment 指针，可直接传给 native 方法
     */
    public static MemorySegment upcall(Object callback, Arena arena) {
        if (callback == null) return MemorySegment.NULL;

        Class<?> callbackType = findCallbackInterface(callback.getClass());
        CallbackMeta meta = CACHE.computeIfAbsent(callbackType, CallbackFactory::analyzeCallback);

        try {
            MethodHandle bound = meta.handle().bindTo(callback);
            return LINKER.upcallStub(bound, meta.descriptor(), arena);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to create upcall for " + callbackType, e);
        }
    }

    /**
     * 自动查找回调接口（实现了某个接口的 Lambda 或实例）
     */
    private static Class<?> findCallbackInterface(Class<?> clazz) {
        // Lambda 类通常实现了一个接口
        Class<?>[] interfaces = clazz.getInterfaces();
        if (interfaces.length > 0) {
            return interfaces[0];
        }
        return clazz;
    }

    /**
     * 分析回调接口，提取 invoke 方法的签名
     */
    private static CallbackMeta analyzeCallback(Class<?> callbackType) {
        // 找到 invoke 方法
        Method invokeMethod = Arrays.stream(callbackType.getDeclaredMethods())
                .filter(m -> m.getName().equals("invoke"))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No invoke method found in " + callbackType));

        Class<?>[] paramTypes = invokeMethod.getParameterTypes();
        Class<?> returnType = invokeMethod.getReturnType();

        // 构建 MethodType
        MethodType mt = MethodType.methodType(returnType, paramTypes);

        // 构建 FunctionDescriptor
        MemoryLayout[] paramLayouts = Arrays.stream(paramTypes)
                .map(CallbackFactory::toMemoryLayout)
                .toArray(MemoryLayout[]::new);

        FunctionDescriptor descriptor = (returnType == void.class)
                ? FunctionDescriptor.ofVoid(paramLayouts)
                : FunctionDescriptor.of(toMemoryLayout(returnType), paramLayouts);

        try {
            MethodHandle handle = LOOKUP.findVirtual(callbackType, "invoke", mt);
            return new CallbackMeta(handle, descriptor, paramTypes);
        } catch (NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Java 类型转 FFM MemoryLayout
     */
    private static MemoryLayout toMemoryLayout(Class<?> type) {
        if (type == void.class || type == Void.class) {
            return MemoryLayout.sequenceLayout(0, ValueLayout.JAVA_BYTE);
        }
        if (type == int.class || type == Integer.class) return ValueLayout.JAVA_INT;
        if (type == long.class || type == Long.class) return ValueLayout.JAVA_LONG;
        if (type == byte.class || type == Byte.class) return ValueLayout.JAVA_BYTE;
        if (type == short.class || type == Short.class) return ValueLayout.JAVA_SHORT;
        if (type == boolean.class || type == Boolean.class) return ValueLayout.JAVA_BOOLEAN;
        if (type == float.class || type == Float.class) return ValueLayout.JAVA_FLOAT;
        if (type == double.class || type == Double.class) return ValueLayout.JAVA_DOUBLE;
        if (type == MemorySegment.class) return ValueLayout.ADDRESS;
        if (type == String.class) return ValueLayout.ADDRESS;
        throw new IllegalArgumentException("Unsupported type: " + type);
    }
}