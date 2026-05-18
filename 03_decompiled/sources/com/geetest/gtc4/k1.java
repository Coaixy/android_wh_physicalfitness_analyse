package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class k1 extends d0 {
    public k1(int i, int i2, int i3, f fVar) {
        super(i, i2, i3, fVar);
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int i;
        w d = this.d.d();
        boolean i2 = i();
        int a2 = d.a(i2);
        if (i2) {
            a2 += 3;
        }
        if (z) {
            int i3 = this.c;
            if (i3 < 31) {
                i = 1;
            } else {
                int i4 = 2;
                while (true) {
                    i3 >>>= 7;
                    if (i3 == 0) {
                        break;
                    }
                    i4++;
                }
                i = i4;
            }
        } else {
            i = 0;
        }
        return a2 + i;
    }

    @Override // com.geetest.gtc4.d0
    public final z c(w wVar) {
        return new g1(wVar);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return i() || this.d.d().f();
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        w d = this.d.d();
        boolean i = i();
        if (z) {
            int i2 = this.b;
            if (i || d.f()) {
                i2 |= 32;
            }
            uVar.a(i2, this.c);
        }
        if (i) {
            uVar.f4524a.write(128);
            d.a(uVar, true);
            uVar.f4524a.write(0);
            uVar.f4524a.write(0);
            return;
        }
        d.a(uVar, false);
    }
}
