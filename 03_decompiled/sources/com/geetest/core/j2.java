package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class j2 extends y0 {
    public j2(boolean z, int i, u uVar) {
        super(z, i, uVar);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        o0 h = this.d.d().h();
        boolean l = l();
        int a2 = h.a(l);
        if (l) {
            a2 += m0.a(a2);
        }
        return a2 + (z ? m0.b(this.c) : 0);
    }

    @Override // com.geetest.core.y0
    public r0 c(o0 o0Var) {
        return new g2(o0Var);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return l() || this.d.d().h().g();
    }

    @Override // com.geetest.core.y0, com.geetest.core.o0
    public o0 h() {
        return this;
    }

    @Override // com.geetest.core.y0, com.geetest.core.o0
    public o0 i() {
        return this;
    }

    public j2(int i, int i2, int i3, u uVar) {
        super(i, i2, i3, uVar);
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        o0 h = this.d.d().h();
        boolean l = l();
        if (z) {
            int i = this.b;
            if (l || h.g()) {
                i |= 32;
            }
            m0Var.a(true, i, this.c);
        }
        if (l) {
            m0Var.c(h.a(true));
        }
        h.a(m0Var.a(), l);
    }
}
