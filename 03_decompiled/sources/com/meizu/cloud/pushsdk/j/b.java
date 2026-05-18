package com.meizu.cloud.pushsdk.j;

import android.util.Log;
import com.meizu.cloud.pushsdk.j.b;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f6509a;

    /* renamed from: com.meizu.cloud.pushsdk.j.b$b, reason: collision with other inner class name */
    public static class C0827b {

        /* renamed from: a, reason: collision with root package name */
        private static b f6510a = new b();
    }

    private b() {
        this.f6509a = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: wf1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread a2;
                a2 = b.a(runnable);
                return a2;
            }
        }, new RejectedExecutionHandler() { // from class: ug1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                Log.e("ResponseExecutorUtils", "Exceeded ThreadPoolExecutor error");
            }
        });
    }

    public static b a() {
        return C0827b.f6510a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f6509a.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        return new Thread(runnable, "ResponseTask");
    }
}
