package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.*;
import java.lang.foreign.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static com.sky.zlm4j.core.ZLMediaKit.mk_events_listen;

public class MK_EVENTS implements AutoCloseable {
    public static final StructLayout MK_EVENTS_LAYOUT = MemoryLayout.structLayout(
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

    private final MemorySegment ptr;
    private final Arena arena;
    private boolean closed = false;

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
    public IMKRtcSctpConnecting on_mk_rtc_sctp_connecting;
    public IMKRtcSctpConnected on_mk_rtc_sctp_connected;
    public IMKRtcSctpFailed on_mk_rtc_sctp_failed;
    public IMKRtcSctpClosed on_mk_rtc_sctp_closed;
    public IMKRtcSctpSend on_mk_rtc_sctp_send;
    public IMKRtcSctpReceived on_mk_rtc_sctp_received;

    public MK_EVENTS() {
        this.arena = Arena.ofShared();
        this.ptr = arena.allocate(MK_EVENTS_LAYOUT);
        // 初始化为0
        ptr.fill((byte)0);
    }

    public void mk_events_listen() throws Throwable {
        // 使用反射获取所有回调字段并设置
        Field[] fields = this.getClass().getFields();
        for (Field field : fields) {
            String fieldName = field.getName();
            if (fieldName.startsWith("on_mk_") && field.get(this) != null) {
                Object callback = field.get(this);
                // 假设所有回调都有 toUpcall 方法
                Method toUpcall = callback.getClass().getMethod("toUpcall", Arena.class);
                MemorySegment callbackPtr = (MemorySegment) toUpcall.invoke(callback, arena);
                // 通过字段名设置到结构体
                MK_EVENTS_LAYOUT.varHandle(MemoryLayout.PathElement.groupElement(fieldName))
                        .set(ptr, 0, callbackPtr);
            }
        }
        mk_events_listen.invoke(ptr);
    }



    public MemorySegment getPointer() {
        return ptr;
    }

    @Override
    public void close() {
        if (!closed) {
            arena.close();
            closed = true;
        }
    }
}