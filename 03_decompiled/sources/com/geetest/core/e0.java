package com.geetest.core;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class e0 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4291a;

    public e0(byte[] bArr, boolean z) {
        if (a(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f4291a = z ? c.a(bArr) : bArr;
        b(bArr);
    }

    public static int b(byte[] bArr) {
        int length = bArr.length - 1;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (bArr[i] != (bArr[i2] >> 7)) {
                break;
            }
            i = i2;
        }
        return i;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, this.f4291a.length);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return c.c(this.f4291a);
    }

    public BigInteger j() {
        return new BigInteger(this.f4291a);
    }

    public String toString() {
        return j().toString();
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 2, this.f4291a);
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (o0Var instanceof e0) {
            return Arrays.equals(this.f4291a, ((e0) o0Var).f4291a);
        }
        return false;
    }

    public static boolean a(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return bArr[0] == (bArr[1] >> 7) && !h3.a("com.geetest.core.asn1.allow_unsafe_integer");
        }
        return false;
    }
}
