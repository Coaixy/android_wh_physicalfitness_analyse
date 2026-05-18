package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class o1 extends y0 {
    public o1(int i, int i2, int i3, u uVar) {
        super(i, i2, i3, uVar);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        o0 d = this.d.d();
        boolean l = l();
        int a2 = d.a(l);
        if (l) {
            a2 += 3;
        }
        return a2 + (z ? m0.b(this.c) : 0);
    }

    @Override // com.geetest.core.y0
    public r0 c(o0 o0Var) {
        return new k1(o0Var);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return l() || this.d.d().g();
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        o0 d = this.d.d();
        boolean l = l();
        if (z) {
            int i = this.b;
            if (l || d.g()) {
                i |= 32;
            }
            m0Var.a(true, i, this.c);
        }
        if (l) {
            m0Var.f4343a.write(128);
            d.a(m0Var, true);
            m0Var.f4343a.write(0);
            m0Var.f4343a.write(0);
            return;
        }
        d.a(m0Var, false);
    }
}
