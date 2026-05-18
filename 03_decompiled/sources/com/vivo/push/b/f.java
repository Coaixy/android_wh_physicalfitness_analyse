package com.vivo.push.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class f extends com.vivo.push.v {

    /* renamed from: a, reason: collision with root package name */
    private int f11610a;

    public f() {
        super(0);
    }

    public final void a(int i) {
        this.f11610a = i;
    }

    @Override // com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        if (dVar != null) {
            dVar.a("APP_CLIENT_SWITCH_FLAG", this.f11610a);
        }
    }

    @Override // com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        if (dVar != null) {
            this.f11610a = dVar.b("APP_CLIENT_SWITCH_FLAG", 0);
        }
    }

    @Override // com.vivo.push.v
    public final String toString() {
        return "DefaultCommand";
    }
}
