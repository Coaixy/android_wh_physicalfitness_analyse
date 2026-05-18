package com.vivo.push.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class r extends t {

    /* renamed from: a, reason: collision with root package name */
    private static String f11620a = "notify_guide_dialog_result";
    private int b;

    public r() {
        super(2023);
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a(f11620a, this.b);
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.b = dVar.b(f11620a, -1);
    }

    public final int e() {
        return this.b;
    }
}
