package com.sky.zlm4j.callback;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.sky.zlm4j.core.ZLMediaKit.LINKER;

/**
 * 所有回调接口的基类
 * 提供自动转换为 Native 函数指针的功能
 */
public interface BaseCallback {
    // ==================== MethodHandle 定义 ====================
    private static MethodHandle createInvokeHandle(Class<?> targetClass, String methodName,
                                                   Class<?> returnType, Class<?>... paramTypes) {
        try {
            return MethodHandles.lookup().findVirtual(targetClass, methodName,
                    MethodType.methodType(returnType, paramTypes));
        } catch (NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException("Failed to create MethodHandle for " + methodName, e);
        }
    }

    // 所有回调的 MethodHandle 映射表
    Map<Class<?>, MethodHandle> METHOD_HANDLE_MAP = new ConcurrentHashMap<>() {{
        put(IMKCloseEventCallBack.class, createInvokeHandle(IMKCloseEventCallBack.class, "invoke", void.class, MemorySegment.class));
        put(IMKFlowReportCallBack.class, createInvokeHandle(IMKFlowReportCallBack.class, "invoke", void.class, MemorySegment.class, long.class, long.class, int.class, MemorySegment.class));
        put(IMKFrameDataRelease.class, createInvokeHandle(IMKFrameDataRelease.class, "invoke", void.class, MemorySegment.class, MemorySegment.class));
        put(IMKFrameMergerCallBack.class, createInvokeHandle(IMKFrameMergerCallBack.class, "invoke", void.class, MemorySegment.class, long.class, long.class, MemorySegment.class, int.class));
        put(IMKFrameOutCallBack.class, createInvokeHandle(IMKFrameOutCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class));
        put(IMKFreeUserDataCallBack.class, createInvokeHandle(IMKFreeUserDataCallBack.class, "invoke", void.class, MemorySegment.class));
        put(IMKGetStatisticCallBack.class, createInvokeHandle(IMKGetStatisticCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class));
        put(IMKH264SplitterFrame.class, createInvokeHandle(IMKH264SplitterFrame.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class, int.class));
        put(IMKHttpAccessCallBack.class, createInvokeHandle(IMKHttpAccessCallBack.class, "invoke", void.class, MemorySegment.class, String.class, int.class, MemorySegment.class, MemorySegment.class));
        put(IMKHttpBeforeAccessCallBack.class, createInvokeHandle(IMKHttpBeforeAccessCallBack.class, "invoke", void.class, MemorySegment.class, String.class, MemorySegment.class));
        put(IMKHttpRequestCallBack.class, createInvokeHandle(IMKHttpRequestCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class, MemorySegment.class));
        put(IMKLogCallBack.class, createInvokeHandle(IMKLogCallBack.class, "invoke", void.class, int.class, String.class, int.class, String.class, String.class));
        put(IMKMediaCloseCallBack.class, createInvokeHandle(IMKMediaCloseCallBack.class, "invoke", void.class, MemorySegment.class));
        put(IMKMpegMuxerFrameCallBack.class, createInvokeHandle(IMKMpegMuxerFrameCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class, long.class, long.class, int.class));
        put(IMKNoFoundCallBack.class, createInvokeHandle(IMKNoFoundCallBack.class, "invoke", int.class, MemorySegment.class, MemorySegment.class));
        put(IMKNoReaderCallBack.class, createInvokeHandle(IMKNoReaderCallBack.class, "invoke", void.class, MemorySegment.class));
        put(IMKParserHeaderCallBack.class, createInvokeHandle(IMKParserHeaderCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class));
        put(IMKPauseEventCallBack.class, createInvokeHandle(IMKPauseEventCallBack.class, "invoke", void.class, MemorySegment.class, int.class));
        put(IMKPlayCallBack.class, createInvokeHandle(IMKPlayCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class));
        put(IMKPlayEventCallBack.class, createInvokeHandle(IMKPlayEventCallBack.class, "invoke", void.class, MemorySegment.class, int.class, String.class, MemorySegment.class, int.class));
        put(IMKProxyPlayerCallBack.class, createInvokeHandle(IMKProxyPlayerCallBack.class, "invoke", void.class, MemorySegment.class, int.class, MemorySegment.class, int.class));
        put(IMKPsDecoderFrameCallBack.class, createInvokeHandle(IMKPsDecoderFrameCallBack.class, "invoke", void.class, MemorySegment.class, int.class, int.class, int.class, long.class, long.class, MemorySegment.class, long.class));
        put(IMKPsDecoderStreamCallBack.class, createInvokeHandle(IMKPsDecoderStreamCallBack.class, "invoke", void.class, MemorySegment.class, int.class, int.class, MemorySegment.class, long.class, int.class));
        put(IMKPublishCallBack.class, createInvokeHandle(IMKPublishCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, MemorySegment.class));
        put(IMKPushEventCallBack.class, createInvokeHandle(IMKPushEventCallBack.class, "invoke", void.class, MemorySegment.class, int.class, String.class));
        put(IMKRecordMp4CallBack.class, createInvokeHandle(IMKRecordMp4CallBack.class, "invoke", void.class, MemorySegment.class));
        put(IMKRecordTsCallBack.class, createInvokeHandle(IMKRecordTsCallBack.class, "invoke", void.class, MemorySegment.class));
        put(IMKRtcSctpClosed.class, createInvokeHandle(IMKRtcSctpClosed.class, "invoke", void.class, MemorySegment.class));
        put(IMKRtcSctpConnected.class, createInvokeHandle(IMKRtcSctpConnected.class, "invoke", void.class, MemorySegment.class));
        put(IMKRtcSctpConnecting.class, createInvokeHandle(IMKRtcSctpConnecting.class, "invoke", void.class, MemorySegment.class));
        put(IMKRtcSctpFailed.class, createInvokeHandle(IMKRtcSctpFailed.class, "invoke", void.class, MemorySegment.class));
        put(IMKRtcSctpReceived.class, createInvokeHandle(IMKRtcSctpReceived.class, "invoke", void.class, MemorySegment.class, short.class, int.class, byte.class, long.class));
        put(IMKRtcSctpSend.class, createInvokeHandle(IMKRtcSctpSend.class, "invoke", void.class, MemorySegment.class, byte.class, long.class));
        put(IMKRtpGetInfoCallBack.class, createInvokeHandle(IMKRtpGetInfoCallBack.class, "invoke", void.class, int.class, String.class, short.class, String.class, short.class, String.class));
        put(IMKRtpServerConnectedCallBack.class, createInvokeHandle(IMKRtpServerConnectedCallBack.class, "invoke", void.class, MemorySegment.class, int.class, String.class, int.class));
        put(IMKRtpServerDetachCallBack.class, createInvokeHandle(IMKRtpServerDetachCallBack.class, "invoke", void.class, MemorySegment.class));
        put(IMKRtspAuthCallBack.class, createInvokeHandle(IMKRtspAuthCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class, int.class, MemorySegment.class, MemorySegment.class));
        put(IMKRtspGetRealmCallBack.class, createInvokeHandle(IMKRtspGetRealmCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class, int.class, MemorySegment.class, MemorySegment.class));
        put(IMKSeekEventCallBack.class, createInvokeHandle(IMKSeekEventCallBack.class, "invoke", int.class, MemorySegment.class, int.class));
        put(IMKSendRtpStopCallBack.class, createInvokeHandle(IMKSendRtpStopCallBack.class, "invoke", void.class, String.class, String.class, String.class, String.class, int.class, String.class));
        put(IMKShellLoginCallBack.class, createInvokeHandle(IMKShellLoginCallBack.class, "invoke", void.class, String.class, String.class, MemorySegment.class, MemorySegment.class));
        put(IMKSourceFindCallBack.class, createInvokeHandle(IMKSourceFindCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class));
        put(IMKSourceRegisterEventCallBack.class, createInvokeHandle(IMKSourceRegisterEventCallBack.class, "invoke", void.class, MemorySegment.class, MemorySegment.class, int.class));
        put(IMKSourceSendRtpResultCallBack.class, createInvokeHandle(IMKSourceSendRtpResultCallBack.class, "invoke", void.class, MemorySegment.class, short.class, int.class, String.class));
        put(IMKSpeedEventCallBack.class, createInvokeHandle(IMKSpeedEventCallBack.class, "invoke", void.class, MemorySegment.class, float.class));
        put(IMKStreamChangeCallBack.class, createInvokeHandle(IMKStreamChangeCallBack.class, "invoke", void.class, int.class, MemorySegment.class));
        put(IMKWebRtcGetAnwerSdpCallBack.class, createInvokeHandle(IMKWebRtcGetAnwerSdpCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class));
        put(IMKWebRtcGetProxyPlayerInfoCallBack.class, createInvokeHandle(IMKWebRtcGetProxyPlayerInfoCallBack.class, "invoke", void.class, String.class, String.class));
        put(IMKWebRtcRoomKeeperDataCallBack.class, createInvokeHandle(IMKWebRtcRoomKeeperDataCallBack.class, "invoke", void.class, String.class));
        put(IMKWebRtcRoomKeeperInfoCallBack.class, createInvokeHandle(IMKWebRtcRoomKeeperInfoCallBack.class, "invoke", void.class, MemorySegment.class, String.class, String.class));
    }};

    /**
     * 获取回调接口对应的 MethodHandle
     */
    private static MethodHandle getMethodHandle(Class<?> callbackType) {
        MethodHandle handle = METHOD_HANDLE_MAP.get(callbackType);
        if (handle == null) {
            throw new IllegalArgumentException("Unsupported callback type: " + callbackType);
        }
        return handle;
    }

    /**
     * 获取回调方法的返回类型和参数类型
     */
    private static CallbackInfo getCallbackInfo(Class<?> callbackType) {
        Method[] methods = callbackType.getDeclaredMethods();
        if (methods.length == 0) {
            throw new IllegalArgumentException("No method found in callback: " + callbackType);
        }
        Method method = methods[0];
        return new CallbackInfo(method.getReturnType(), method.getParameterTypes());
    }

    /**
     * 创建 FunctionDescriptor
     */
    private static FunctionDescriptor createDescriptor(Class<?> returnType, Class<?>[] paramTypes) {
        java.lang.foreign.MemoryLayout[] paramLayouts = new java.lang.foreign.MemoryLayout[paramTypes.length];
        for (int i = 0; i < paramTypes.length; i++) {
            paramLayouts[i] = toMemoryLayout(paramTypes[i]);
        }

        if (returnType == void.class) {
            return FunctionDescriptor.ofVoid(paramLayouts);
        } else {
            return FunctionDescriptor.of(toMemoryLayout(returnType), paramLayouts);
        }
    }

    /**
     * Java 类型转 MemoryLayout
     */
    private static java.lang.foreign.MemoryLayout toMemoryLayout(Class<?> type) {
        if (type == MemorySegment.class) {
            return ValueLayout.ADDRESS;
        } else if (type == int.class) {
            return ValueLayout.JAVA_INT;
        } else if (type == long.class) {
            return ValueLayout.JAVA_LONG;
        } else if (type == short.class) {
            return ValueLayout.JAVA_SHORT;
        } else if (type == byte.class) {
            return ValueLayout.JAVA_BYTE;
        } else if (type == float.class) {
            return ValueLayout.JAVA_FLOAT;
        } else if (type == double.class) {
            return ValueLayout.JAVA_DOUBLE;
        } else if (type == boolean.class) {
            return ValueLayout.JAVA_BOOLEAN;
        } else {
            // String 或其他引用类型 -> 转为 ADDRESS (C 字符串指针)
            return ValueLayout.ADDRESS;
        }
    }

    /**
     * 转换为 native upcall stub
     * 自动识别回调类型并生成对应的函数指针
     */
    default MemorySegment toUpcall(Arena arena) {
        // 1. 获取当前实例的实际回调接口类型
        Class<?> callbackType = findCallbackInterface(this.getClass());

        // 2. 获取对应的 MethodHandle
        MethodHandle methodHandle = getMethodHandle(callbackType);

        // 3. 绑定当前实例
        MethodHandle boundHandle = methodHandle.bindTo(this);

        // 4. 获取回调信息（返回类型和参数类型）
        CallbackInfo info = getCallbackInfo(callbackType);

        // 5. 创建 FunctionDescriptor
        FunctionDescriptor descriptor = createDescriptor(info.returnType, info.paramTypes);

        // 6. 创建 upcall stub
        return LINKER.upcallStub(boundHandle, descriptor, arena);
    }

    /**
     * 查找实现类所继承的回调接口
     * Lambda 类通常实现了一个接口
     */
    private static Class<?> findCallbackInterface(Class<?> clazz) {
        // 如果是 Lambda 表达式，通常直接实现了一个接口
        Class<?>[] interfaces = clazz.getInterfaces();
        if (interfaces.length > 0) {
            // 查找继承 BaseCallback 的接口
            for (Class<?> iface : interfaces) {
                if (BaseCallback.class.isAssignableFrom(iface) && iface != BaseCallback.class) {
                    return iface;
                }
            }
            // 如果没有找到继承 BaseCallback 的，返回第一个接口
            return interfaces[0];
        }

        // 递归查找父类
        Class<?> superclass = clazz.getSuperclass();
        if (superclass != null && superclass != Object.class) {
            return findCallbackInterface(superclass);
        }

        throw new IllegalArgumentException("Cannot find callback interface for: " + clazz);
    }

    /**
     * 回调信息记录类
     */
    record CallbackInfo(Class<?> returnType, Class<?>[] paramTypes) {}
}