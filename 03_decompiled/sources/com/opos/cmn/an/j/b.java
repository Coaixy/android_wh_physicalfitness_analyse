package com.opos.cmn.an.j;

import com.opos.cmn.an.j.a;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static com.opos.cmn.an.j.a f7274a;
    private static com.opos.cmn.an.j.a b;
    private static com.opos.cmn.an.j.a c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final com.opos.cmn.an.j.a f7275a;
        private static final int b;
        private static final int c;
        private static final int d;

        static {
            int availableProcessors = Runtime.getRuntime().availableProcessors();
            b = availableProcessors;
            int max = Math.max(2, Math.min(availableProcessors - 1, 4));
            c = max;
            int i = (availableProcessors * 2) + 1;
            d = i;
            f7275a = new a.C0843a().a(max).b(i).c(30000).a("comp_thread").a();
        }
    }

    /* renamed from: com.opos.cmn.an.j.b$b, reason: collision with other inner class name */
    public static final class C0844b {

        /* renamed from: a, reason: collision with root package name */
        static com.opos.cmn.an.j.a f7277a;
        static final com.opos.cmn.an.j.a b;

        static {
            com.opos.cmn.an.j.a a2 = new a.C0843a().a(2).b(20).c(3000).a(new SynchronousQueue()).a("io_thread").a();
            b = a2;
            a2.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.opos.cmn.an.j.b.b.1
                @Override // java.util.concurrent.RejectedExecutionHandler
                public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                    synchronized (this) {
                        try {
                            if (C0844b.f7277a == null) {
                                com.opos.cmn.an.j.a a3 = new a.C0843a().a(5).b(5).c(3000).a(new LinkedBlockingQueue()).a("io_backup_thread").a();
                                C0844b.f7277a = a3;
                                a3.allowCoreThreadTimeOut(true);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C0844b.f7277a.execute(runnable);
                }
            });
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        static final com.opos.cmn.an.j.a f7278a = new a.C0843a().a(1).b(1).a("single_thread").a();
    }

    public static com.opos.cmn.an.j.a a() {
        if (f7274a == null) {
            f7274a = C0844b.b;
        }
        return f7274a;
    }

    public static com.opos.cmn.an.j.a b() {
        if (b == null) {
            b = a.f7275a;
        }
        return b;
    }

    public static com.opos.cmn.an.j.a c() {
        if (c == null) {
            c = c.f7278a;
        }
        return c;
    }

    public static void d(Runnable runnable) {
        try {
            b().execute(runnable);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ThreadPoolTool", "executeBizTask", e);
        }
    }

    public static void e(Runnable runnable) {
        try {
            a().execute(runnable);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ThreadPoolTool", "executeDLTask", e);
        }
    }

    public static void a(Runnable runnable) {
        c().execute(runnable);
    }

    public static void b(Runnable runnable) {
        try {
            a().execute(runnable);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ThreadPoolTool", "executeNetTask", e);
        }
    }

    public static void c(Runnable runnable) {
        try {
            a().execute(runnable);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ThreadPoolTool", "executeIOTask", e);
        }
    }
}
