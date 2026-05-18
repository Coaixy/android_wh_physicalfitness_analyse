package com.zx.a.I8b7;

import com.zx.a.I8b7.w2;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class i0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f12654a;

    public i0(f0 f0Var) {
        this.f12654a = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            f0 f0Var = this.f12654a;
            if (f0Var.b != null) {
                f0Var.b = new JSONArray();
                w2 w2Var = w2.a.f12724a;
                w2Var.f12723a.getClass();
                w2Var.f12723a.a(321, "", true);
            }
        } catch (Throwable unused) {
        }
    }
}
