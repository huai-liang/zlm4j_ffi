package com.sky.zlm4j.callback;

import org.jspecify.annotations.NonNull;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import static com.sky.zlm4j.core.ZLMediaKit.LINKER;
public interface BaseCallBack {
    /**
     * ClassValue 缓存 - 比 ConcurrentHashMap 性能更好，专门针对 Class 类型键优化
     * 内部实现了线程安全、无锁竞争，且会自动随 ClassLoader 卸载
     */
    ClassValue<CachedMeta> CACHE = new ClassValue<>() {
        @Override
        protected CachedMeta computeValue(@NonNull Class<?> interfaceClass) {
            return buildMeta(interfaceClass);
        }
    };

    ClassValue<Class<?>> TARGET_INTERFACE_CACHE = new ClassValue<>() {
        @Override
        protected Class<?> computeValue(@NonNull Class<?> implementationClass) {
            return resolveTargetInterface(implementationClass);
        }
    };

    record CachedMeta(FunctionDescriptor descriptor, MethodHandle rawHandle) {}

    /**
     * 预加载指定回调接口的元数据（可选优化）
     * 提前触发 computeValue，避免首次调用时的延迟
     */
    static void preloadCallbackInterface(Class<? extends BaseCallBack> callbackInterface) {
        if (!callbackInterface.isInterface()) {
            throw new IllegalArgumentException("必须是接口: " + callbackInterface);
        }
        // 触发 ClassValue 的计算和缓存
        CACHE.get(callbackInterface);
    }

    /**
     * 将当前回调实例转换为 native 可调用的 upcall stub
     * @param arena 内存分配器，用于控制 stub 生命周期
     * @return native 函数指针（MemorySegment）
     */
    default MemorySegment toUpcall(Arena arena) {
        Class<?> targetInterface = TARGET_INTERFACE_CACHE.get(this.getClass());
        CachedMeta meta = CACHE.get(targetInterface);
        try {
            return LINKER.upcallStub(meta.rawHandle().bindTo(this), meta.descriptor(), arena);
        } catch (Exception e) {
            throw new RuntimeException("创建 upcall stub 失败: " + targetInterface, e);
        }
    }

    /**
     * 解析当前实例实际实现的回调接口类型
     * 查找实现了 BaseCallBack 且非 BaseCallBack 本身的直接接口
     */
    private static Class<?> resolveTargetInterface(Class<?> implementationClass) {
        Class<?> clazz = implementationClass;
        while (clazz != null) {
            for (Class<?> iface : clazz.getInterfaces()) {
                if (BaseCallBack.class.isAssignableFrom(iface) && iface != BaseCallBack.class) {
                    return iface;
                }
            }
            clazz = clazz.getSuperclass();
        }
        throw new IllegalStateException("无法确定回调接口类型: " + implementationClass);
    }

    /**
     * 构建回调接口的元数据
     * @param interfaceClass 回调接口类
     * @return 包含 FunctionDescriptor 和 MethodHandle 的元数据
     */
    private static CachedMeta buildMeta(Class<?> interfaceClass) {
        try {
            java.lang.reflect.Method method = getInterfaceMethod(interfaceClass);
            FunctionDescriptor descriptor = buildDescriptor(method);
            MethodHandle rawHandle = MethodHandles.lookup().unreflect(method);
            return new CachedMeta(descriptor, rawHandle);
        } catch (Exception e) {
            throw new RuntimeException("构建回调元数据失败: " + interfaceClass, e);
        }
    }

    /**
     * 获取接口中唯一的抽象方法（SAM）
     * 确保接口符合单抽象方法模式
     */
    private static java.lang.reflect.Method getInterfaceMethod(Class<?> interfaceClass) {
        java.lang.reflect.Method target = null;
        for (java.lang.reflect.Method method : interfaceClass.getDeclaredMethods()) {
            if (!method.isDefault() && !java.lang.reflect.Modifier.isStatic(method.getModifiers())) {
                if (target != null) {
                    throw new IllegalStateException("仅支持单抽象方法接口: " + interfaceClass);
                }
                target = method;
            }
        }
        if (target == null) {
            throw new IllegalStateException("接口没有抽象方法: " + interfaceClass);
        }
        return target;
    }

    /**
     * 根据方法的参数和返回类型构建 FunctionDescriptor
     */
    private static FunctionDescriptor buildDescriptor(java.lang.reflect.Method method) {
        Class<?> returnType = method.getReturnType();
        Class<?>[] paramTypes = method.getParameterTypes();

        MemoryLayout[] paramLayouts = new MemoryLayout[paramTypes.length];
        for (int i = 0; i < paramTypes.length; i++) {
            paramLayouts[i] = toMemoryLayout(paramTypes[i]);
        }

        if (returnType == void.class) {
            return FunctionDescriptor.ofVoid(paramLayouts);
        }
        return FunctionDescriptor.of(toMemoryLayout(returnType), paramLayouts);
    }

    /**
     * Java 类型到 MemoryLayout 的映射
     */

    private static MemoryLayout toMemoryLayout(Class<?> type) {
        // 基本类型映射
        if (type == MemorySegment.class) return ValueLayout.ADDRESS;
        if (type == int.class || type == Integer.class) return ValueLayout.JAVA_INT;
        if (type == long.class || type == Long.class) return ValueLayout.JAVA_LONG;
        // 引用类型映射
        if (type == String.class) return ValueLayout.ADDRESS; // ⚠️ 注意：需确保 native 端兼容
        if (type == short.class || type == Short.class) return ValueLayout.JAVA_SHORT;
        if (type == byte.class || type == Byte.class) return ValueLayout.JAVA_BYTE;
        if (type == float.class || type == Float.class) return ValueLayout.JAVA_FLOAT;
        if (type == double.class || type == Double.class) return ValueLayout.JAVA_DOUBLE;
        if (type == boolean.class || type == Boolean.class) return ValueLayout.JAVA_BOOLEAN;

        // 默认按指针处理
        return ValueLayout.ADDRESS;
    }
}
