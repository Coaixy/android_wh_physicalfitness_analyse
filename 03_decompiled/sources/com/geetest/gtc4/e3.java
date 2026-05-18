package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e3 extends l1 {
    public final boolean d;

    public e3(int i, int i2, boolean z, c0 c0Var) {
        super(i, i2, c0Var);
        this.d = z;
    }

    @Override // com.geetest.gtc4.l1, com.geetest.gtc4.i5
    public final w b() {
        c0 c0Var = this.c;
        int i = this.f4480a;
        int i2 = this.b;
        if (!this.d) {
            return new d3(4, i, i2, new i2(((h3) c0Var.f4436a).b()));
        }
        g a2 = c0Var.a();
        int i3 = a2.b;
        if (i3 == 1) {
            return new d3(3, i, i2, a2.a(0));
        }
        z2 z2Var = x2.f4540a;
        if (i3 >= 1) {
            z2Var = new z2(a2);
        }
        return new d3(4, i, i2, z2Var);
    }
}
