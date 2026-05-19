package com.sky.zlm4j.structure;



import com.sky.zlm4j.callback.IMKAsyncCallBack;
import com.sky.zlm4j.callback.IMKTimerCallBack;
import com.sky.zlm4j.core.ZLMediaKit;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static com.sky.zlm4j.core.ZLMediaKit.*;

public class MK_THREAD  extends  Struct<MK_THREAD>{
    private MK_THREAD(long ptr) {
        super(ptr);
    }

    public static MK_THREAD of(MemorySegment ptr) {
        return of(ptr, MK_THREAD::new);
    }

    public static MK_THREAD of(long ptr) {
        return of(ptr, MK_THREAD::new);
    }

    // ==================== 静态工厂方法 ====================
    /**
     * 获取tcp会话对象所在事件线程
     * @param session tcp会话对象
     * @return 对象所在事件线程
     */
    public static MK_THREAD mk_thread_from_tcp_session(MK_TCP_SESSION session)  {
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_thread_from_tcp_session.invokeExact(session.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 获取tcp客户端对象所在事件线程
     * @param client tcp客户端
     * @return 对象所在事件线程
     */
    public static MK_THREAD mk_thread_from_tcp_client(MK_TCP_CLIENT client)  {
        MemorySegment result ;
        try {
            result = (MemorySegment) ZLMediaKit.mk_thread_from_tcp_client.invokeExact(client.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 根据负载均衡算法，从事件线程池中随机获取一个事件线程
     * 如果在事件线程内执行此函数将返回本事件线程
     * @return 事件线程
     */
    public static MK_THREAD mk_thread_from_pool()  {
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_thread_from_pool.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    /**
     * 根据负载均衡算法，从后台线程池中随机获取一个线程
     * 后台线程用于dns解析、mp4点播时的文件解复用
     * @return 后台线程
     */
    public static MK_THREAD mk_thread_from_pool_work()  {
        MemorySegment result ;
        try {
            result = (MemorySegment) ZLMediaKit.mk_thread_from_pool_work.invokeExact();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

    // ==================== 异步/同步执行 ====================

    /**
     * 切换到事件线程并异步执行
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void mk_async_do(IMKAsyncCallBack cb, MemorySegment userData)  {
        try {
            mk_async_do.invokeExact(MemorySegment.ofAddress(ptr), cb.toUpcall(SHARED_ARENA), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 切换到事件线程并延时执行
     * @param ms 延时时间，单位毫秒
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void mk_async_do_delay(long ms, IMKAsyncCallBack cb, MemorySegment userData)  {
        try {
            mk_async_do_delay.invokeExact(MemorySegment.ofAddress(ptr), ms, cb.toUpcall(SHARED_ARENA), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 切换到事件线程并同步执行
     * @param cb 回调函数
     * @param userData 用户数据指针
     */
    public void mk_sync_do(IMKAsyncCallBack cb, MemorySegment userData)  {
        try {
            mk_sync_do.invokeExact(MemorySegment.ofAddress(ptr), cb.toUpcall(SHARED_ARENA), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    // ==================== 定时器 ====================

    /**
     * 创建定时器
     * @param delayMs 执行延时，单位毫秒
     * @param cb 回调函数，返回下一次触发延时(单位毫秒)，返回0则不再重复
     * @param userData 用户数据指针
     * @return 定时器对象
     */
    public MK_TIMER mk_timer_create(long delayMs, IMKTimerCallBack cb, MemorySegment userData)  {
        MemorySegment result;
        try {
            result = (MemorySegment) mk_timer_create.invokeExact(
                    MemorySegment.ofAddress(ptr), delayMs, cb.toUpcall(SHARED_ARENA), userData);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return MK_TIMER.of(result);
    }

    // ==================== 线程池 ====================

    /**
     * 从线程池获取一个线程
     * @param pool 线程池
     * @return 线程
     */
    public static MK_THREAD mk_thread_from_thread_pool(MK_THREAD_POOL pool)  {
        MemorySegment result;
        try {
            result = (MemorySegment) ZLMediaKit.mk_thread_from_thread_pool.invokeExact(pool.getPointer());
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return of(result);
    }

}
