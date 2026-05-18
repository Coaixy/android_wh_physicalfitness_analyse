package com.hihonor.push.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class u0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f5208a;
    public final /* synthetic */ v0 b;

    public u0(v0 v0Var, a1 a1Var) {
        this.b = v0Var;
        this.f5208a = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            try {
                l0 l0Var = this.b.b;
                if (l0Var != null) {
                    this.f5208a.b();
                    ((y0) l0Var).f5216a.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
