package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class r0<TResult> implements j0<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public Executor f5201a;
    public y0 b;
    public final Object c = new Object();

    public r0(Executor executor, y0 y0Var) {
        this.b = y0Var;
        this.f5201a = executor;
    }

    @Override // com.hihonor.push.sdk.j0
    public final void a(a1<TResult> a1Var) {
        a1Var.d();
    }
}
