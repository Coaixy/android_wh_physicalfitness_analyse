package com.kwad.sdk.core.threads.a;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends ScheduledThreadPoolExecutor implements c {
    public static volatile boolean aXS = false;
    private final ConcurrentHashMap<Runnable, Long> aXT;
    private long aXU;
    private int aXV;

    public a(int i, ThreadFactory threadFactory) {
        super(1, threadFactory);
        this.aXT = new ConcurrentHashMap<>();
        this.aXU = 0L;
        this.aXV = 0;
    }

    @Override // com.kwad.sdk.core.threads.a.c
    public final long Ok() {
        return this.aXU;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        if (aXS && this.aXT.containsKey(runnable) && this.aXT.get(runnable) != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.aXT.get(runnable).longValue();
            if (elapsedRealtime >= 0 && elapsedRealtime < 1800000) {
                long j = this.aXU;
                int i = this.aXV;
                this.aXU = ((j * i) + elapsedRealtime) / (i + 1);
                this.aXV = i + 1;
            }
            this.aXT.remove(runnable);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (aXS) {
            this.aXT.put(runnable, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        super.execute(runnable);
    }
}
