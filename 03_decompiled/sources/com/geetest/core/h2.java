package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class h2 extends v0 {
    public int c;

    public h2() {
        this.c = -1;
    }

    public static boolean b(boolean z) {
        if (z) {
            return z;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        return m0.a(z, j());
    }

    @Override // com.geetest.core.v0, com.geetest.core.o0
    public o0 h() {
        return this.b != null ? this : super.h();
    }

    @Override // com.geetest.core.v0, com.geetest.core.o0
    public o0 i() {
        return this;
    }

    public final int j() throws IOException {
        if (this.c < 0) {
            int length = this.f4382a.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i += this.f4382a[i2].d().h().a(true);
            }
            this.c = i;
        }
        return this.c;
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.b(z, 49);
        e2 a2 = m0Var.a();
        int length = this.f4382a.length;
        int i = 0;
        if (this.c >= 0 || length > 16) {
            m0Var.c(j());
            while (i < length) {
                this.f4382a[i].d().h().a(a2, true);
                i++;
            }
            return;
        }
        o0[] o0VarArr = new o0[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            o0 h = this.f4382a[i3].d().h();
            o0VarArr[i3] = h;
            i2 += h.a(true);
        }
        this.c = i2;
        m0Var.c(i2);
        while (i < length) {
            o0VarArr[i].a(a2, true);
            i++;
        }
    }

    public h2(boolean z, u[] uVarArr) {
        super(b(z), uVarArr);
        this.c = -1;
    }
}
