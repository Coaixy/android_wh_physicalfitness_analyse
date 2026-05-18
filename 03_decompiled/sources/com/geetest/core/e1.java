package com.geetest.core;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class e1 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4292a;

    public e1(byte[] bArr, boolean z) {
        this.f4292a = z ? c.a(bArr) : bArr;
    }

    @Override // com.geetest.core.o0
    public final int a(boolean z) {
        return m0.a(z, this.f4292a.length);
    }

    @Override // com.geetest.core.o0
    public final boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public final int hashCode() {
        return c.c(this.f4292a);
    }

    public String toString() {
        return i3.a(this.f4292a);
    }

    @Override // com.geetest.core.o0
    public final void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 26, this.f4292a);
    }

    @Override // com.geetest.core.o0
    public final boolean a(o0 o0Var) {
        if (o0Var instanceof e1) {
            return Arrays.equals(this.f4292a, ((e1) o0Var).f4292a);
        }
        return false;
    }
}
