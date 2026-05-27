//package com.sky.zlm4j.zlm.controller;
//
//import cn.hutool.core.util.RandomUtil;
//import cn.hutool.core.util.StrUtil;
//import com.sky.zlm4j.callback.IMKWebRtcGetAnwerSdpCallBack;
//import com.sky.zlm4j.core.ZLMApi;
//import io.swagger.annotations.ApiParam;
//import jakarta.annotation.PreDestroy;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.io.IOException;
//import java.lang.foreign.Arena;
//import java.lang.foreign.MemorySegment;
//import java.util.concurrent.*;
//import java.util.concurrent.atomic.AtomicBoolean;
//
//@RestController
//@CrossOrigin("*")
//@Slf4j
//public class WebRTCController {
//
//    @Autowired
//    private HttpServletRequest request;
//
//    @Autowired
//    private HttpServletResponse response;
//
//    private int port = 8080;
//
//    // 使用共享 Arena，生命周期与应用相同
//    private final Arena sharedArena = Arena.ofShared();
//
//    // 存储活跃的回调和它们的完成状态
//    private final ConcurrentMap<String, CompletableFuture<WebRtcResult>> activeCallbacks
//            = new ConcurrentHashMap<>();
//
//    private final ScheduledExecutorService cleanupExecutor = Executors.newSingleThreadScheduledExecutor();
//
//    public static class WebRtcResult {
//        private int code;
//        private String msg;
//        private String sdp;
//
//        public WebRtcResult() {}
//        public WebRtcResult(int code, String msg) {
//            this.code = code;
//            this.msg = msg;
//        }
//
//        // getters and setters
//        public int getCode() { return code; }
//        public void setCode(int code) { this.code = code; }
//        public String getMsg() { return msg; }
//        public void setMsg(String msg) { this.msg = msg; }
//        public String getSdp() { return sdp; }
//        public void setSdp(String sdp) { this.sdp = sdp; }
//    }
//
//    @PostMapping("/index/api/webrtc")
//    public WebRtcResult webrtc(@ApiParam("应用名称") String app,
//                               @ApiParam("流标识") String stream,
//                               @ApiParam("sdp协议动作类型：play、push、echo") String type,
//                               @RequestBody String pcSdp) {
//
//        String requestId = generateRequestId();
//        CompletableFuture<WebRtcResult> future = new CompletableFuture<>();
//        activeCallbacks.put(requestId, future);
//
//        try {
//            String rtcUrl = StrUtil.format("rtc://{}:{}/{}/{}", "192.168.16.103", 8000, app, stream);
//
//            // 创建回调，使用 requestId 来识别
//            IMKWebRtcGetAnwerSdpCallBack callback = createSafeCallback(requestId);
//
//            // 使用共享 Arena（不关闭）
//            ZLMApi.mk_webrtc_get_answer_sdp(MemorySegment.NULL, callback, type, pcSdp, rtcUrl, sharedArena);
//
//            // 等待结果，超时 15 秒
//            WebRtcResult result = future.get(15, TimeUnit.SECONDS);
//            return result != null ? result : new WebRtcResult(-1, "获取sdp失败");
//
//        } catch (TimeoutException e) {
//            log.error("WebRTC 交互超时: requestId={}", requestId);
//            future.completeExceptionally(e);
//            return new WebRtcResult(-1, "获取sdp超时");
//        } catch (Exception e) {
//            log.error("WebRTC 交互异常: requestId={}", requestId, e);
//            return new WebRtcResult(-1, "获取sdp失败: " + e.getMessage());
//        } finally {
//            // 延迟清理，给回调足够的时间
//            cleanupExecutor.schedule(() -> {
//                activeCallbacks.remove(requestId);
//            }, 5, TimeUnit.SECONDS);
//        }
//    }
//
//    private IMKWebRtcGetAnwerSdpCallBack createSafeCallback(String requestId) {
//        return IMKWebRtcGetAnwerSdpCallBack.of((pointer, sdp, error) -> {
//            CompletableFuture<WebRtcResult> future = activeCallbacks.get(requestId);
//            if (future == null) {
//                log.warn("收到过期回调: requestId={}", requestId);
//                return;
//            }
//
//            WebRtcResult result = new WebRtcResult();
//            if (StrUtil.isNotBlank(error)) {
//                log.error("ZLM4J 交互 webrtc 协议失败！requestId={}, 原因：{}", requestId, error);
//                result.setCode(-1);
//                result.setMsg(error);
//            } else {
//                log.info("ZLM4J 交互 webrtc 协议成功！requestId={}", requestId);
//                result.setCode(0);
//                result.setSdp(sdp);
//            }
//            future.complete(result);
//        });
//    }
//
//    private String generateRequestId() {
//        return System.currentTimeMillis() + "_" + RandomUtil.randomString(8);
//    }
//
//    @PostMapping("/index/api/whip")
//    public void whip(String app, String stream, @RequestBody String offerSdp) {
//        String requestId = generateRequestId();
//        CompletableFuture<Void> future = new CompletableFuture<>();
//        activeCallbacks.put(requestId, new CompletableFuture<>()); // placeholder
//
//        String rtcUrl = StrUtil.format("rtc://{}:{}/{}/{}", "192.168.16.103", 8000, app, stream);
//
//        try {
//            AtomicBoolean responseSent = new AtomicBoolean(false);
//
//            IMKWebRtcGetAnwerSdpCallBack callback = IMKWebRtcGetAnwerSdpCallBack.of((pointer, sdp, error) -> {
//                if (responseSent.getAndSet(true)) {
//                    log.warn("WHIP 回调重复调用: requestId={}", requestId);
//                    return;
//                }
//
//                try {
//                    if (StrUtil.isNotBlank(error)) {
//                        log.error("ZLM4J WHIP 推流失败！requestId={}, 原因：{}", requestId, error);
//                        response.setStatus(500);
//                        response.getWriter().write("Error: " + error);
//                        return;
//                    }
//
//                    response.setContentType("application/sdp");
//                    String location = StrUtil.format("http://{}:{}/index/api/delete_webrtc?id={}&token={}",
//                            "192.168.16.103", port, "whip_" + stream, RandomUtil.randomString(8));
//                    response.setHeader("Location", location);
//                    response.setStatus(201);
//                    response.getWriter().write(sdp);
//
//                } catch (IOException e) {
//                    log.error("WHIP 响应写入失败", e);
//                }
//            });
//
//            ZLMApi.mk_webrtc_get_answer_sdp(MemorySegment.NULL, callback, "push", offerSdp, rtcUrl, sharedArena);
//
//        } finally {
//            cleanupExecutor.schedule(() -> activeCallbacks.remove(requestId), 5, TimeUnit.SECONDS);
//        }
//    }
//
//    @PostMapping("/index/api/whep")
//    public void whep(String app, String stream, @RequestBody String offerSdp) {
//        String requestId = generateRequestId();
//        String rtcUrl = StrUtil.format("rtc://{}:{}/{}/{}", "192.168.16.103", 8000, app, stream);
//
//        try {
//            AtomicBoolean responseSent = new AtomicBoolean(false);
//
//            IMKWebRtcGetAnwerSdpCallBack callback = IMKWebRtcGetAnwerSdpCallBack.of((pointer, sdp, error) -> {
//                if (responseSent.getAndSet(true)) {
//                    log.warn("WHEP 回调重复调用: requestId={}", requestId);
//                    return;
//                }
//
//                try {
//                    if (StrUtil.isNotBlank(error)) {
//                        log.error("ZLM4J WHEP 拉流失败！requestId={}, 原因：{}", requestId, error);
//                        response.setStatus(500);
//                        response.getWriter().write("Error: " + error);
//                        return;
//                    }
//
//                    response.setContentType("application/sdp");
//                    String location = StrUtil.format("http://{}:{}/index/api/delete_webrtc?id={}&token={}",
//                            "192.168.16.103", port, "whep_" + stream, RandomUtil.randomString(8));
//                    response.setHeader("Location", location);
//                    response.setStatus(201);
//                    response.getWriter().write(sdp);
//
//                } catch (IOException e) {
//                    log.error("WHEP 响应写入失败", e);
//                }
//            });
//
//            ZLMApi.mk_webrtc_get_answer_sdp(MemorySegment.NULL, callback, "play", offerSdp, rtcUrl, sharedArena);
//
//        } catch (Exception e) {
//            log.error("WHEP 请求处理异常", e);
//            try {
//                response.setStatus(500);
//                response.getWriter().write("Internal Server Error");
//            } catch (IOException ex) {
//                log.error("写入错误响应失败", ex);
//            }
//        }
//    }
//
//    @DeleteMapping("/index/api/delete_webrtc")
//    public void deleteWebrtc(String id, String token) throws IOException {
//        log.info("删除WebRTC会话: id={}, token={}", id, token);
//        // TODO: 校验 token 后删除资源
//        response.setStatus(200);
//        response.getWriter().write("");
//    }
//
//    @PreDestroy
//    public void cleanup() {
//        log.info("关闭 WebRTC Controller，清理资源...");
//        cleanupExecutor.shutdown();
//        try {
//            if (!cleanupExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
//                cleanupExecutor.shutdownNow();
//            }
//        } catch (InterruptedException e) {
//            cleanupExecutor.shutdownNow();
//            Thread.currentThread().interrupt();
//        }
//
//        // 关闭共享 Arena
//        if (sharedArena != null) {
//            sharedArena.close();
//            log.info("已关闭共享 Arena");
//        }
//    }
//}