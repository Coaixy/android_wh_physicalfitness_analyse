package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class t0<TResult> implements j0<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public Executor f5206a;
    public k0<TResult> b;
    public final Object c = new Object();

    public t0(Executor executor, k0<TResult> k0Var) {
        this.b = k0Var;
        this.f5206a = executor;
    }

    @Override // com.hihonor.push.sdk.j0
    public final void a(a1<TResult> a1Var) {
        this.f5206a.execute(new s0(this, a1Var));
    }
}
