package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class v2 extends v0 {
    public int c;

    public v2() {
        this.c = -1;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        return m0.a(z, j());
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
                i += this.f4382a[i2].d().i().a(true);
            }
            this.c = i;
        }
        return this.c;
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.b(z, 49);
        s2 b = m0Var.b();
        int length = this.f4382a.length;
        int i = 0;
        if (this.c >= 0 || length > 16) {
            m0Var.c(j());
            while (i < length) {
                b.a(this.f4382a[i].d(), true);
                i++;
            }
            return;
        }
        o0[] o0VarArr = new o0[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            o0 i4 = this.f4382a[i3].d().i();
            o0VarArr[i3] = i4;
            i2 += i4.a(true);
        }
        this.c = i2;
        m0Var.c(i2);
        while (i < length) {
            b.a(o0VarArr[i], true);
            i++;
        }
    }

    public v2(v vVar) {
        super(vVar, false);
        this.c = -1;
    }

    public v2(u[] uVarArr, u[] uVarArr2) {
        super(uVarArr, uVarArr2);
        this.c = -1;
    }
}
