package com.cmic.data.sdk.log;

import android.content.Context;
import android.os.Bundle;
import java.lang.Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static ExecutorService f4000a = new ThreadPoolExecutor(0, 30, 60, TimeUnit.SECONDS, new SynchronousQueue());

    public static void a(a aVar) {
        f4000a.execute(aVar);
    }

    public static abstract class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private Thread.UncaughtExceptionHandler f4001a;

        /* renamed from: com.cmic.data.sdk.log.v$a$a, reason: collision with other inner class name */
        public class C0360a implements Thread.UncaughtExceptionHandler {
            public C0360a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                th.printStackTrace();
                o.b("TYRZDataAgent", th.getMessage());
            }
        }

        public class b implements Thread.UncaughtExceptionHandler {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f4003a;
            final /* synthetic */ Bundle b;

            public b(Context context, Bundle bundle) {
                this.f4003a = context;
                this.b = bundle;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                th.printStackTrace();
                v.a(r.b(this.f4003a, "200025", this.b, th));
                o.b("TYRZDataAgent", th.getMessage());
            }
        }

        public a() {
            this.f4001a = new C0360a();
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setUncaughtExceptionHandler(this.f4001a);
            a();
            Thread.currentThread().setUncaughtExceptionHandler(null);
        }

        public a(Context context, Bundle bundle) {
            this.f4001a = new b(context, bundle);
        }
    }
}
