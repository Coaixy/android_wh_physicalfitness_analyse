package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b1 extends b {
    public final int d;
    public final b[] e;

    public b1(byte[] bArr, int i) {
        super(bArr, i);
        this.e = null;
        this.d = 1000;
    }

    public static byte[] a(b[] bVarArr) {
        int length = bVarArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return bVarArr[0].f4430a;
        }
        int i = length - 1;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            byte[] bArr = bVarArr[i3].f4430a;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            i2 += bArr.length - 1;
        }
        byte[] bArr2 = bVarArr[i].f4430a;
        byte b = bArr2[0];
        byte[] bArr3 = new byte[i2 + bArr2.length];
        bArr3[0] = b;
        int i4 = 1;
        for (b bVar : bVarArr) {
            byte[] bArr4 = bVar.f4430a;
            int length2 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i4, length2);
            i4 += length2;
        }
        return bArr3;
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return this.e != null || this.f4430a.length > this.d;
    }

    public b1(b[] bVarArr) {
        super(a(bVarArr));
        this.e = bVarArr;
        this.d = 1000;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        if (!f()) {
            int length = this.f4430a.length;
            return d.a(length, z ? 1 : 0, length);
        }
        int i = z ? 4 : 3;
        if (this.e == null) {
            byte[] bArr = this.f4430a;
            if (bArr.length < 2) {
                return i;
            }
            int length2 = bArr.length - 2;
            int i2 = this.d;
            int i3 = length2 / (i2 - 1);
            int a2 = ((u.a(i2) + 1 + i2) * i3) + i;
            int length3 = this.f4430a.length - ((this.d - 1) * i3);
            return u.a(length3) + 1 + length3 + a2;
        }
        int i4 = 0;
        while (true) {
            b[] bVarArr = this.e;
            if (i4 >= bVarArr.length) {
                return i;
            }
            i += bVarArr[i4].a(true);
            i4++;
        }
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        if (!f()) {
            byte[] bArr = this.f4430a;
            int length = bArr.length;
            uVar.a(z, 3);
            uVar.b(length);
            uVar.f4524a.write(bArr, 0, length);
            return;
        }
        uVar.a(z, 35);
        uVar.f4524a.write(128);
        b[] bVarArr = this.e;
        if (bVarArr != null) {
            uVar.a((w[]) bVarArr);
        } else {
            byte[] bArr2 = this.f4430a;
            if (bArr2.length >= 2) {
                byte b = bArr2[0];
                int length2 = bArr2.length;
                int i = length2 - 1;
                int i2 = this.d;
                int i3 = i2 - 1;
                while (i > i3) {
                    uVar.a(true, 3);
                    uVar.b(i2);
                    uVar.f4524a.write(0);
                    uVar.f4524a.write(this.f4430a, length2 - i, i3);
                    i -= i3;
                }
                uVar.a(true, 3);
                uVar.b(i + 1);
                uVar.f4524a.write(b);
                uVar.f4524a.write(this.f4430a, length2 - i, i);
            }
        }
        uVar.f4524a.write(0);
        uVar.f4524a.write(0);
    }
}
