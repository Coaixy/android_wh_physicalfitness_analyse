package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class x2 extends y0 {
    public x2(boolean z, int i, u uVar) {
        super(z, i, uVar);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        o0 i = this.d.d().i();
        boolean l = l();
        int a2 = i.a(l);
        if (l) {
            a2 += m0.a(a2);
        }
        return a2 + (z ? m0.b(this.c) : 0);
    }

    @Override // com.geetest.core.y0
    public r0 c(o0 o0Var) {
        return new t2(o0Var);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return l() || this.d.d().i().g();
    }

    @Override // com.geetest.core.y0, com.geetest.core.o0
    public o0 i() {
        return this;
    }

    public x2(int i, int i2, int i3, u uVar) {
        super(i, i2, i3, uVar);
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        o0 i = this.d.d().i();
        boolean l = l();
        if (z) {
            int i2 = this.b;
            if (l || i.g()) {
                i2 |= 32;
            }
            m0Var.a(true, i2, this.c);
        }
        if (l) {
            m0Var.c(i.a(true));
        }
        i.a(m0Var.b(), l);
    }
}
