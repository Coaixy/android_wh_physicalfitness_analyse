package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class t2 extends r0 {
    public int b;

    public t2() {
        this.b = -1;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        return m0.a(z, p());
    }

    @Override // com.geetest.core.r0, com.geetest.core.o0
    public o0 i() {
        return this;
    }

    @Override // com.geetest.core.r0
    public AbstractC1259r n() {
        return new o2(f1.a(j()), false);
    }

    @Override // com.geetest.core.r0
    public k0 o() {
        return new c2(i1.a(k()));
    }

    public final int p() throws IOException {
        if (this.b < 0) {
            int length = this.f4366a.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i += this.f4366a[i2].d().i().a(true);
            }
            this.b = i;
        }
        return this.b;
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.b(z, 48);
        s2 b = m0Var.b();
        int length = this.f4366a.length;
        int i = 0;
        if (this.b >= 0 || length > 16) {
            m0Var.c(p());
            while (i < length) {
                b.a(this.f4366a[i].d(), true);
                i++;
            }
            return;
        }
        o0[] o0VarArr = new o0[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            o0 i4 = this.f4366a[i3].d().i();
            o0VarArr[i3] = i4;
            i2 += i4.a(true);
        }
        this.b = i2;
        m0Var.c(i2);
        while (i < length) {
            b.a(o0VarArr[i], true);
            i++;
        }
    }

    public t2(u uVar) {
        super(uVar);
        this.b = -1;
    }

    public t2(v vVar) {
        super(vVar);
        this.b = -1;
    }

    public t2(u[] uVarArr, boolean z) {
        super(uVarArr, z);
        this.b = -1;
    }
}
