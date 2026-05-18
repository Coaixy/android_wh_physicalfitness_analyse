package com.getui.gs.h;

import java.lang.Thread;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f4601a = new AtomicInteger(1);
    private final ScheduledThreadPoolExecutor b;
    private final ThreadPoolExecutor c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f4607a = new c(0);
    }

    private c() {
        this.b = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.getui.gs.h.c.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("Gs-Schedule-Thread");
                thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.getui.gs.h.c.1.1
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread2, Throwable th) {
                        b.a("caught an exception from " + thread2.getName(), th);
                    }
                });
                b.a(thread.getName() + " created");
                return thread;
            }
        });
        this.c = new ThreadPoolExecutor(1, 3, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(20), new ThreadFactory() { // from class: com.getui.gs.h.c.2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("Gs-Net-Thread-" + c.f4601a.getAndIncrement());
                thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.getui.gs.h.c.2.1
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread2, Throwable th) {
                        b.a("caught an exception from " + thread2.getName(), th);
                    }
                });
                b.a(thread.getName() + " created");
                return thread;
            }
        }, new RejectedExecutionHandler() { // from class: com.getui.gs.h.c.3
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                b.b("network task rejected");
            }
        });
    }

    public static ScheduledThreadPoolExecutor a() {
        return a.f4607a.b;
    }

    public static ThreadPoolExecutor b() {
        return a.f4607a.c;
    }

    public /* synthetic */ c(byte b) {
        this();
    }
}
