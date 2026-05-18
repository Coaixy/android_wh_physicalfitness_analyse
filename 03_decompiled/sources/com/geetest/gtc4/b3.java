package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b3 extends b0 {
    public int c;

    public b3() {
        this.c = -1;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        if (this.c < 0) {
            int length = this.f4431a.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i += this.f4431a[i2].d().h().a(true);
            }
            this.c = i;
        }
        int i3 = this.c;
        return d.a(i3, z ? 1 : 0, i3);
    }

    @Override // com.geetest.gtc4.b0, com.geetest.gtc4.w
    public final w h() {
        return this;
    }

    public b3(g gVar) {
        super(gVar);
        this.c = -1;
    }

    public b3(f[] fVarArr, f[] fVarArr2) {
        super(fVarArr, fVarArr2);
        this.c = -1;
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 49);
        y2 b = uVar.b();
        f[] fVarArr = this.f4431a;
        int length = fVarArr.length;
        int i = this.c;
        int i2 = 0;
        if (i < 0 && length <= 16) {
            w[] wVarArr = new w[length];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                w h = this.f4431a[i4].d().h();
                wVarArr[i4] = h;
                i3 += h.a(true);
            }
            this.c = i3;
            uVar.b(i3);
            while (i2 < length) {
                b.a(wVarArr[i2]);
                i2++;
            }
            return;
        }
        if (i < 0) {
            int length2 = fVarArr.length;
            int i5 = 0;
            for (int i6 = 0; i6 < length2; i6++) {
                i5 += this.f4431a[i6].d().h().a(true);
            }
            this.c = i5;
        }
        uVar.b(this.c);
        while (i2 < length) {
            b.a(this.f4431a[i2].d());
            i2++;
        }
    }
}
