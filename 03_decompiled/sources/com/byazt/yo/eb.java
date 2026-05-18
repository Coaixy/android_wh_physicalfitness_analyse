package com.byazt.yo;

import com.byazt.id.v;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 440, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends ScheduledThreadPoolExecutor {
    public final ConcurrentHashMap st;

    public eb(int i, ThreadFactory threadFactory) {
        super(i, new com.byazt.pm.k(threadFactory, 8));
        this.st = new ConcurrentHashMap();
        st();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean z) {
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public RunnableScheduledFuture decorateTask(Runnable runnable, RunnableScheduledFuture runnableScheduledFuture) {
        if (!v.ix.eb()) {
            return super.decorateTask(runnable, runnableScheduledFuture);
        }
        RunnableScheduledFuture runnableScheduledFuture2 = (RunnableScheduledFuture) this.st.get(runnable);
        if (runnableScheduledFuture2 != null) {
            return runnableScheduledFuture2;
        }
        RunnableScheduledFuture decorateTask = super.decorateTask(runnable, runnableScheduledFuture);
        this.st.put(runnable, decorateTask);
        return decorateTask;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        if (!v.ix.eb()) {
            return super.schedule(runnable, j, timeUnit);
        }
        try {
            ScheduledFuture<?> schedule = super.schedule(runnable, j, timeUnit);
            this.st.remove(runnable);
            return schedule;
        } catch (OutOfMemoryError unused) {
            com.byazt.id.k.st.st("PThreadScheduledThreadPoolExecutor");
            v vVar = v.ix;
            vVar.sl().schedule(new Runnable() { // from class: com.byazt.yo.eb.1
                @Override // java.lang.Runnable
                public void run() {
                    eb.super.schedule(runnable, j, timeUnit);
                    eb.this.st.remove(runnable);
                }
            }, vVar.k(), TimeUnit.MILLISECONDS);
            return (ScheduledFuture) this.st.get(runnable);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        if (!v.ix.eb()) {
            return super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledFuture<?> scheduleAtFixedRate = super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
            this.st.remove(runnable);
            return scheduleAtFixedRate;
        } catch (OutOfMemoryError unused) {
            com.byazt.id.k.st.st("PThreadScheduledThreadPoolExecutor");
            v vVar = v.ix;
            vVar.sl().schedule(new Runnable() { // from class: com.byazt.yo.eb.2
                @Override // java.lang.Runnable
                public void run() {
                    eb.super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
                    eb.this.st.remove(runnable);
                }
            }, vVar.k(), TimeUnit.MILLISECONDS);
            return (ScheduledFuture) this.st.get(runnable);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        if (!v.ix.eb()) {
            return super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledFuture<?> scheduleWithFixedDelay = super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
            this.st.remove(runnable);
            return scheduleWithFixedDelay;
        } catch (OutOfMemoryError unused) {
            com.byazt.id.k.st.st("PThreadScheduledThreadPoolExecutor");
            v vVar = v.ix;
            vVar.sl().schedule(new Runnable() { // from class: com.byazt.yo.eb.3
                @Override // java.lang.Runnable
                public void run() {
                    eb.super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
                    eb.this.st.remove(runnable);
                }
            }, vVar.k(), TimeUnit.MILLISECONDS);
            return (ScheduledFuture) this.st.get(runnable);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(new com.byazt.pm.k(threadFactory, 8));
    }

    private void st() {
        if (!v.ix.eb() || allowsCoreThreadTimeOut()) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        super.setKeepAliveTime(Math.max(10L, getKeepAliveTime(timeUnit)), timeUnit);
        super.allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    public RunnableScheduledFuture decorateTask(Callable callable, RunnableScheduledFuture runnableScheduledFuture) {
        if (v.ix.eb()) {
            RunnableScheduledFuture runnableScheduledFuture2 = (RunnableScheduledFuture) this.st.get(callable);
            if (runnableScheduledFuture2 != null) {
                return runnableScheduledFuture2;
            }
            RunnableScheduledFuture decorateTask = super.decorateTask(callable, runnableScheduledFuture);
            this.st.put(callable, decorateTask);
            return decorateTask;
        }
        return super.decorateTask(callable, runnableScheduledFuture);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j, final TimeUnit timeUnit) {
        if (v.ix.eb()) {
            try {
                ScheduledFuture schedule = super.schedule(callable, j, timeUnit);
                this.st.remove(callable);
                return schedule;
            } catch (OutOfMemoryError unused) {
                com.byazt.id.k.st.st("PThreadScheduledThreadPoolExecutor");
                v vVar = v.ix;
                vVar.sl().schedule(new Runnable() { // from class: com.byazt.yo.eb.4
                    @Override // java.lang.Runnable
                    public void run() {
                        eb.super.schedule(callable, j, timeUnit);
                        eb.this.st.remove(callable);
                    }
                }, vVar.k(), TimeUnit.MILLISECONDS);
                return (ScheduledFuture) this.st.get(callable);
            }
        }
        return super.schedule(callable, j, timeUnit);
    }
}
