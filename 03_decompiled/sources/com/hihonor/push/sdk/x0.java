package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class x0<TResult> implements j0<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public Executor f5214a;
    public m0<TResult> b;
    public final Object c = new Object();

    public x0(Executor executor, m0<TResult> m0Var) {
        this.b = m0Var;
        this.f5214a = executor;
    }

    @Override // com.hihonor.push.sdk.j0
    public final void a(a1<TResult> a1Var) {
        if (a1Var.e()) {
            a1Var.d();
            this.f5214a.execute(new w0(this, a1Var));
        }
    }
}
