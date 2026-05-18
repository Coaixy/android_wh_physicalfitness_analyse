package com.zx.a.I8b7;

import com.zx.a.I8b7.i4;
import com.zx.sdk.api.PermissionCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class j1 implements PermissionCallback {

    /* renamed from: a, reason: collision with root package name */
    public PermissionCallback f12668a;

    public j1(PermissionCallback permissionCallback) {
        this.f12668a = permissionCallback;
    }

    @Override // com.zx.sdk.api.PermissionCallback
    public void onAuthorized() {
        try {
            if (this.f12668a != null) {
                i3 b = i3.b();
                PermissionCallback permissionCallback = this.f12668a;
                b.getClass();
                i4.f.f12665a.f12664a.execute(new f3(b, permissionCallback));
            }
        } catch (Throwable th) {
            c3.a(th);
        }
    }

    @Override // com.zx.sdk.api.PermissionCallback
    public void onUnauthorized() {
        try {
            if (this.f12668a != null) {
                i3 b = i3.b();
                b.getClass();
                i4.f.f12665a.f12664a.execute(new g3(b));
                this.f12668a.onUnauthorized();
            }
        } catch (Throwable th) {
            c3.a(th);
        }
    }
}
