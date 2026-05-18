package com.zx.a.I8b7;

import com.zx.a.I8b7.w2;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class h0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f12643a;

    public h0(f0 f0Var) {
        this.f12643a = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            f0 f0Var = this.f12643a;
            if (f0Var.f12635a != null) {
                f0Var.f12635a = new JSONArray();
                w2 w2Var = w2.a.f12724a;
                w2Var.f12723a.getClass();
                w2Var.f12723a.a(23, "", true);
            }
        } catch (Throwable unused) {
        }
    }
}
