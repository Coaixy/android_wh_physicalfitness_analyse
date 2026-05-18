package com.zx.a.I8b7;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class f4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12640a;
    public final /* synthetic */ g4 b;

    public f4(g4 g4Var, Context context) {
        this.b = g4Var;
        this.f12640a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            x3.a(this.f12640a);
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXCore init failed: "));
            this.b.b.set(false);
        }
    }
}
