package com.vivo.push;

import com.vivo.push.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f11677a;
    final /* synthetic */ m b;

    public r(m mVar, String str) {
        this.b = mVar;
        this.f11677a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.a b;
        b = this.b.b(this.f11677a);
        if (b != null) {
            b.a(1003, new Object[0]);
        }
    }
}
