package com.hihonor.push.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class s0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f5204a;
    public final /* synthetic */ t0 b;

    public s0(t0 t0Var, a1 a1Var) {
        this.b = t0Var;
        this.f5204a = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            try {
                k0<TResult> k0Var = this.b.b;
                if (k0Var != 0) {
                    k0Var.a(this.f5204a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
