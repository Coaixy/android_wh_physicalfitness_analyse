package com.vivo.push.restructure.request;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f11700a;
    final /* synthetic */ e b;

    public f(e eVar, b bVar) {
        this.b = eVar;
        this.f11700a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f11700a;
        if (bVar == null || bVar.b() == null) {
            return;
        }
        this.f11700a.b().a(1003);
    }
}
