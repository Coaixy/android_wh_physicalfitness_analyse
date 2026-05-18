package com.geetest.core;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f4343a;

    public m0(OutputStream outputStream) {
        this.f4343a = outputStream;
    }

    public static int a(int i) {
        if (i < 128) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 8;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public static int b(int i) {
        if (i < 31) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 7;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public final void c(int i) throws IOException {
        if (i < 128) {
            this.f4343a.write(i);
            return;
        }
        int i2 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i3 = i2 - 1;
            bArr[i3] = (byte) i;
            i >>>= 8;
            if (i == 0) {
                int i4 = i2 - 2;
                bArr[i4] = (byte) ((5 - i3) | 128);
                this.f4343a.write(bArr, i4, 6 - i3);
                return;
            }
            i2 = i3;
        }
    }

    public e2 a() {
        return new e2(this.f4343a);
    }

    public s2 b() {
        return new s2(this.f4343a);
    }

    public final void a(boolean z, int i, int i2) throws IOException {
        if (z) {
            if (i2 < 31) {
                this.f4343a.write(i | i2);
                return;
            }
            byte[] bArr = new byte[6];
            int i3 = 5;
            bArr[5] = (byte) (i2 & 127);
            while (i2 > 127) {
                i2 >>>= 7;
                i3--;
                bArr[i3] = (byte) ((i2 & 127) | 128);
            }
            int i4 = i3 - 1;
            bArr[i4] = (byte) (31 | i);
            this.f4343a.write(bArr, i4, 6 - i4);
        }
    }

    public final void b(boolean z, int i) throws IOException {
        if (z) {
            this.f4343a.write(i);
        }
    }

    public void a(u[] uVarArr) throws IOException {
        for (u uVar : uVarArr) {
            uVar.d().a(this, true);
        }
    }

    public final void a(boolean z, int i, byte[] bArr) throws IOException {
        b(z, i);
        c(bArr.length);
        this.f4343a.write(bArr, 0, bArr.length);
    }

    public final void a(boolean z, int i, u[] uVarArr) throws IOException {
        b(z, i);
        this.f4343a.write(128);
        a(uVarArr);
        this.f4343a.write(0);
        this.f4343a.write(0);
    }

    public void a(o0 o0Var, boolean z) throws IOException {
        o0Var.a(this, z);
    }

    public void a(o0[] o0VarArr) throws IOException {
        for (o0 o0Var : o0VarArr) {
            o0Var.a(this, true);
        }
    }

    public static int a(boolean z, int i) {
        return (z ? 1 : 0) + a(i) + i;
    }
}
