package com.sky.zlm4j.structure;

import com.sky.zlm4j.callback.IMKAsyncCallback;
import com.sky.zlm4j.callback.IMKTimerCallback;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_THREAD {
    private static final Arena SHARED_ARENA = Arena.ofShared();
    // 使用 long 存储指针，避免 MemorySegment 对象
    private final long ptr;

    private MK_THREAD(long ptr) {
        this.ptr = ptr;
    }

    public MemorySegment getPointer() {
        return MemorySegment.ofAddress(ptr);
    }

    public static MK_THREAD of(MemorySegment ptr) {
        return ptr == null || ptr.address() == 0 ? null : new MK_THREAD(ptr.address());
    }



    // ==================== 静态工厂方法 ====================

    /**
     * 获取tcp会话对象所在事件线程
     * @param session tcp会话对象
     * @return 对象所在事件线程
     */
    public static MK_THREAD mk_thread_from_tcp_session(MK_TCP_SESSION session) throws Throwable {
        MemorySegment result = (MemorySegment) mk_thread_from_tcp_session.invokeExact(session.getPointer());
        return of(result);
    }

    /**
     * 获取tcp客户端对象所在事件线程
     * @param client tcp客户端
     * @return 对象所在事件线程
     */
    public static MK_THREAD mk_thread_from_tcp_client(MK_TCP_CLIENT client) throws Throwable {
        MemorySegment result = (MemorySegment) mk_thread_from_tcp_client.invokeExact(client.getPointer());
        return of(result);
    }

    /**
     * 根据负载均衡算法，从事件线程池中随机获取一个事件线程
     * 如果在事件线程内执行此函数将返回本事件线程
     * @return 事件线程
     */
    public static MK_THREAD mk_thread_from_pool() throws Throwable {
        MemorySegment result = (MemorySegment) mk_thread_from_pool.invokeExact();
        return of(result);
    }

    /**
     * 根据负载均衡算法，从后台线程池中随机获取一个线程
     * 后台线程用于dns解析、mp4点播时的文件解复用
     * @return 后台线程
     */
    public static MK_THREAD mk_thread_from_pool_work() throws Throwable {
        MemorySegment result = (MemorySegment) mk_thread_from_pool_work.invokeExact();
        return of(result);
    }

    // ==================== 异步/同步执行 ====================

    /**
     * 切换到事件线程并异步执行
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void mk_async_do(IMKAsyncCallback cb, MemorySegment userData) throws Throwable {
        mk_async_do.invokeExact(MemorySegment.ofAddress(ptr), cb.toUpcall(SHARED_ARENA), userData);
    }

    /**
     * 切换到事件线程并延时执行
     * @param ms 延时时间，单位毫秒
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void mk_async_do_delay(long ms, IMKAsyncCallback cb, MemorySegment userData) throws Throwable {
        mk_async_do_delay.invokeExact(MemorySegment.ofAddress(ptr), ms, cb.toUpcall(SHARED_ARENA), userData);
    }

    /**
     * 切换到事件线程并同步执行
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void mk_sync_do(IMKAsyncCallback cb, MemorySegment userData) throws Throwable {
        mk_sync_do.invokeExact(MemorySegment.ofAddress(ptr), cb.toUpcall(SHARED_ARENA), userData);
    }

    // ==================== 定时器 ====================

    /**
     * 创建定时器
     * @param delayMs 执行延时，单位毫秒
     * @param cb 回调函数，返回下一次触发延时(单位毫秒)，返回0则不再重复
     * @param userData 用户数据指针
     * @return 定时器对象
     */
    public MK_TIMER createTimer(long delayMs, IMKTimerCallback cb, MemorySegment userData) throws Throwable {
        MemorySegment result = (MemorySegment) mk_timer_create.invokeExact(
                MemorySegment.ofAddress(ptr), delayMs, cb.toUpcall(SHARED_ARENA), userData);
        return MK_TIMER.of(result);
    }

    // ==================== 线程池 ====================

    /**
     * 从线程池获取一个线程
     * @param pool 线程池
     * @return 线程
     */
    public static MK_THREAD fromThreadPool(MK_THREAD_POOL pool) throws Throwable {
        MemorySegment result = (MemorySegment) mk_thread_from_thread_pool.invokeExact(pool.getPointer());
        return of(result);
    }

}
