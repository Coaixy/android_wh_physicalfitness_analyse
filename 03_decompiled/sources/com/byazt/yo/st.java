package com.byazt.yo;

import com.byazt.id.v;
import com.byazt.pm.re;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 440, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ThreadPoolExecutor implements com.byazt.id.ix {
    public static final RejectedExecutionHandler st = new RejectedExecutionHandler() { // from class: com.byazt.yo.st.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor != null && (threadPoolExecutor instanceof ScheduledThreadPoolExecutor) && threadPoolExecutor.getCorePoolSize() == 1) {
                v vVar = v.ix;
                ScheduledExecutorService sl = vVar.sl();
                if (sl.isShutdown() || sl.isTerminated()) {
                    vVar.lg().execute(runnable);
                } else {
                    sl.execute(runnable);
                }
            } else {
                v.ix.lg().execute(runnable);
            }
            v.ix.mi();
        }
    };
    public com.byazt.id.ix ix;

    public st(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, blockingQueue, threadFactory, st);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void allowCoreThreadTimeOut(boolean z) {
        this.ix.allowCoreThreadTimeOut(z);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public boolean allowsCoreThreadTimeOut() {
        return this.ix.allowsCoreThreadTimeOut();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.ix.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor, com.byazt.id.ix
    public void execute(Runnable runnable) {
        this.ix.execute(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public int getActiveCount() {
        return this.ix.getActiveCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public long getCompletedTaskCount() {
        return this.ix.getCompletedTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public int getCorePoolSize() {
        return this.ix.getCorePoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public long getKeepAliveTime(TimeUnit timeUnit) {
        return this.ix.getKeepAliveTime(timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public int getLargestPoolSize() {
        return this.ix.getLargestPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public int getMaximumPoolSize() {
        return this.ix.getMaximumPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public int getPoolSize() {
        return this.ix.getPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public BlockingQueue<Runnable> getQueue() {
        return this.ix.getQueue();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public RejectedExecutionHandler getRejectedExecutionHandler() {
        return this.ix.getRejectedExecutionHandler();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public long getTaskCount() {
        return this.ix.getTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public ThreadFactory getThreadFactory() {
        return this.ix.getThreadFactory();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public boolean isShutdown() {
        return this.ix.isShutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public boolean isTerminated() {
        return this.ix.isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public boolean isTerminating() {
        return this.ix.isTerminating();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public int prestartAllCoreThreads() {
        return this.ix.prestartAllCoreThreads();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public boolean prestartCoreThread() {
        return this.ix.prestartCoreThread();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void purge() {
        this.ix.purge();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public boolean remove(Runnable runnable) {
        return this.ix.remove(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void setCorePoolSize(int i) {
        this.ix.setCorePoolSize(i);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        this.ix.setKeepAliveTime(j, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void setMaximumPoolSize(int i) {
        this.ix.setMaximumPoolSize(i);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        this.ix.setRejectedExecutionHandler(rejectedExecutionHandler);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.ix.setThreadFactory(threadFactory);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public void shutdown() {
        com.byazt.id.ix ixVar = this.ix;
        if (ixVar != null) {
            ixVar.shutdown();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public List<Runnable> shutdownNow() {
        return this.ix.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public Future<?> submit(Runnable runnable) {
        return this.ix.submit(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public String toString() {
        com.byazt.id.ix ixVar = this.ix;
        return ixVar != null ? ixVar.toString() : super.toString();
    }

    public st(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.ix = new re(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler, this);
        v.ix.mi();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public <T> Future<T> submit(Callable<T> callable) {
        return this.ix.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.ix.submit(runnable, t);
    }
}
