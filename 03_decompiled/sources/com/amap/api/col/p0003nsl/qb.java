package com.amap.api.col.p0003nsl;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qb extends qe {
    private qb(qa qaVar) {
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(qaVar.a(), qaVar);
            this.f3109a = scheduledThreadPoolExecutor;
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            nv.c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    public static qb a(qa qaVar) {
        return new qb(qaVar);
    }

    public final void a(qd qdVar, TimeUnit timeUnit) {
        ThreadPoolExecutor threadPoolExecutor;
        if (a(qdVar) || (threadPoolExecutor = this.f3109a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        qdVar.f = this.b;
        try {
            ScheduledFuture<?> scheduleAtFixedRate = ((ScheduledThreadPoolExecutor) this.f3109a).scheduleAtFixedRate(qdVar, 0L, 100L, timeUnit);
            if (scheduleAtFixedRate == null) {
                return;
            }
            a(qdVar, scheduleAtFixedRate);
        } catch (RejectedExecutionException e) {
            nv.c(e, "TPool", "addTask");
        }
    }
}
