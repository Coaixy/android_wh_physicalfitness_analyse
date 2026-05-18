package com.geetest.core;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class d1 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4283a;

    public d1(byte[] bArr, boolean z) {
        this.f4283a = z ? c.a(bArr) : bArr;
    }

    @Override // com.geetest.core.o0
    public final int a(boolean z) {
        return m0.a(z, this.f4283a.length);
    }

    @Override // com.geetest.core.o0
    public final boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public final int hashCode() {
        return c.c(this.f4283a);
    }

    @Override // com.geetest.core.o0
    public final void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 21, this.f4283a);
    }

    @Override // com.geetest.core.o0
    public final boolean a(o0 o0Var) {
        if (o0Var instanceof d1) {
            return Arrays.equals(this.f4283a, ((d1) o0Var).f4283a);
        }
        return false;
    }
}
