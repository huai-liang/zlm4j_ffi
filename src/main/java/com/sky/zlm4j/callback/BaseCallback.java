package com.sky.zlm4j.callback;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;


import static com.sky.zlm4j.callback.CallbackType.*;
import static com.sky.zlm4j.core.ZLMediaKit.LINKER;
public interface BaseCallback {

    /**
     * 根据接口类获取枚举值 - 使用 switch 表达式
     * 这是性能关键路径，JVM 会进行内联和优化
     */
    private static CallbackType resolveCallbackType(Class<?> interfaceType) {
        return switch (interfaceType.getSimpleName()) {
            case "IMKCloseEventCallBack" -> CLOSE_EVENT;
            case "IMKFlowReportCallBack" -> FLOW_REPORT;
            case "IMKFrameDataRelease" -> FRAME_DATA_RELEASE;
            case "IMKFrameMergerCallBack" -> FRAME_MERGER;
            case "IMKFrameOutCallBack" -> FRAME_OUT;
            case "IMKFreeUserDataCallBack" -> FREE_USER_DATA;
            case "IMKGetStatisticCallBack" -> GET_STATISTIC;
            case "IMKH264SplitterFrame" -> H264_SPLITTER;
            case "IMKHttpAccessCallBack" -> HTTP_ACCESS;
            case "IMKHttpBeforeAccessCallBack" -> HTTP_BEFORE_ACCESS;
            case "IMKHttpRequestCallBack" -> HTTP_REQUEST;
            case "IMKLogCallBack" -> LOG;
            case "IMKMediaCloseCallBack" -> MEDIA_CLOSE;
            case "IMKMpegMuxerFrameCallBack" -> MPEG_MUXER;
            case "IMKNoFoundCallBack" -> NOT_FOUND;
            case "IMKNoReaderCallBack" -> NO_READER;
            case "IMKParserHeaderCallBack" -> PARSER_HEADER;
            case "IMKPauseEventCallBack" -> PAUSE_EVENT;
            case "IMKPlayCallBack" -> PLAY;
            case "IMKPlayEventCallBack" -> PLAY_EVENT;
            case "IMKProxyPlayerCallBack" -> PROXY_PLAYER;
            case "IMKPsDecoderFrameCallBack" -> PS_DECODER_FRAME;
            case "IMKPsDecoderStreamCallBack" -> PS_DECODER_STREAM;
            case "IMKPublishCallBack" -> PUBLISH;
            case "IMKPushEventCallBack" -> PUSH_EVENT;
            case "IMKRecordMp4CallBack" -> RECORD_MP4;
            case "IMKRecordTsCallBack" -> RECORD_TS;
            case "IMKRtcSctpClosed" -> RTC_SCTP_CLOSED;
            case "IMKRtcSctpConnected" -> RTC_SCTP_CONNECTED;
            case "IMKRtcSctpConnecting" -> RTC_SCTP_CONNECTING;
            case "IMKRtcSctpFailed" -> RTC_SCTP_FAILED;
            case "IMKRtcSctpReceived" -> RTC_SCTP_RECEIVED;
            case "IMKRtcSctpSend" -> RTC_SCTP_SEND;
            case "IMKRtpGetInfoCallBack" -> RTP_GET_INFO;
            case "IMKRtpServerConnectedCallBack" -> RTP_SERVER_CONNECTED;
            case "IMKRtpServerDetachCallBack" -> RTP_SERVER_DETACH;
            case "IMKRtspAuthCallBack" -> RTSP_AUTH;
            case "IMKRtspGetRealmCallBack" -> RTSP_GET_REALM;
            case "IMKSeekEventCallBack" -> SEEK_EVENT;
            case "IMKSendRtpStopCallBack" -> SEND_RTP_STOP;
            case "IMKShellLoginCallBack" -> SHELL_LOGIN;
            case "IMKSourceFindCallBack" -> SOURCE_FIND;
            case "IMKSourceRegisterEventCallBack" -> SOURCE_REGISTER_EVENT;
            case "IMKSourceSendRtpResultCallBack" -> SOURCE_SEND_RTP_RESULT;
            case "IMKSpeedEventCallBack" -> SPEED_EVENT;
            case "IMKStreamChangeCallBack", "AdapterStreamChangeCallback"-> STREAM_CHANGE;
            case "IMKWebRtcGetAnwerSdpCallBack" -> WEBRTC_ANSWER_SDP;
            case "IMKWebRtcGetProxyPlayerInfoCallBack" -> WEBRTC_PROXY_PLAYER_INFO;
            case "IMKWebRtcRoomKeeperDataCallBack" -> WEBRTC_ROOM_KEEPER_DATA;
            case "IMKWebRtcRoomKeeperInfoCallBack" -> WEBRTC_ROOM_KEEPER_INFO;
            default -> throw new IllegalArgumentException("Unknown callback type: " + interfaceType);
        };
    }

    /**
     * 转换为 native upcall stub
     * 使用枚举优化，O(1) 时间复杂度
     */

    default MemorySegment toUpcall(Arena arena) {
        Class<?>[] interfaces = this.getClass().getInterfaces();
        Class<?> classType;
        if (interfaces.length == 0) {
            classType = this.getClass().getSuperclass();
        }else{
            classType = interfaces[0];
        }
        try {
            CallbackType type = resolveCallbackType(classType);
            MethodHandle boundHandle = type.bindTo(this);
            return LINKER.upcallStub(boundHandle, type.getFunctionDescriptor(), arena);
        } catch (Exception e) {
            return MemorySegment.NULL;
        }
    }

}

