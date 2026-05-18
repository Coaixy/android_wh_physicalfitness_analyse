package com.meizu.cloud.pushsdk.j;

import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f6506a;

    /* renamed from: com.meizu.cloud.pushsdk.j.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0826a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private AtomicInteger f6507a = new AtomicInteger(0);

        public ThreadFactoryC0826a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            if (this.f6507a.get() == Integer.MAX_VALUE) {
                this.f6507a.set(0);
            }
            return new Thread(runnable, "IOTask#" + this.f6507a.getAndIncrement());
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static a f6508a = new a(null);
    }

    private a() {
        int availableProcessors = (int) (Runtime.getRuntime().availableProcessors() / 0.19999999999999996d);
        this.f6506a = new ThreadPoolExecutor(0, availableProcessors < 0 ? 10 : availableProcessors, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC0826a(), new RejectedExecutionHandler() { // from class: eb1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                Log.e("IOExecutorUtils", "Exceeded ThreadPoolExecutor pool size");
            }
        });
    }

    public static a a() {
        return b.f6508a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f6506a.execute(runnable);
    }

    public /* synthetic */ a(ThreadFactoryC0826a threadFactoryC0826a) {
        this();
    }
}
