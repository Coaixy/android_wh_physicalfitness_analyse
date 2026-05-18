package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class g1 extends z {
    public g1() {
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int i = z ? 4 : 3;
        int length = this.f4548a.length;
        for (int i2 = 0; i2 < length; i2++) {
            i += this.f4548a[i2].d().a(true);
        }
        return i;
    }

    @Override // com.geetest.gtc4.z
    public final b l() {
        return new b1(i());
    }

    @Override // com.geetest.gtc4.z
    public final s m() {
        return new e1(j());
    }

    public g1(w wVar) {
        super(wVar);
    }

    public g1(g gVar) {
        super(gVar);
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 48, this.f4548a);
    }
}
