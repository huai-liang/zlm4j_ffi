package com.sky.zlm4j.callback;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.util.Map;

import static com.sky.zlm4j.core.ZLMediaKit.LINKER;
public interface BaseCallback {

    enum CallbackType {
        // ==================== 回调定义 ====================
        CLOSE_EVENT(IMKCloseEventCallBack.class, void.class, MemorySegment.class),
        FLOW_REPORT(IMKFlowReportCallBack.class, void.class,
                MemorySegment.class, long.class, long.class, int.class, MemorySegment.class),
        FRAME_DATA_RELEASE(IMKFrameDataRelease.class, void.class,
                MemorySegment.class, MemorySegment.class),
        FRAME_MERGER(IMKFrameMergerCallBack.class, void.class,
                MemorySegment.class, long.class, long.class, MemorySegment.class, int.class),
        FRAME_OUT(IMKFrameOutCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class),
        FREE_USER_DATA(IMKFreeUserDataCallBack.class, void.class, MemorySegment.class),
        GET_STATISTIC(IMKGetStatisticCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class),
        H264_SPLITTER(IMKH264SplitterFrame.class, void.class,
                MemorySegment.class, MemorySegment.class, MemorySegment.class, int.class),
        HTTP_ACCESS(IMKHttpAccessCallBack.class, void.class,
                MemorySegment.class, String.class, int.class, MemorySegment.class, MemorySegment.class),
        HTTP_BEFORE_ACCESS(IMKHttpBeforeAccessCallBack.class, void.class,
                MemorySegment.class, String.class, MemorySegment.class),
        HTTP_REQUEST(IMKHttpRequestCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class, MemorySegment.class, MemorySegment.class),
        LOG(IMKLogCallBack.class, void.class,
                int.class, String.class, int.class, String.class, String.class),
        MEDIA_CLOSE(IMKMediaCloseCallBack.class, void.class, MemorySegment.class),
        MPEG_MUXER(IMKMpegMuxerFrameCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class, MemorySegment.class, long.class, long.class, int.class),
        NOT_FOUND(IMKNoFoundCallBack.class, int.class,
                MemorySegment.class, MemorySegment.class),
        NO_READER(IMKNoReaderCallBack.class, void.class, MemorySegment.class),
        PARSER_HEADER(IMKParserHeaderCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class),
        PAUSE_EVENT(IMKPauseEventCallBack.class, void.class,
                MemorySegment.class, int.class),
        PLAY(IMKPlayCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class, MemorySegment.class),
        PLAY_EVENT(IMKPlayEventCallBack.class, void.class,
                MemorySegment.class, int.class, String.class, MemorySegment.class, int.class),
        PROXY_PLAYER(IMKProxyPlayerCallBack.class, void.class,
                MemorySegment.class, int.class, MemorySegment.class, int.class),
        PS_DECODER_FRAME(IMKPsDecoderFrameCallBack.class, void.class,
                MemorySegment.class, int.class, int.class, int.class, long.class, long.class, MemorySegment.class, long.class),
        PS_DECODER_STREAM(IMKPsDecoderStreamCallBack.class, void.class,
                MemorySegment.class, int.class, int.class, MemorySegment.class, long.class, int.class),
        PUBLISH(IMKPublishCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class, MemorySegment.class),
        PUSH_EVENT(IMKPushEventCallBack.class, void.class,
                MemorySegment.class, int.class, String.class),
        RECORD_MP4(IMKRecordMp4CallBack.class, void.class, MemorySegment.class),
        RECORD_TS(IMKRecordTsCallBack.class, void.class, MemorySegment.class),
        RTC_SCTP_CLOSED(IMKRtcSctpClosed.class, void.class, MemorySegment.class),
        RTC_SCTP_CONNECTED(IMKRtcSctpConnected.class, void.class, MemorySegment.class),
        RTC_SCTP_CONNECTING(IMKRtcSctpConnecting.class, void.class, MemorySegment.class),
        RTC_SCTP_FAILED(IMKRtcSctpFailed.class, void.class, MemorySegment.class),
        RTC_SCTP_RECEIVED(IMKRtcSctpReceived.class, void.class,
                MemorySegment.class, short.class, int.class, byte.class, long.class),
        RTC_SCTP_SEND(IMKRtcSctpSend.class, void.class,
                MemorySegment.class, byte.class, long.class),
        RTP_GET_INFO(IMKRtpGetInfoCallBack.class, void.class,
                int.class, String.class, short.class, String.class, short.class, String.class),
        RTP_SERVER_CONNECTED(IMKRtpServerConnectedCallBack.class, void.class,
                MemorySegment.class, int.class, String.class, int.class),
        RTP_SERVER_DETACH(IMKRtpServerDetachCallBack.class, void.class, MemorySegment.class),
        RTSP_AUTH(IMKRtspAuthCallBack.class, void.class,
                MemorySegment.class, String.class, String.class, int.class, MemorySegment.class, MemorySegment.class),
        RTSP_GET_REALM(IMKRtspGetRealmCallBack.class, void.class,
                MemorySegment.class, String.class, String.class, int.class, MemorySegment.class, MemorySegment.class),
        SEEK_EVENT(IMKSeekEventCallBack.class, int.class,
                MemorySegment.class, int.class),
        SEND_RTP_STOP(IMKSendRtpStopCallBack.class, void.class,
                String.class, String.class, String.class, String.class, int.class, String.class),
        SHELL_LOGIN(IMKShellLoginCallBack.class, void.class,
                String.class, String.class, MemorySegment.class, MemorySegment.class),
        SOURCE_FIND(IMKSourceFindCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class),
        SOURCE_REGISTER_EVENT(IMKSourceRegisterEventCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class, int.class),
        SOURCE_SEND_RTP_RESULT(IMKSourceSendRtpResultCallBack.class, void.class,
                MemorySegment.class, short.class, int.class, String.class),
        SPEED_EVENT(IMKSpeedEventCallBack.class, void.class,
                MemorySegment.class, float.class),
        STREAM_CHANGE(IMKStreamChangeCallBack.class, void.class,
                int.class, MemorySegment.class),
        WEBRTC_ANSWER_SDP(IMKWebRtcGetAnwerSdpCallBack.class, void.class,
                MemorySegment.class, String.class, String.class),
        WEBRTC_PROXY_PLAYER_INFO(IMKWebRtcGetProxyPlayerInfoCallBack.class, void.class,
                String.class, String.class),
        WEBRTC_ROOM_KEEPER_DATA(IMKWebRtcRoomKeeperDataCallBack.class, void.class,
                String.class),
        WEBRTC_ROOM_KEEPER_INFO(IMKWebRtcRoomKeeperInfoCallBack.class, void.class,
                MemorySegment.class, String.class, String.class);

        // 元数据缓存
        private final Class<?> interfaceType;//Java 回调接口的 Class 对象
        private final Class<?> returnType;//返回值类型
        private final Class<?>[] paramTypes;//参数类型数组
        private final FunctionDescriptor functionDescriptor;//FFM API 用的函数描述符
        private final MethodHandle rawMethodHandle;//未绑定的 MethodHandle

        /**
         * 枚举构造时即完成所有反射工作
         * 确保运行时零开销
         */
        CallbackType(Class<?> interfaceType, Class<?> returnType, Class<?>... paramTypes) {
            this.interfaceType = interfaceType;
            this.returnType = returnType;
            this.paramTypes = paramTypes;
            this.functionDescriptor = createFunctionDescriptor(returnType, paramTypes);
            this.rawMethodHandle = createRawMethodHandle(interfaceType);
        }

        /**
         * 创建 FunctionDescriptor（枚举构造时执行一次）
         */
        private static FunctionDescriptor createFunctionDescriptor(Class<?> returnType, Class<?>[] paramTypes) {
            MemoryLayout[] paramLayouts = new MemoryLayout[paramTypes.length];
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
         * 创建原始 MethodHandle（枚举构造时执行一次）
         */
        private static MethodHandle createRawMethodHandle(Class<?> interfaceType) {
            try {
                Method method = interfaceType.getDeclaredMethods()[0];
                return MethodHandles.lookup().unreflect(method);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Failed to create MethodHandle for " + interfaceType, e);
            }
        }

        /**
         * 获取绑定特定实例后的 MethodHandle
         * 使用 MethodHandle.bindTo 快速绑定
         */
        MethodHandle bindTo(BaseCallback instance) {
            return rawMethodHandle.bindTo(instance);
        }

        /**
         * 获取 FunctionDescriptor
         */
        FunctionDescriptor getFunctionDescriptor() {
            return functionDescriptor;
        }
        /**
         * 根据接口类获取枚举值 - 使用 switch 表达式
         * 这是性能关键路径，JVM 会进行内联和优化
         */
        private static CallbackType fromInterface(Class<?> interfaceType) {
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
                case "IMKStreamChangeCallBack" -> STREAM_CHANGE;
                case "IMKWebRtcGetAnwerSdpCallBack" -> WEBRTC_ANSWER_SDP;
                case "IMKWebRtcGetProxyPlayerInfoCallBack" -> WEBRTC_PROXY_PLAYER_INFO;
                case "IMKWebRtcRoomKeeperDataCallBack" -> WEBRTC_ROOM_KEEPER_DATA;
                case "IMKWebRtcRoomKeeperInfoCallBack" -> WEBRTC_ROOM_KEEPER_INFO;
                default -> throw new IllegalArgumentException("Unknown callback type: " + interfaceType);
            };
        }




        /**
         * Java 类型转 MemoryLayout - 内联优化
         */
        private static MemoryLayout toMemoryLayout(Class<?> type) {
            if (type == MemorySegment.class) return ValueLayout.ADDRESS;
            if (type == int.class || type == Integer.class) return ValueLayout.JAVA_INT;
            if (type == long.class || type == Long.class) return ValueLayout.JAVA_LONG;
            if (type == short.class || type == Short.class) return ValueLayout.JAVA_SHORT;
            if (type == byte.class || type == Byte.class) return ValueLayout.JAVA_BYTE;
            if (type == float.class || type == Float.class) return ValueLayout.JAVA_FLOAT;
            if (type == double.class || type == Double.class) return ValueLayout.JAVA_DOUBLE;
            if (type == boolean.class || type == Boolean.class) return ValueLayout.JAVA_BOOLEAN;
            return ValueLayout.ADDRESS;  // String 或其他引用类型
        }
    }

    /**
     * 转换为 native upcall stub
     * 使用枚举优化，O(1) 时间复杂度
     */

    default MemorySegment toUpcall(Arena arena) {
        if (this.getClass().getInterfaces().length==0) return null;
        CallbackType callbackType = CallbackType.fromInterface(this.getClass().getInterfaces()[0]);
        // 3. 直接创建 upcall stub（无需 Map 查找）
        return LINKER.upcallStub(callbackType.bindTo(this), callbackType.getFunctionDescriptor(), arena);
    }
}

