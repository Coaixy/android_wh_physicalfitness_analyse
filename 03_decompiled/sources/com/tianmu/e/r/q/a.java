package com.tianmu.e.r.q;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.tianmu.e.r.q.p;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f10898a;

    @VisibleForTesting
    final Map<com.tianmu.e.r.h, d> b;
    private final ReferenceQueue<p<?>> c;
    private p.a d;
    private volatile boolean e;

    @Nullable
    private volatile c f;

    /* renamed from: com.tianmu.e.r.q.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC1108a implements ThreadFactory {

        /* renamed from: com.tianmu.e.r.q.a$a$a, reason: collision with other inner class name */
        public class RunnableC1109a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final Runnable f10899a;

            public RunnableC1109a(ThreadFactoryC1108a threadFactoryC1108a, Runnable runnable) {
                this.f10899a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f10899a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC1109a(this, runnable), "glide-active-resources");
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final a f10900a;

        public b(a aVar) {
            this.f10900a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10900a.a();
        }
    }

    @VisibleForTesting
    public interface c {
        void a();
    }

    @VisibleForTesting
    public static final class d extends WeakReference<p<?>> {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.e.r.h f10901a;
        final boolean b;

        @Nullable
        v<?> c;

        public d(@NonNull com.tianmu.e.r.h hVar, @NonNull p<?> pVar, @NonNull ReferenceQueue<? super p<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.f10901a = (com.tianmu.e.r.h) com.tianmu.e.w.k.a(hVar);
            this.c = (pVar.g() && z) ? (v) com.tianmu.e.w.k.a(pVar.f()) : null;
            this.b = pVar.g();
        }

        public void a() {
            this.c = null;
            clear();
        }
    }

    public a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC1108a()));
    }

    public void a() {
        while (!this.e) {
            try {
                a((d) this.c.remove());
                c cVar = this.f;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Nullable
    public p<?> b(com.tianmu.e.r.h hVar) {
        p<?> pVar;
        synchronized (this) {
            d dVar = this.b.get(hVar);
            if (dVar == null) {
                pVar = null;
            } else {
                p<?> pVar2 = dVar.get();
                if (pVar2 == null) {
                    a(dVar);
                }
                pVar = pVar2;
            }
        }
        return pVar;
    }

    @VisibleForTesting
    public a(boolean z, Executor executor) {
        this.b = new HashMap();
        this.c = new ReferenceQueue<>();
        this.f10898a = z;
        executor.execute(new b(this));
    }

    public void a(com.tianmu.e.r.h hVar) {
        synchronized (this) {
            d remove = this.b.remove(hVar);
            if (remove != null) {
                remove.a();
            }
        }
    }

    public void a(com.tianmu.e.r.h hVar, p<?> pVar) {
        synchronized (this) {
            d put = this.b.put(hVar, new d(hVar, pVar, this.c, this.f10898a));
            if (put != null) {
                put.a();
            }
        }
    }

    public void a(@NonNull d dVar) {
        v<?> vVar;
        synchronized (this) {
            try {
                this.b.remove(dVar.f10901a);
                if (dVar.b && (vVar = dVar.c) != null) {
                    this.d.a(dVar.f10901a, new p<>(vVar, true, false, dVar.f10901a, this.d));
                }
            } finally {
            }
        }
    }

    public void a(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.d = aVar;
            }
        }
    }
}
