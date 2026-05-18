package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class m1 extends v0 {
    public m1(v vVar) {
        super(vVar, false);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        int i = z ? 4 : 3;
        int length = this.f4382a.length;
        for (int i2 = 0; i2 < length; i2++) {
            i += this.f4382a[i2].d().a(true);
        }
        return i;
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 49, this.f4382a);
    }
}
