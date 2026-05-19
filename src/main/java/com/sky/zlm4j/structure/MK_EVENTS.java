package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.sky.zlm4j.core.ZLMediaKit.mk_events_listen;

public class MK_EVENTS  {

    // 结构体布局 - 使用预编译的 PathElement 提高性能
    private static final StructLayout MK_EVENTS_LAYOUT = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withName("on_mk_media_changed"),
            ValueLayout.ADDRESS.withName("on_mk_media_publish"),
            ValueLayout.ADDRESS.withName("on_mk_media_play"),
            ValueLayout.ADDRESS.withName("on_mk_media_not_found"),
            ValueLayout.ADDRESS.withName("on_mk_media_no_reader"),
            ValueLayout.ADDRESS.withName("on_mk_http_request"),
            ValueLayout.ADDRESS.withName("on_mk_http_access"),
            ValueLayout.ADDRESS.withName("on_mk_http_before_access"),
            ValueLayout.ADDRESS.withName("on_mk_rtsp_get_realm"),
            ValueLayout.ADDRESS.withName("on_mk_rtsp_auth"),
            ValueLayout.ADDRESS.withName("on_mk_record_mp4"),
            ValueLayout.ADDRESS.withName("on_mk_record_ts"),
            ValueLayout.ADDRESS.withName("on_mk_shell_login"),
            ValueLayout.ADDRESS.withName("on_mk_flow_report"),
            ValueLayout.ADDRESS.withName("on_mk_log"),
            ValueLayout.ADDRESS.withName("on_mk_media_send_rtp_stop"),
            ValueLayout.ADDRESS.withName("on_mk_rtc_sctp_connecting"),
            ValueLayout.ADDRESS.withName("on_mk_rtc_sctp_connected"),
            ValueLayout.ADDRESS.withName("on_mk_rtc_sctp_failed"),
            ValueLayout.ADDRESS.withName("on_mk_rtc_sctp_closed"),
            ValueLayout.ADDRESS.withName("on_mk_rtc_sctp_send"),
            ValueLayout.ADDRESS.withName("on_mk_rtc_sctp_received")
    );

    // 预编译字段名到 PathElement 的映射
    private static final Map<String, MemoryLayout.PathElement> FIELD_PATHS = new ConcurrentHashMap<>();

    // 预编译回调类的 toUpcall 方法句柄缓存
    private static final Map<Class<?>, MethodHandle> TO_UPCALL_CACHE = new ConcurrentHashMap<>();

    // 所有回调字段名列表（预编译）
    private static final String[] CALLBACK_FIELD_NAMES = {
            "on_mk_media_changed", "on_mk_media_publish", "on_mk_media_play",
            "on_mk_media_not_found", "on_mk_media_no_reader", "on_mk_http_request",
            "on_mk_http_access", "on_mk_http_before_access", "on_mk_rtsp_get_realm",
            "on_mk_rtsp_auth", "on_mk_record_mp4", "on_mk_record_ts",
            "on_mk_shell_login", "on_mk_flow_report", "on_mk_log",
            "on_mk_media_send_rtp_stop", "on_mk_rtc_sctp_connecting",
            "on_mk_rtc_sctp_connected", "on_mk_rtc_sctp_failed",
            "on_mk_rtc_sctp_closed", "on_mk_rtc_sctp_send", "on_mk_rtc_sctp_received"
    };

    private final MemorySegment ptr;
    private final Arena arena;
    private volatile boolean isListening = false;

    // 回调字段
    public IMKStreamChangeCallBack on_mk_media_changed;
    public IMKPublishCallBack on_mk_media_publish;
    public IMKPlayCallBack on_mk_media_play;
    public IMKNoFoundCallBack on_mk_media_not_found;
    public IMKNoReaderCallBack on_mk_media_no_reader;
    public IMKHttpRequestCallBack on_mk_http_request;
    public IMKHttpAccessCallBack on_mk_http_access;
    public IMKHttpBeforeAccessCallBack on_mk_http_before_access;
    public IMKRtspGetRealmCallBack on_mk_rtsp_get_realm;
    public IMKRtspAuthCallBack on_mk_rtsp_auth;
    public IMKRecordMp4CallBack on_mk_record_mp4;
    public IMKRecordTsCallBack on_mk_record_ts;
    public IMKShellLoginCallBack on_mk_shell_login;
    public IMKFlowReportCallBack on_mk_flow_report;
    public IMKLogCallBack on_mk_log;
    public IMKSendRtpStopCallBack on_mk_media_send_rtp_stop;
    public IMKRtcSctpConnectingCallBack on_mk_rtc_sctp_connecting;
    public IMKRtcSctpConnectedCallBack on_mk_rtc_sctp_connected;
    public IMKRtcSctpFailedCallBack on_mk_rtc_sctp_failed;
    public IMKRtcSctpClosedCallBack on_mk_rtc_sctp_closed;
    public IMKRtcSctpSendCallBack on_mk_rtc_sctp_send;
    public IMKRtcSctpReceivedCallBack on_mk_rtc_sctp_received;

    public MK_EVENTS() {
        this.arena = Arena.ofShared();
        this.ptr = arena.allocate(MK_EVENTS_LAYOUT);
        ptr.fill((byte) 0);
    }

    /**
     * 注册事件监听（优化版）
     */
    public void mk_events_listen() throws Throwable {
        if (isListening) {
            return; // 避免重复注册
        }

        // 批量设置回调指针
        for (String fieldName : CALLBACK_FIELD_NAMES) {
            Object callback = getCallbackByFieldName(fieldName);
            if (callback != null) {
                MemorySegment callbackPtr = getCallbackPointer(callback);
                if (callbackPtr != MemorySegment.NULL) {
                    setCallbackPointer(fieldName, callbackPtr);
                }
            }
        }

        mk_events_listen.invokeExact(ptr);
        isListening = true;
    }

    /**
     * 动态更新单个回调（无需重新注册整个结构体）
     */
    public void updateCallback(String fieldName, Object callback) throws Throwable {
        if (!isListening) {
            // 如果还没注册，先注册
            mk_events_listen();
        }

        MemorySegment callbackPtr = callback != null ?
                getCallbackPointer(callback) : MemorySegment.NULL;
        setCallbackPointer(fieldName, callbackPtr);

        // 注意：某些实现可能需要调用更新接口，这里假设结构体指针会自动生效
    }

    /**
     * 通过字段名获取回调对象（使用预编译的字段访问）
     */
    private Object getCallbackByFieldName(String fieldName) {
        try {
            Field field = MK_EVENTS.class.getField(fieldName);
            return field.get(this);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            return null;
        }
    }

    /**
     * 获取回调指针（带缓存优化）
     */
    private MemorySegment getCallbackPointer(Object callback) throws Throwable {
        Class<?> callbackClass = callback.getClass();
        MethodHandle toUpcall = TO_UPCALL_CACHE.get(callbackClass);

        if (toUpcall == null) {
            // 查找 toUpcall 方法
            Method method = callbackClass.getMethod("toUpcall", Arena.class);
            toUpcall = MethodHandles.lookup().unreflect(method);
            TO_UPCALL_CACHE.put(callbackClass, toUpcall);
        }

        return (MemorySegment) toUpcall.invoke(callback, arena);
    }

    /**
     * 设置回调指针到结构体（使用预编译的 PathElement）
     */
    private void setCallbackPointer(String fieldName, MemorySegment callbackPtr) {
        MemoryLayout.PathElement pathElement = FIELD_PATHS.computeIfAbsent(
                fieldName,
                k -> MemoryLayout.PathElement.groupElement(k)
        );

        VarHandle varHandle = MK_EVENTS_LAYOUT.varHandle(pathElement);
        varHandle.set(ptr, 0L, callbackPtr);
    }

    /**
     * 批量设置所有回调（一次性设置，减少反射调用）
     */
    public void setAllCallbacks(Map<String, Object> callbacks) throws Throwable {
        for (Map.Entry<String, Object> entry : callbacks.entrySet()) {
            String fieldName = entry.getKey();
            Object callback = entry.getValue();
            if (callback != null) {
                Field field = MK_EVENTS.class.getField(fieldName);
                field.set(this, callback);
            }
        }
        // 重新注册
        if (isListening) {
            isListening = false;
            mk_events_listen();
        }
    }

    /**
     * 清空所有回调
     */
    public void clearCallbacks() throws Throwable {
        for (String fieldName : CALLBACK_FIELD_NAMES) {
            Field field = MK_EVENTS.class.getField(fieldName);
            field.set(this, null);
            setCallbackPointer(fieldName, MemorySegment.NULL);
        }
    }

    public MemorySegment getPointer() {
        return ptr;
    }

    public Arena getArena() {
        return arena;
    }

    public boolean isListening() {
        return isListening;
    }
}