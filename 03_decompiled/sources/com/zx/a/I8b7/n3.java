package com.zx.a.I8b7;

import com.zx.a.I8b7.w2;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class n3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f12685a;

    public n3(i3 i3Var, boolean z) {
        this.f12685a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            h4 h4Var = w2.a.f12724a.f12723a;
            boolean z = this.f12685a;
            h4Var.getClass();
            if (z != x3.u) {
                x3.u = z ? 1 : 0;
                h4Var.a(20, x3.u + "", false);
            }
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.allowPermissionDialog failed: "));
        }
    }
}
