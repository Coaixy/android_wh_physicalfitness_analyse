package com.zx.a.I8b7;

import com.zx.a.I8b7.w2;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class m3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f12681a;

    public m3(i3 i3Var, boolean z) {
        this.f12681a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w2.a.f12724a.f12723a.b(this.f12681a ? 1 : 0);
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXCore setEnable failed: "));
        }
    }
}
