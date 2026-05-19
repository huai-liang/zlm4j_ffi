package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

import static com.sky.zlm4j.core.ZLMediaKit.mk_events_listen;

public class MK_EVENTS {

    // 结构体布局
    private static final StructLayout LAYOUT = MemoryLayout.structLayout(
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

    // 回调字段名列表
    private static final String[] FIELD_NAMES = {
            "on_mk_media_changed", "on_mk_media_publish", "on_mk_media_play",
            "on_mk_media_not_found", "on_mk_media_no_reader", "on_mk_http_request",
            "on_mk_http_access", "on_mk_http_before_access", "on_mk_rtsp_get_realm",
            "on_mk_rtsp_auth", "on_mk_record_mp4", "on_mk_record_ts",
            "on_mk_shell_login", "on_mk_flow_report", "on_mk_log",
            "on_mk_media_send_rtp_stop", "on_mk_rtc_sctp_connecting",
            "on_mk_rtc_sctp_connected", "on_mk_rtc_sctp_failed",
            "on_mk_rtc_sctp_closed", "on_mk_rtc_sctp_send", "on_mk_rtc_sctp_received"
    };

    // 缓存 PathElement 和方法句柄
    private static final ConcurrentHashMap<String, MemoryLayout.PathElement> PATH_CACHE = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Class<?>, MethodHandle> UPCALL_CACHE = new ConcurrentHashMap<>();

    // 回调实例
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

    private final MemorySegment segment;
    private final Arena arena;
    private boolean listening = false;

    public MK_EVENTS() {
        this.arena = Arena.ofShared();
        this.segment = arena.allocate(LAYOUT);
        this.segment.fill((byte) 0);
    }

    // 注册所有回调
    public void mk_events_listen() {
        if (listening) return;

        for (String name : FIELD_NAMES) {
            Object callback = getFieldValue(name);
            if (callback != null) {
                try {
                    setPointer(name, toUpcall(callback));
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            }
        }

        try {
            mk_events_listen.invokeExact(segment);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        listening = true;
    }

    // 更新单个回调
    public void update(String fieldName, Object callback)  {
        if (!listening) mk_events_listen();
        setPointer(fieldName, callback == null ? MemorySegment.NULL : toUpcall(callback));
        setFieldValue(fieldName, callback);
    }

    // 获取回调指针
    private MemorySegment toUpcall(Object callback)  {
        Class<?> type = callback.getClass();
        MethodHandle handle = UPCALL_CACHE.get(type);
        if (handle == null) {
            try {
                handle = MethodHandles.lookup().unreflect(type.getMethod("toUpcall", Arena.class));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            UPCALL_CACHE.put(type, handle);
        }
        try {
            return (MemorySegment) handle.invoke(callback, arena);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // 设置指针字段
    private void setPointer(String fieldName, MemorySegment ptr) {
        var path = PATH_CACHE.computeIfAbsent(fieldName, k -> MemoryLayout.PathElement.groupElement(k));
        LAYOUT.varHandle(path).set(segment, 0L, ptr);
    }

    // 获取字段值
    private Object getFieldValue(String name) {
        try {
            return getClass().getField(name).get(this);
        } catch (Exception e) {
            return null;
        }
    }

    // 设置字段值
    private void setFieldValue(String name, Object value) {
        try {
            getClass().getField(name).set(this, value);
        } catch (Exception ignored) {}
    }

    // 清空所有回调
    public void clear() {
        for (String name : FIELD_NAMES) {
            setFieldValue(name, null);
            setPointer(name, MemorySegment.NULL);
        }
    }

    public MemorySegment getSegment() { return segment; }
    public Arena getArena() { return arena; }
    public boolean isListening() { return listening; }
}