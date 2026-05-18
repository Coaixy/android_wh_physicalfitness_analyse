package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class i1 extends b0 {
    public i1(g gVar) {
        super(gVar);
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int i = z ? 4 : 3;
        int length = this.f4431a.length;
        for (int i2 = 0; i2 < length; i2++) {
            i += this.f4431a[i2].d().a(true);
        }
        return i;
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 49, this.f4431a);
    }
}
