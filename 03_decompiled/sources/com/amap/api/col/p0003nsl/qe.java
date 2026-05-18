package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.qd;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class qe {

    /* renamed from: a, reason: collision with root package name */
    protected ThreadPoolExecutor f3109a;
    private ConcurrentHashMap<qd, Future<?>> c = new ConcurrentHashMap<>();
    protected qd.a b = new qd.a() { // from class: com.amap.api.col.3nsl.qe.1
        @Override // com.amap.api.col.3nsl.qd.a
        public final void a(qd qdVar) {
            qe.this.a(qdVar, false);
        }

        @Override // com.amap.api.col.3nsl.qd.a
        public final void b(qd qdVar) {
            qe.this.a(qdVar, true);
        }
    };

    public final synchronized boolean a(qd qdVar) {
        boolean z;
        try {
            z = this.c.containsKey(qdVar);
        } catch (Throwable th) {
            nv.c(th, "TPool", "contain");
            th.printStackTrace();
            z = false;
        }
        return z;
    }

    public final void b(qd qdVar) {
        ThreadPoolExecutor threadPoolExecutor;
        if (a(qdVar) || (threadPoolExecutor = this.f3109a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        qdVar.f = this.b;
        try {
            Future<?> submit = this.f3109a.submit(qdVar);
            if (submit == null) {
                return;
            }
            a(qdVar, submit);
        } catch (RejectedExecutionException e) {
            nv.c(e, "TPool", "addTask");
        }
    }

    public final Executor d() {
        return this.f3109a;
    }

    public final void e() {
        try {
            Iterator<Map.Entry<qd, Future<?>>> it = this.c.entrySet().iterator();
            while (it.hasNext()) {
                Future<?> future = this.c.get(it.next().getKey());
                if (future != null) {
                    try {
                        future.cancel(true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            this.c.clear();
        } catch (Throwable th) {
            nv.c(th, "TPool", "destroy");
            th.printStackTrace();
        }
        ThreadPoolExecutor threadPoolExecutor = this.f3109a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
    }

    public final synchronized void a(qd qdVar, Future<?> future) {
        try {
            this.c.put(qdVar, future);
        } catch (Throwable th) {
            nv.c(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    public final synchronized void a(qd qdVar, boolean z) {
        try {
            Future<?> remove = this.c.remove(qdVar);
            if (z && remove != null) {
                remove.cancel(true);
            }
        } catch (Throwable th) {
            nv.c(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }

    public final void a(long j, TimeUnit timeUnit) {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.f3109a;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.awaitTermination(j, timeUnit);
            }
        } catch (InterruptedException unused) {
        }
    }
}
