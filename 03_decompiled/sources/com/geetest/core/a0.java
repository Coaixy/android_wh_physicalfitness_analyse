package com.geetest.core;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class a0 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4270a;

    public a0(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.f4270a = bArr;
        if (!a(0) || !a(1) || !a(2) || !a(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }

    public final boolean a(int i) {
        byte b;
        byte[] bArr = this.f4270a;
        return bArr.length > i && (b = bArr[i]) >= 48 && b <= 57;
    }

    @Override // com.geetest.core.o0
    public final boolean g() {
        return false;
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        return new x1(this.f4270a);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return c.c(this.f4270a);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, this.f4270a.length);
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 24, this.f4270a);
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (o0Var instanceof a0) {
            return Arrays.equals(this.f4270a, ((a0) o0Var).f4270a);
        }
        return false;
    }
}
