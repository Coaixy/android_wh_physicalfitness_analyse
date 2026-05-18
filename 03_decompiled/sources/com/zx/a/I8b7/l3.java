package com.zx.a.I8b7;

import com.zx.sdk.api.Callback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class l3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12677a;
    public final /* synthetic */ Callback b;

    public l3(i3 i3Var, String str, Callback callback) {
        this.f12677a = str;
        this.b = callback;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            i3.a().a(this.f12677a, this.b);
        } catch (Throwable th) {
            Callback callback = this.b;
            if (callback != null) {
                callback.onFailed(10000, th.getMessage());
            }
            r3.a(th, q3.a("ZXManager.getTag() failed: "));
        }
    }
}
