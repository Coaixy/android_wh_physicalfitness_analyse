package com.opos.cmn.an.j.b;

import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e<T> implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private static final c f7285a = new c();
    private static final b b = new b();
    private Runnable c;
    private Callable<T> d;
    private d<T, Throwable> e;

    public e(f<T, Throwable> fVar) {
        this.c = fVar.e;
        this.d = fVar.f;
        this.e = new d<>(fVar.d == com.opos.cmn.an.j.a.a.MAIN ? f7285a : b, fVar.c, fVar.f7286a, fVar.b);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Runnable runnable = this.c;
            if (runnable != null) {
                runnable.run();
            } else {
                Callable<T> callable = this.d;
                if (callable != null) {
                    this.e.b((d<T, Throwable>) callable.call());
                }
            }
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.c("RunnableWrapper", "threadpool execute error:", th);
            this.e.a((d<T, Throwable>) th);
        }
        this.e.a();
    }
}
