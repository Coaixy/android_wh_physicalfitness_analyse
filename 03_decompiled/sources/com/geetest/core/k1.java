package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class k1 extends r0 {
    public k1() {
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        int i = z ? 4 : 3;
        int length = this.f4366a.length;
        for (int i2 = 0; i2 < length; i2++) {
            i += this.f4366a[i2].d().a(true);
        }
        return i;
    }

    @Override // com.geetest.core.r0
    public AbstractC1259r n() {
        return new f1(j(), 1000);
    }

    @Override // com.geetest.core.r0
    public k0 o() {
        k0[] k = k();
        return new i1(i1.a(k), k, 1000);
    }

    public k1(u uVar) {
        super(uVar);
    }

    public k1(v vVar) {
        super(vVar);
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 48, this.f4366a);
    }
}
