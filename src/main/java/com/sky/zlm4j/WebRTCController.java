//package com.sky.zlm4j.zlm.controller;
//
//import cn.hutool.core.util.RandomUtil;
//import cn.hutool.core.util.StrUtil;
//import com.sky.zlm4j.callback.IMKWebRtcGetAnwerSdpCallBack;
//import com.sky.zlm4j.core.ZLMApi;
//import jakarta.annotation.PreDestroy;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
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
//    @Value("${zlm.websocket.port:8080}")
//    private int port;
//
//    @Value("${zlm.websocket.host:192.168.16.103}")
//    private String zlmHost;
//
//    @Value("${zlm.websocket.ws-port:8000}")
//    private int zlmWsPort;
//
//    // 使用共享 Arena，生命周期与应用相同
//    private final Arena sharedArena = Arena.ofShared();
//
//    // 使用 Caffeine 或 Guava 的 Cache 替代 ConcurrentHashMap，自动过期清理
//    private final ConcurrentMap<String, CompletableFuture<WebRtcResult>> activeCallbacks
//            = new ConcurrentHashMap<>();
//
//    // 复用线程池，使用核心线程数较小的池
//    private final ScheduledExecutorService cleanupExecutor = Executors.newScheduledThreadPool(
//            1,  // 单线程足够
//            r -> {
//                Thread t = new Thread(r, "webrtc-cleanup");
//                t.setDaemon(true);
//                return t;
//            }
//    );
//
//    // 用于异步写入响应的线程池
//    private final ExecutorService asyncResponseExecutor = Executors.newCachedThreadPool(
//            r -> {
//                Thread t = new Thread(r, "webrtc-response");
//                t.setDaemon(true);
//                return t;
//            }
//    );
//
//    // 复用回调对象，减少对象创建
//    private static final int CALLBACK_TIMEOUT_SECONDS = 10;
//    private static final int CLEANUP_DELAY_SECONDS = 3;
//
//    public static class WebRtcResult {
//        private int code;
//        private String msg;
//        private String sdp;
//
//        // 对象池复用（可选，根据实际压力决定是否启用）
//        public WebRtcResult() {}
//
//        public WebRtcResult(int code, String msg) {
//            this.code = code;
//            this.msg = msg;
//        }
//
//        public void reset() {
//            this.code = 0;
//            this.msg = null;
//            this.sdp = null;
//        }
//
//        // getters/setters...
//        public int getCode() { return code; }
//        public void setCode(int code) { this.code = code; }
//        public String getMsg() { return msg; }
//        public void setMsg(String msg) { this.msg = msg; }
//        public String getSdp() { return sdp; }
//        public void setSdp(String sdp) { this.sdp = sdp; }
//    }
//
//    /**
//     * WebSocket 信令端点 - 获取 SDP Answer
//     * 优化：减少字符串格式化、复用对象、异步处理
//     */
//    @PostMapping("/index/api/webrtc")
//    public WebRtcResult webrtc(@RequestParam String app,
//                               @RequestParam String stream,
//                               @RequestParam String type,
//                               @RequestBody String pcSdp) {
//
//        String requestId = generateRequestId();
//        CompletableFuture<WebRtcResult> future = new CompletableFuture<>();
//        activeCallbacks.put(requestId, future);
//
//        try {
//            // 预分配 StringBuilder 减少内存分配
//            String wsUrl = buildWebSocketUrl(app, stream);
//
//            // 创建回调
//            IMKWebRtcGetAnwerSdpCallBack callback = createSafeCallback(requestId);
//
//            // 调用 ZLM 获取 answer SDP
//            ZLMApi.mk_webrtc_get_answer_sdp(MemorySegment.NULL, callback, type, pcSdp, wsUrl);
//
//            // 等待结果，减少超时时间避免长时间阻塞
//            WebRtcResult result = future.get(CALLBACK_TIMEOUT_SECONDS, TimeUnit.SECONDS);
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
//            // 延迟清理，避免回调完成前被移除
//            scheduleCleanup(requestId);
//        }
//    }
//
//    /**
//     * WHIP 推流 - 优化异步响应，减少阻塞
//     */
//    @PostMapping("/index/api/whip")
//    public void whip(@RequestParam String app,
//                     @RequestParam String stream,
//                     @RequestBody String offerSdp) {
//
//        String requestId = generateRequestId();
//        String wsUrl = buildWebSocketUrl(app, stream);
//
//        // 立即提交到异步线程池，释放容器线程
//        asyncResponseExecutor.submit(() -> {
//            try {
//                processWhipInternal(requestId, wsUrl, stream, offerSdp);
//            } catch (Exception e) {
//                log.error("WHIP 请求处理异常: requestId={}", requestId, e);
//                writeErrorResponse("Internal Server Error");
//            }
//        });
//    }
//
//    private void processWhipInternal(String requestId, String wsUrl, String stream, String offerSdp) {
//        AtomicBoolean responseSent = new AtomicBoolean(false);
//
//        IMKWebRtcGetAnwerSdpCallBack callback = IMKWebRtcGetAnwerSdpCallBack.of((pointer, sdp, error) -> {
//            if (responseSent.getAndSet(true)) {
//                log.warn("WHIP 回调重复调用: requestId={}", requestId);
//                return;
//            }
//
//            if (StrUtil.isNotBlank(error)) {
//                log.error("ZLM4J WHIP 推流失败！requestId={}, 原因：{}", requestId, error);
//                writeErrorResponse("Error: " + error);
//                return;
//            }
//
//            // 成功响应
//            try {
//                response.setContentType("application/sdp");
//                response.setStatus(201);
//                response.setHeader("Location", buildDeleteUrl("whip", stream));
//                response.getWriter().write(sdp);
//            } catch (IOException e) {
//                log.error("WHIP 响应写入失败: requestId={}", requestId, e);
//            }
//        });
//
//        ZLMApi.mk_webrtc_get_answer_sdp(MemorySegment.NULL, callback, "push", offerSdp, wsUrl);
//        scheduleCleanup(requestId);
//    }
//
//    /**
//     * WHEP 拉流 - 优化异步响应
//     */
//    @PostMapping("/index/api/whep")
//    public void whep(@RequestParam String app,
//                     @RequestParam String stream,
//                     @RequestBody String offerSdp) {
//
//        String requestId = generateRequestId();
//        String wsUrl = buildWebSocketUrl(app, stream);
//
//        asyncResponseExecutor.submit(() -> {
//            try {
//                processWhepInternal(requestId, wsUrl, stream, offerSdp);
//            } catch (Exception e) {
//                log.error("WHEP 请求处理异常: requestId={}", requestId, e);
//                writeErrorResponse("Internal Server Error");
//            }
//        });
//    }
//
//    private void processWhepInternal(String requestId, String wsUrl, String stream, String offerSdp) {
//        AtomicBoolean responseSent = new AtomicBoolean(false);
//
//        IMKWebRtcGetAnwerSdpCallBack callback = IMKWebRtcGetAnwerSdpCallBack.of((pointer, sdp, error) -> {
//            if (responseSent.getAndSet(true)) {
//                log.warn("WHEP 回调重复调用: requestId={}", requestId);
//                return;
//            }
//
//            if (StrUtil.isNotBlank(error)) {
//                log.error("ZLM4J WHEP 拉流失败！requestId={}, 原因：{}", requestId, error);
//                writeErrorResponse("Error: " + error);
//                return;
//            }
//
//            try {
//                response.setContentType("application/sdp");
//                response.setStatus(201);
//                response.setHeader("Location", buildDeleteUrl("whep", stream));
//                response.getWriter().write(sdp);
//            } catch (IOException e) {
//                log.error("WHEP 响应写入失败: requestId={}", requestId, e);
//            }
//        });
//
//        ZLMApi.mk_webrtc_get_answer_sdp(MemorySegment.NULL, callback, "play", offerSdp, wsUrl);
//        scheduleCleanup(requestId);
//    }
//
//    private IMKWebRtcGetAnwerSdpCallBack createSafeCallback(String requestId) {
//        return IMKWebRtcGetAnwerSdpCallBack.of((pointer, sdp, error) -> {
//            CompletableFuture<WebRtcResult> future = activeCallbacks.get(requestId);
//            if (future == null || future.isDone()) {
//                log.warn("收到过期或已完成回调: requestId={}", requestId);
//                return;
//            }
//
//            WebRtcResult result = new WebRtcResult();
//            if (StrUtil.isNotBlank(error)) {
//                log.error("ZLM4J 交互 webrtc 协议失败！requestId={}, 原因：{}", requestId, error);
//                result.setCode(-1);
//                result.setMsg(error);
//            } else {
//                if (log.isDebugEnabled()) {
//                    log.debug("ZLM4J 交互 webrtc 协议成功！requestId={}", requestId);
//                }
//                result.setCode(0);
//                result.setSdp(sdp);
//            }
//            future.complete(result);
//        });
//    }
//
//    // 优化字符串构建，减少临时对象
//    private String buildWebSocketUrl(String app, String stream) {
//        // 使用 StringBuilder 预分配大小
//        StringBuilder sb = new StringBuilder(64);
//        sb.append("ws://").append(zlmHost).append(':').append(zlmWsPort)
//                .append('/').append(app).append('/').append(stream);
//        return sb.toString();
//    }
//
//    private String buildDeleteUrl(String prefix, String stream) {
//        StringBuilder sb = new StringBuilder(96);
//        sb.append("ws://").append(zlmHost).append(':').append(port)
//                .append("/index/api/delete_webrtc?id=").append(prefix).append('_').append(stream)
//                .append("&token=").append(RandomUtil.randomString(8));
//        return sb.toString();
//    }
//
//    private String generateRequestId() {
//        // 使用 ThreadLocal Random 减少竞争
//        return String.valueOf(System.currentTimeMillis()) + '_' + RandomUtil.randomString(6);
//    }
//
//    private void scheduleCleanup(String requestId) {
//        cleanupExecutor.schedule(() -> {
//            CompletableFuture<WebRtcResult> removed = activeCallbacks.remove(requestId);
//            if (removed != null && !removed.isDone()) {
//                removed.completeExceptionally(new TimeoutException("Request timeout"));
//            }
//        }, CLEANUP_DELAY_SECONDS, TimeUnit.SECONDS);
//    }
//
//    private void writeErrorResponse(String message) {
//        try {
//            response.setStatus(500);
//            response.setContentType("text/plain");
//            response.getWriter().write(message);
//        } catch (IOException ex) {
//            log.error("写入错误响应失败", ex);
//        }
//    }
//
//    @DeleteMapping("/index/api/delete_webrtc")
//    public void deleteWebrtc(@RequestParam String id, @RequestParam String token) {
//        if (log.isDebugEnabled()) {
//            log.debug("删除WebRTC会话: id={}, token={}", id, token);
//        }
//        response.setStatus(200);
//    }
//
//    @PreDestroy
//    public void cleanup() {
//        log.info("关闭 WebRTC Controller，清理资源...");
//
//        // 取消所有等待的回调
//        activeCallbacks.forEach((id, future) -> {
//            if (!future.isDone()) {
//                future.cancel(true);
//            }
//        });
//        activeCallbacks.clear();
//
//        // 关闭线程池
//        shutdownExecutor(cleanupExecutor, "cleanup");
//        shutdownExecutor(asyncResponseExecutor, "response");
//
//        if (sharedArena != null) {
//            sharedArena.close();
//            log.info("已关闭共享 Arena");
//        }
//    }
//
//    private void shutdownExecutor(ExecutorService executor, String name) {
//        if (executor != null && !executor.isShutdown()) {
//            executor.shutdown();
//            try {
//                if (!executor.awaitTermination(3, TimeUnit.SECONDS)) {
//                    executor.shutdownNow();
//                    log.warn("{} 线程池强制关闭", name);
//                }
//            } catch (InterruptedException e) {
//                executor.shutdownNow();
//                Thread.currentThread().interrupt();
//                log.warn("{} 线程池关闭被中断", name);
//            }
//        }
//    }
//}