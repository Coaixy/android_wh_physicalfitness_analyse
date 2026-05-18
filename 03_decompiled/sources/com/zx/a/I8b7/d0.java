package com.zx.a.I8b7;

import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class d0 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public AtomicInteger f12624a = new AtomicInteger(0);

    public class a implements Thread.UncaughtExceptionHandler {
        public a(d0 d0Var) {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
        }
    }

    public d0(e0 e0Var) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        StringBuilder a2 = q3.a("ZXHttpClient dispatcher's thread");
        a2.append(this.f12624a.getAndIncrement());
        thread.setName(a2.toString());
        thread.setUncaughtExceptionHandler(new a(this));
        return thread;
    }
}
