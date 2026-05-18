package com.heytap.mspsdk.executor;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private static a f4903a;
    private static final int b = Runtime.getRuntime().availableProcessors() * 2;
    private static final TimeUnit c = TimeUnit.SECONDS;
    private static final BlockingQueue<Runnable> d = new LinkedBlockingQueue();
    private Executor e = new ThreadPoolExecutor(b, Integer.MAX_VALUE, 60, c, d, a("MSP-ThreadPool", false));

    private b() {
    }

    public static a a() {
        if (f4903a == null) {
            f4903a = new b();
        }
        return f4903a;
    }

    private ThreadFactory a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.heytap.mspsdk.executor.b.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    @Override // com.heytap.mspsdk.executor.a
    public void a(Runnable runnable) {
        Executor executor = this.e;
        if (executor != null) {
            executor.execute(runnable);
        }
    }
}
