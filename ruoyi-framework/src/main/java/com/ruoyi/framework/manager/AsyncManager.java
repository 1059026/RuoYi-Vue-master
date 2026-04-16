package com.ruoyi.framework.manager;

import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import com.ruoyi.common.utils.Threads;
import com.ruoyi.common.utils.spring.SpringUtils;

/**
 * 异步任务管理器
 *
 * @author ruoyi
 */
public class AsyncManager
{
    /**
     * 操作延迟10毫秒
     */
    private final int OPERATE_DELAY_TIME = 10;

    /**
     * 单例模式
     */
    private static class AsyncManagerHolder {
        private static final AsyncManager INSTANCE = new AsyncManager();
    }

    private AsyncManager(){}

    public static AsyncManager me()
    {
        return AsyncManagerHolder.INSTANCE;
    }

    private ScheduledExecutorService getExecutor() {
        return SpringUtils.getBean("scheduledExecutorService");
    }

    /**
     * 执行任务
     *
     * @param task 任务
     */
    public void execute(TimerTask task)
    {
        getExecutor().schedule(task, OPERATE_DELAY_TIME, TimeUnit.MILLISECONDS);
    }

    /**
     * 停止任务线程池
     */
    public void shutdown()
    {
        Threads.shutdownAndAwaitTermination(getExecutor());
    }
}