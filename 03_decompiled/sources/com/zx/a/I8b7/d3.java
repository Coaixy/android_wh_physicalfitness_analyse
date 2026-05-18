package com.zx.a.I8b7;

import com.zx.sdk.api.ZXIDListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class d3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12626a;
    public final /* synthetic */ ZXIDListener b;

    public d3(i3 i3Var, String str, ZXIDListener zXIDListener) {
        this.f12626a = str;
        this.b = zXIDListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            i3.a().a(this.f12626a, this.b);
        } catch (Throwable th) {
            ZXIDListener zXIDListener = this.b;
            if (zXIDListener != null) {
                zXIDListener.onFailed(10000, th.getMessage());
            }
            r3.a(th, q3.a("ZXManager.getZXID(zxidListener) failed: "));
        }
    }
}
