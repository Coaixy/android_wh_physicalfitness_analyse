package com.alipay.security.mobile.module.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f2436a;

    public c(b bVar) {
        this.f2436a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f2436a.b();
        } catch (Exception e) {
            d.a(e);
        }
    }
}
