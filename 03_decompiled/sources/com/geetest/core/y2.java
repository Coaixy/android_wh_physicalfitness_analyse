package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class y2 extends p1 {
    public final boolean d;

    public y2(int i, int i2, boolean z, w0 w0Var) {
        super(i, i2, w0Var);
        this.d = z;
    }

    @Override // com.geetest.core.p1, com.geetest.core.a3
    public o0 b() throws IOException {
        w0 w0Var = this.c;
        int i = this.f4355a;
        int i2 = this.b;
        return !this.d ? new x2(4, i, i2, new c2(((z2) w0Var.f4387a).a())) : y0.a(i, i2, w0Var.b());
    }
}
