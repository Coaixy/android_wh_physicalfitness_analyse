package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class i1 extends k0 {
    public final int d;
    public final k0[] e;

    public i1(byte[] bArr, int i) {
        this(bArr, null, i);
    }

    public static byte[] a(k0[] k0VarArr) {
        int length = k0VarArr.length;
        if (length == 0) {
            return k0.c;
        }
        if (length == 1) {
            return k0VarArr[0].f4331a;
        }
        int i = 0;
        for (k0 k0Var : k0VarArr) {
            i += k0Var.f4331a.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (k0 k0Var2 : k0VarArr) {
            byte[] bArr2 = k0Var2.f4331a;
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return true;
    }

    public i1(k0[] k0VarArr, int i) {
        this(a(k0VarArr), k0VarArr, i);
    }

    public i1(byte[] bArr, k0[] k0VarArr, int i) {
        super(bArr);
        this.e = k0VarArr;
        this.d = i;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        int i = z ? 4 : 3;
        if (this.e == null) {
            int length = this.f4331a.length;
            int i2 = this.d;
            int i3 = length / i2;
            int a2 = i + (m0.a(true, i2) * i3);
            int length2 = this.f4331a.length - (i3 * this.d);
            return length2 > 0 ? a2 + m0.a(true, length2) : a2;
        }
        int i4 = 0;
        while (true) {
            k0[] k0VarArr = this.e;
            if (i4 >= k0VarArr.length) {
                return i;
            }
            i += k0VarArr[i4].a(true);
            i4++;
        }
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.b(z, 36);
        m0Var.f4343a.write(128);
        k0[] k0VarArr = this.e;
        if (k0VarArr == null) {
            int i = 0;
            while (true) {
                byte[] bArr = this.f4331a;
                if (i >= bArr.length) {
                    break;
                }
                int min = Math.min(bArr.length - i, this.d);
                byte[] bArr2 = this.f4331a;
                m0Var.b(true, 4);
                m0Var.c(min);
                m0Var.f4343a.write(bArr2, i, min);
                i += min;
            }
        } else {
            m0Var.a((o0[]) k0VarArr);
        }
        m0Var.f4343a.write(0);
        m0Var.f4343a.write(0);
    }
}
