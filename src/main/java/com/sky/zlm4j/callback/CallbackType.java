package com.sky.zlm4j.callback;

import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

public enum CallbackType {

        // ==================== 回调定义 ====================
        CLOSE_EVENT(IMKCloseEventCallBack.class, void.class, MemorySegment.class),
        FLOW_REPORT(IMKFlowReportCallBack.class, void.class,
                MemorySegment.class, long.class, long.class, int.class, MemorySegment.class),
        FRAME_DATA_RELEASE(IMKFrameDataReleaseCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class),
        FRAME_MERGER(IMKFrameMergerCallBack.class, void.class,
                MemorySegment.class, long.class, long.class, MemorySegment.class, int.class),
        FRAME_OUT(IMKFrameOutCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class),
        FREE_USER_DATA(IMKFreeUserDataCallBack.class, void.class, MemorySegment.class),
        GET_STATISTIC(IMKGetStatisticCallBack.class, void.class,
                MemorySegment.class, MemorySegment.class),
        H264_SPLITTER(IMKH264SplitterFrameCallBack.class, void.class,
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
        RTC_SCTP_CLOSED(IMKRtcSctpClosedCallBack.class, void.class, MemorySegment.class),
        RTC_SCTP_CONNECTED(IMKRtcSctpConnectedCallBack.class, void.class, MemorySegment.class),
        RTC_SCTP_CONNECTING(IMKRtcSctpConnectingCallBack.class, void.class, MemorySegment.class),
        RTC_SCTP_FAILED(IMKRtcSctpFailedCallBack.class, void.class, MemorySegment.class),
        RTC_SCTP_RECEIVED(IMKRtcSctpReceivedCallBack.class, void.class,
                MemorySegment.class, short.class, int.class, byte.class, long.class),
        RTC_SCTP_SEND(IMKRtcSctpSendCallBack.class, void.class,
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
        MethodHandle bindTo(BaseCallBack instance) {
            return rawMethodHandle.bindTo(instance);
        }

        /**
         * 获取 FunctionDescriptor
         */
        FunctionDescriptor getFunctionDescriptor() {
            return functionDescriptor;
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
