package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class v0<TResult> implements j0<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public Executor f5210a;
    public l0 b;
    public final Object c = new Object();

    public v0(Executor executor, l0 l0Var) {
        this.b = l0Var;
        this.f5210a = executor;
    }

    @Override // com.hihonor.push.sdk.j0
    public final void a(a1<TResult> a1Var) {
        if (a1Var.e()) {
            return;
        }
        a1Var.d();
        this.f5210a.execute(new u0(this, a1Var));
    }
}
