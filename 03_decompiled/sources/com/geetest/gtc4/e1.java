package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e1 extends s {
    public final int d;
    public final s[] e;

    public e1(s[] sVarArr) {
        super(a(sVarArr));
        this.e = sVarArr;
        this.d = 1000;
    }

    public static byte[] a(s[] sVarArr) {
        int length = sVarArr.length;
        if (length == 0) {
            return s.c;
        }
        if (length == 1) {
            return sVarArr[0].f4509a;
        }
        int i = 0;
        for (s sVar : sVarArr) {
            i += sVar.f4509a.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (s sVar2 : sVarArr) {
            byte[] bArr2 = sVar2.f4509a;
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return true;
    }

    public e1(byte[] bArr) {
        super(bArr);
        this.e = null;
        this.d = 1000;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int i = z ? 4 : 3;
        if (this.e == null) {
            int length = this.f4509a.length;
            int i2 = this.d;
            int i3 = length / i2;
            int a2 = i + ((u.a(i2) + 1 + i2) * i3);
            int length2 = this.f4509a.length - (i3 * this.d);
            return length2 > 0 ? a2 + u.a(length2) + 1 + length2 : a2;
        }
        int i4 = 0;
        while (true) {
            s[] sVarArr = this.e;
            if (i4 >= sVarArr.length) {
                return i;
            }
            i += sVarArr[i4].a(true);
            i4++;
        }
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 36);
        uVar.f4524a.write(128);
        s[] sVarArr = this.e;
        if (sVarArr == null) {
            int i = 0;
            while (true) {
                byte[] bArr = this.f4509a;
                if (i >= bArr.length) {
                    break;
                }
                int min = Math.min(bArr.length - i, this.d);
                byte[] bArr2 = this.f4509a;
                uVar.a(true, 4);
                uVar.b(min);
                uVar.f4524a.write(bArr2, i, min);
                i += min;
            }
        } else {
            uVar.a((w[]) sVarArr);
        }
        uVar.f4524a.write(0);
        uVar.f4524a.write(0);
    }
}
