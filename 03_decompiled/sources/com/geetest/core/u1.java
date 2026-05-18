package com.geetest.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class u1 extends y {
    public u1(j0 j0Var, e0 e0Var, o0 o0Var, int i, o0 o0Var2) {
        super(j0Var, e0Var, o0Var, i, o0Var2);
    }

    @Override // com.geetest.core.y, com.geetest.core.o0
    public o0 h() {
        return this;
    }

    @Override // com.geetest.core.y, com.geetest.core.o0
    public o0 i() {
        return this;
    }

    @Override // com.geetest.core.y
    public r0 j() {
        v vVar = new v(4);
        j0 j0Var = this.f4394a;
        if (j0Var != null) {
            vVar.a(j0Var);
        }
        e0 e0Var = this.b;
        if (e0Var != null) {
            vVar.a(e0Var);
        }
        o0 o0Var = this.c;
        if (o0Var != null) {
            vVar.a(o0Var.h());
        }
        int i = this.d;
        vVar.a(new j2(i == 0, i, this.e));
        return new g2(vVar);
    }
}
