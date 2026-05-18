package com.vivo.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.b f11676a;
    final /* synthetic */ String b;
    final /* synthetic */ m c;

    public q(m mVar, com.vivo.push.b.b bVar, String str) {
        this.c = mVar;
        this.f11676a = bVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.f11676a);
        this.c.c(this.b);
    }
}
