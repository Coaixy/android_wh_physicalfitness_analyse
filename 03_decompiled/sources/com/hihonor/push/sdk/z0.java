package com.hihonor.push.sdk;

import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class z0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f5220a;
    public final /* synthetic */ Callable b;

    public z0(n0 n0Var, Callable callable) {
        this.f5220a = n0Var;
        this.b = callable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f5220a.a((n0) this.b.call());
        } catch (Exception e) {
            this.f5220a.a(e);
        }
    }
}
