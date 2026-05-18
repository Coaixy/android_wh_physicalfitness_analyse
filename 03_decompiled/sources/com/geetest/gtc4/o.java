package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class o extends w {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f4491a;

    public o(e2 e2Var) {
        this.f4491a = e2Var;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        return this.f4491a.a(z);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final w g() {
        return this;
    }

    @Override // com.geetest.gtc4.w
    public final w h() {
        return this;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return ~o0.b(this.f4491a.f4447a);
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 7);
        uVar.a(false, 25, this.f4491a.f4447a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof o) {
            return this.f4491a.a(((o) wVar).f4491a);
        }
        return false;
    }
}
