package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class f1 extends AbstractC1259r {
    public final int d;
    public final AbstractC1259r[] e;

    public f1(byte[] bArr, int i, int i2) {
        super(bArr, i);
        this.e = null;
        this.d = i2;
    }

    public static byte[] a(AbstractC1259r[] abstractC1259rArr) {
        int length = abstractC1259rArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return abstractC1259rArr[0].f4365a;
        }
        int i = length - 1;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            byte[] bArr = abstractC1259rArr[i3].f4365a;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            i2 += bArr.length - 1;
        }
        byte[] bArr2 = abstractC1259rArr[i].f4365a;
        byte b = bArr2[0];
        byte[] bArr3 = new byte[i2 + bArr2.length];
        bArr3[0] = b;
        int i4 = 1;
        for (AbstractC1259r abstractC1259r : abstractC1259rArr) {
            byte[] bArr4 = abstractC1259r.f4365a;
            int length2 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i4, length2);
            i4 += length2;
        }
        return bArr3;
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return this.e != null || this.f4365a.length > this.d;
    }

    public f1(AbstractC1259r[] abstractC1259rArr, int i) {
        super(a(abstractC1259rArr), false);
        this.e = abstractC1259rArr;
        this.d = i;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        if (!g()) {
            return m0.a(z, this.f4365a.length);
        }
        int i = z ? 4 : 3;
        if (this.e == null) {
            byte[] bArr = this.f4365a;
            if (bArr.length < 2) {
                return i;
            }
            int length = bArr.length - 2;
            int i2 = this.d;
            int i3 = length / (i2 - 1);
            return i + (m0.a(true, i2) * i3) + m0.a(true, this.f4365a.length - (i3 * (this.d - 1)));
        }
        int i4 = 0;
        while (true) {
            AbstractC1259r[] abstractC1259rArr = this.e;
            if (i4 >= abstractC1259rArr.length) {
                return i;
            }
            i += abstractC1259rArr[i4].a(true);
            i4++;
        }
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        if (!g()) {
            byte[] bArr = this.f4365a;
            int length = bArr.length;
            m0Var.b(z, 3);
            m0Var.c(length);
            m0Var.f4343a.write(bArr, 0, length);
            return;
        }
        m0Var.b(z, 35);
        m0Var.f4343a.write(128);
        AbstractC1259r[] abstractC1259rArr = this.e;
        if (abstractC1259rArr != null) {
            m0Var.a((o0[]) abstractC1259rArr);
        } else {
            byte[] bArr2 = this.f4365a;
            if (bArr2.length >= 2) {
                byte b = bArr2[0];
                int length2 = bArr2.length;
                int i = length2 - 1;
                int i2 = this.d;
                int i3 = i2 - 1;
                while (i > i3) {
                    m0Var.b(true, 3);
                    m0Var.c(i2);
                    m0Var.f4343a.write(0);
                    m0Var.f4343a.write(this.f4365a, length2 - i, i3);
                    i -= i3;
                }
                m0Var.b(true, 3);
                m0Var.c(i + 1);
                m0Var.f4343a.write(b);
                m0Var.f4343a.write(this.f4365a, length2 - i, i);
            }
        }
        m0Var.f4343a.write(0);
        m0Var.f4343a.write(0);
    }
}
