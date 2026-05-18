package com.zx.a.I8b7;

import android.app.Activity;
import android.os.Handler;
import com.zx.a.I8b7.v3;
import com.zx.sdk.api.PermissionCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class h3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PermissionCallback f12651a;
    public final /* synthetic */ Activity b;

    public h3(i3 i3Var, PermissionCallback permissionCallback, Activity activity) {
        this.f12651a = permissionCallback;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            j1 j1Var = new j1(this.f12651a);
            Handler handler = v3.f12720a;
            v3 v3Var = v3.a.f12721a;
            if (v3Var.b()) {
                handler.post(new u3(v3Var, this.b, j1Var));
            } else if (v3Var.a()) {
                j1Var.onAuthorized();
            } else {
                j1Var.onUnauthorized();
            }
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.registerListener(listener) failed: "));
        }
    }
}
