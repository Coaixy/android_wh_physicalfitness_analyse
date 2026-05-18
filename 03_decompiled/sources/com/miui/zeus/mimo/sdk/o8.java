package com.miui.zeus.mimo.sdk;

import android.os.Looper;
import com.google.common.base.Ascii;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o8 {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6824a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final ThreadFactory e;
    public static final ThreadFactory f;
    public static final ThreadFactory g;
    public static final ExecutorService h;
    public static final ExecutorService i;

    public class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicInteger f6825a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, ijiami_1011.s.s.s.d(new byte[]{114, 89, 86, 88, 85, 66, 14, 16, 92, 84, 99, 14, 66, 93, 84, 87, Ascii.US}, "085320") + this.f6825a.getAndIncrement());
            thread.setPriority(1);
            return thread;
        }
    }

    static {
        ThreadFactory threadFactory;
        ThreadFactory unused;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f6824a = availableProcessors;
        if (availableProcessors < 4) {
            availableProcessors = 4;
        }
        b = availableProcessors;
        int i2 = availableProcessors + 1;
        c = i2;
        int i3 = (availableProcessors * 2) + 1;
        d = i3;
        a aVar = new a();
        e = aVar;
        ThreadFactory threadFactory2 = o8$$Lambda$1.instance;
        f = threadFactory2;
        unused = o8$$Lambda$2.instance;
        threadFactory = o8$$Lambda$3.instance;
        g = threadFactory;
        Executors.newSingleThreadScheduledExecutor(threadFactory2);
        h = new ThreadPoolExecutor(i2, i3, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), aVar, new ThreadPoolExecutor.DiscardPolicy());
        i = Executors.newSingleThreadExecutor(threadFactory);
    }

    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, ijiami_1011.s.s.s.d(new byte[]{99, 89, 69, 82, 12, 93, 6, 49, 90, 66, 82, 7, 80}, "4679e3"));
        thread.setPriority(5);
        return thread;
    }

    public static /* synthetic */ Thread b(Runnable runnable) {
        Thread thread = new Thread(runnable, ijiami_1011.s.s.s.d(new byte[]{81, 95, 17, Ascii.DC2, 83, Ascii.NAK, 2, 13, 113, 81, 91, 10, 119, 87, 1, 9}, "56bb2a"));
        thread.setPriority(1);
        return thread;
    }

    public static /* synthetic */ Thread c(Runnable runnable) {
        Thread thread = new Thread(runnable, ijiami_1011.s.s.s.d(new byte[]{48, 11, 92, 81, 8, 0, 35, 4, 81, 91, 80, Ascii.DC4, 12, Ascii.ETB, 92, 82, 48, 13, 19, 0, 83, 84}, "cb26de"));
        thread.setPriority(5);
        return thread;
    }

    public static void d(Runnable runnable) {
        int i2 = w8.f6983a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            p8.b.post(runnable);
        }
    }
}
