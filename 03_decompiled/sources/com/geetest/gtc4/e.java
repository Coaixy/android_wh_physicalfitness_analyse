package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e extends w {
    public static final e b = new e((byte) 0);
    public static final e c = new e((byte) -1);

    /* renamed from: a, reason: collision with root package name */
    public final byte f4445a;

    public e(byte b2) {
        this.f4445a = b2;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        return d.a(1, z ? 1 : 0, 1);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final w g() {
        return this.f4445a != 0 ? c : b;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return this.f4445a != 0 ? 1 : 0;
    }

    public final String toString() {
        return this.f4445a != 0 ? "TRUE" : "FALSE";
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        byte b2 = this.f4445a;
        uVar.a(z, 1);
        uVar.b(1);
        uVar.f4524a.write(b2);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (!(wVar instanceof e)) {
            return false;
        }
        return (this.f4445a != 0) == (((e) wVar).f4445a != 0);
    }
}
