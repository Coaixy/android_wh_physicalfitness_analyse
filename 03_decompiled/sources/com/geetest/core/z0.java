package com.geetest.core;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class z0 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4400a;

    public z0(byte[] bArr) {
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f4400a = bArr;
        if (!a(0) || !a(1)) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    public final boolean a(int i) {
        byte b;
        byte[] bArr = this.f4400a;
        return bArr.length > i && (b = bArr[i]) >= 48 && b <= 57;
    }

    @Override // com.geetest.core.o0
    public final boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return c.c(this.f4400a);
    }

    public String toString() {
        return i3.a(this.f4400a);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, this.f4400a.length);
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 23, this.f4400a);
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (o0Var instanceof z0) {
            return Arrays.equals(this.f4400a, ((z0) o0Var).f4400a);
        }
        return false;
    }
}
