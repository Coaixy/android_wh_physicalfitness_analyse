package com.amap.api.col.p0003nsl;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ky {
    private static volatile ky c;

    /* renamed from: a, reason: collision with root package name */
    private BlockingQueue<Runnable> f2837a = new LinkedBlockingQueue();
    private ExecutorService b;

    private ky() {
        this.b = null;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.b = new ThreadPoolExecutor(availableProcessors, availableProcessors * 2, 1L, TimeUnit.SECONDS, this.f2837a, new ThreadPoolExecutor.AbortPolicy());
    }

    public static ky a() {
        if (c == null) {
            synchronized (ky.class) {
                try {
                    if (c == null) {
                        c = new ky();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static void b() {
        if (c != null) {
            synchronized (ky.class) {
                try {
                    if (c != null) {
                        c.b.shutdownNow();
                        c.b = null;
                        c = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void a(Runnable runnable) {
        ExecutorService executorService = this.b;
        if (executorService != null) {
            executorService.execute(runnable);
        }
    }
}
