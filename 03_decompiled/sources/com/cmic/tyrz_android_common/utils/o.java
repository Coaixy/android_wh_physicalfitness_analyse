package com.cmic.tyrz_android_common.utils;

import android.text.TextUtils;
import java.lang.Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static final ExecutorService f4042a = new ThreadPoolExecutor(0, 30, 60, TimeUnit.SECONDS, new SynchronousQueue());

    public static abstract class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final Thread.UncaughtExceptionHandler f4043a;
        private String b;

        /* renamed from: com.cmic.tyrz_android_common.utils.o$a$a, reason: collision with other inner class name */
        public class C0366a implements Thread.UncaughtExceptionHandler {
            public C0366a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                th.printStackTrace();
                if (TextUtils.isEmpty(th.getMessage())) {
                    return;
                }
                RzLogUtils.e(a.this.b, th);
            }
        }

        public a() {
            this.b = a.class.getName();
            this.f4043a = new C0366a();
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setUncaughtExceptionHandler(this.f4043a);
            a();
            Thread.currentThread().setUncaughtExceptionHandler(null);
        }

        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.b = a.class.getName();
            this.f4043a = uncaughtExceptionHandler;
        }
    }

    public static void a(a aVar) {
        try {
            f4042a.execute(aVar);
        } catch (Exception e) {
            aVar.f4043a.uncaughtException(Thread.currentThread(), e);
        }
    }
}
