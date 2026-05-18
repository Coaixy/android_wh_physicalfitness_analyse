package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class m2 extends z {
    public int b;

    public m2(w wVar) {
        super(wVar);
        this.b = -1;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        if (this.b < 0) {
            int length = this.f4548a.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i += this.f4548a[i2].d().g().a(true);
            }
            this.b = i;
        }
        int i3 = this.b;
        return d.a(i3, z ? 1 : 0, i3);
    }

    @Override // com.geetest.gtc4.z, com.geetest.gtc4.w
    public final w g() {
        return this;
    }

    @Override // com.geetest.gtc4.z, com.geetest.gtc4.w
    public final w h() {
        return this;
    }

    @Override // com.geetest.gtc4.z
    public final b l() {
        return new z1(b1.a(i()));
    }

    @Override // com.geetest.gtc4.z
    public final s m() {
        return new i2(e1.a(j()));
    }

    public m2(g gVar) {
        super(gVar);
        this.b = -1;
    }

    public m2(f[] fVarArr) {
        super(fVarArr);
        this.b = -1;
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 48);
        k2 a2 = uVar.a();
        f[] fVarArr = this.f4548a;
        int length = fVarArr.length;
        int i = this.b;
        int i2 = 0;
        if (i < 0 && length <= 16) {
            w[] wVarArr = new w[length];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                w g = this.f4548a[i4].d().g();
                wVarArr[i4] = g;
                i3 += g.a(true);
            }
            this.b = i3;
            uVar.b(i3);
            while (i2 < length) {
                wVarArr[i2].a(a2, true);
                i2++;
            }
            return;
        }
        if (i < 0) {
            int length2 = fVarArr.length;
            int i5 = 0;
            for (int i6 = 0; i6 < length2; i6++) {
                i5 += this.f4548a[i6].d().g().a(true);
            }
            this.b = i5;
        }
        uVar.b(this.b);
        while (i2 < length) {
            this.f4548a[i2].d().g().a(a2, true);
            i2++;
        }
    }
}
