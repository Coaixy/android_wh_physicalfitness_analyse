package com.zx.a.I8b7;

import com.zx.a.I8b7.w2;
import com.zx.sdk.api.PermissionCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class f3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PermissionCallback f12639a;

    public f3(i3 i3Var, PermissionCallback permissionCallback) {
        this.f12639a = permissionCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w2.a.f12724a.f12723a.c(1);
            y.a("用户已授权获取卓信ID");
            try {
                i3.a().a(x3.f12732a);
            } catch (Exception e) {
                y.b(e.getMessage());
            }
            this.f12639a.onAuthorized();
        } catch (Throwable th) {
            r3.a(th, q3.a("卓信ID授权失败 error: "));
        }
    }
}
