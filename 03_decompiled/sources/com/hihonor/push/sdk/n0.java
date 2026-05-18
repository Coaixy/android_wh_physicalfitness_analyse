package com.hihonor.push.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n0<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public final a1<TResult> f5193a = new a1<>();

    public void a(TResult tresult) {
        a1<TResult> a1Var = this.f5193a;
        synchronized (a1Var.f5169a) {
            try {
                if (!a1Var.b) {
                    a1Var.b = true;
                    a1Var.c = tresult;
                    a1Var.f5169a.notifyAll();
                    a1Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Exception exc) {
        a1<TResult> a1Var = this.f5193a;
        synchronized (a1Var.f5169a) {
            try {
                if (!a1Var.b) {
                    a1Var.b = true;
                    a1Var.d = exc;
                    a1Var.f5169a.notifyAll();
                    a1Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
