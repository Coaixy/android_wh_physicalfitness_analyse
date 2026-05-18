package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Looper;
import com.kwad.components.ad.splashscreen.monitor.SplashMonitorInfo;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nv extends ns implements Thread.UncaughtExceptionHandler {
    private static ExecutorService e;
    private static WeakReference<Context> g;
    private Context d;
    private static Set<Integer> f = Collections.synchronizedSet(new HashSet());
    private static final ThreadFactory h = new ThreadFactory() { // from class: com.amap.api.col.3nsl.nv.2

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f3032a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.f3032a.getAndIncrement()) { // from class: com.amap.api.col.3nsl.nv.2.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        super.run();
                    } catch (Throwable unused) {
                    }
                }
            };
        }
    };

    private nv(Context context) {
        this.d = context;
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
                return;
            }
            String obj = defaultUncaughtExceptionHandler.toString();
            if (!obj.startsWith("com.amap.apis.utils.core.dynamiccore") && (obj.indexOf("com.amap.api") != -1 || obj.indexOf("com.loc") != -1)) {
                this.c = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized void b() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        synchronized (nv.class) {
            try {
                ExecutorService executorService = e;
                if (executorService != null) {
                    executorService.shutdown();
                }
                oq.a();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                if (ns.f3027a != null) {
                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                    ns nsVar = ns.f3027a;
                    if (defaultUncaughtExceptionHandler == nsVar && (uncaughtExceptionHandler = nsVar.b) != null) {
                        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                    }
                }
                ns.f3027a = null;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static void c() {
        WeakReference<Context> weakReference = g;
        if (weakReference != null && weakReference.get() != null) {
            nt.a(g.get());
            return;
        }
        ns nsVar = ns.f3027a;
        if (nsVar != null) {
            nsVar.a();
        }
    }

    @Deprecated
    public static synchronized ExecutorService d() {
        ExecutorService executorService;
        synchronized (nv.class) {
            try {
                ExecutorService executorService2 = e;
                if (executorService2 == null || executorService2.isShutdown()) {
                    e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), h);
                }
            } catch (Throwable unused) {
            }
            executorService = e;
        }
        return executorService;
    }

    public static synchronized nv e() {
        nv nvVar;
        synchronized (nv.class) {
            nvVar = (nv) ns.f3027a;
        }
        return nvVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        a(th, 0, null, null);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.b.uncaughtException(thread, th);
        }
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            g = new WeakReference<>(context.getApplicationContext());
        } catch (Throwable unused) {
        }
    }

    public static synchronized nv a(Context context, mr mrVar) throws me {
        synchronized (nv.class) {
            if (mrVar != null) {
                if (mrVar.a() != null && !"".equals(mrVar.a())) {
                    try {
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (!f.add(Integer.valueOf(mrVar.hashCode()))) {
                        return (nv) ns.f3027a;
                    }
                    ns nsVar = ns.f3027a;
                    if (nsVar == null) {
                        ns.f3027a = new nv(context);
                    } else {
                        nsVar.c = false;
                    }
                    ns nsVar2 = ns.f3027a;
                    nsVar2.a(mrVar, nsVar2.c);
                    return (nv) ns.f3027a;
                }
                throw new me("sdk name is invalid");
            }
            throw new me("sdk info is null");
        }
    }

    public static void c(Throwable th, String str, String str2) {
        try {
            ns nsVar = ns.f3027a;
            if (nsVar != null) {
                nsVar.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context, mr mrVar, String str, String str2, String str3) {
        nw.a(context, mrVar, str, 1, str2, str3);
    }

    public final void b(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            a(th, 1, str, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ns
    public final void a(mr mrVar, String str, String str2) {
        nw.a(mrVar, this.d, str2, str);
    }

    public static void b(mr mrVar, String str, String str2) {
        try {
            ns nsVar = ns.f3027a;
            if (nsVar != null) {
                nsVar.a(mrVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.col.p0003nsl.ns
    public final void a(Throwable th, int i, String str, String str2) {
        nw.a(this.d, th, i, str, str2);
    }

    public static void a(Context context, mr mrVar, String str, String str2, String str3) {
        nw.a(context, mrVar, str, 0, str2, str3);
    }

    @Override // com.amap.api.col.p0003nsl.ns
    public final void a() {
        nt.a(this.d);
    }

    @Override // com.amap.api.col.p0003nsl.ns
    public final void a(final mr mrVar, final boolean z) {
        try {
            qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.nv.1
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    try {
                        synchronized (Looper.getMainLooper()) {
                            nt.a(mrVar);
                        }
                        if (z) {
                            nw.a(nv.this.d);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(mr mrVar, String str, String str2, String str3, String str4) {
        a(mrVar, str, str2, str3, "", str4);
    }

    public static void a(mr mrVar, String str, String str2, String str3, String str4, String str5) {
        try {
            if (ns.f3027a != null) {
                ns.f3027a.a(mrVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, SplashMonitorInfo.ERROR_NET_MSG);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(mr mrVar, String str, me meVar) {
        if (meVar != null) {
            a(mrVar, str, meVar.c(), meVar.d(), meVar.e(), meVar.b());
        }
    }
}
