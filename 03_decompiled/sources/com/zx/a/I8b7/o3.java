package com.zx.a.I8b7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class o3 implements Runnable {
    public o3(i3 i3Var, boolean z) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            i3.a().a(false);
        } catch (Throwable th) {
            y.b(th.getMessage());
        }
    }
}
