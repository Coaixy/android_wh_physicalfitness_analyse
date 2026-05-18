package com.uyumao;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public static volatile ScheduledThreadPoolExecutor f11599a;
    public static volatile ExecutorService b;
    public static final ThreadFactory c = new a();

    public static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicInteger f11600a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Azx-" + this.f11600a.incrementAndGet());
        }
    }

    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f11601a;

        public b(Runnable runnable) {
            this.f11601a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Runnable runnable = this.f11601a;
                if (runnable != null) {
                    runnable.run();
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static ScheduledThreadPoolExecutor a() {
        if (f11599a == null) {
            synchronized (s.class) {
                try {
                    if (f11599a == null) {
                        f11599a = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), c);
                        f11599a.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f11599a.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f11599a;
    }

    public static Future<?> a(Runnable runnable) {
        try {
            if (b == null) {
                synchronized (s.class) {
                    try {
                        if (b == null) {
                            b = Executors.newSingleThreadExecutor(c);
                        }
                    } finally {
                    }
                }
            }
            return b.submit(new b(runnable));
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static void a(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            a().schedule(runnable, j, timeUnit);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
