package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.qa;
import java.lang.Thread;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qc extends qe {
    private static Thread.UncaughtExceptionHandler c = new Thread.UncaughtExceptionHandler() { // from class: com.amap.api.col.3nsl.qc.1
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            nv.c(th, "TPool", "ThreadPool");
        }
    };
    private static qc d = new qc(new qa.a().a(c).a("amap-global-threadPool").c());

    private qc(qa qaVar) {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(qaVar.a(), qaVar.b(), qaVar.d(), TimeUnit.SECONDS, qaVar.c(), qaVar);
            this.f3109a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            nv.c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    public static qc a() {
        return d;
    }

    @Deprecated
    public static synchronized qc b() {
        qc qcVar;
        synchronized (qc.class) {
            try {
                if (d == null) {
                    d = new qc(new qa.a().a(c).c());
                }
                qcVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qcVar;
    }

    @Deprecated
    public static qc c() {
        return new qc(new qa.a().a(c).c());
    }

    public static qc a(qa qaVar) {
        return new qc(qaVar);
    }
}
