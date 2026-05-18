package com.hihonor.push.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class w0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f5212a;
    public final /* synthetic */ x0 b;

    public w0(x0 x0Var, a1 a1Var) {
        this.b = x0Var;
        this.f5212a = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            try {
                Object obj = this.b.b;
                if (obj != null) {
                    this.f5212a.c();
                    ((y0) obj).f5216a.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
