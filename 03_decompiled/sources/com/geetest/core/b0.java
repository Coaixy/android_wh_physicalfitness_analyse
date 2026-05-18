package com.geetest.core;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class b0 extends o0 {
    public static final c1 b = new a(b0.class, 25);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4275a;

    public class a extends c1 {
        public a(Class cls, int i) {
            super(cls, i);
        }

        @Override // com.geetest.core.c1
        public o0 a(c2 c2Var) {
            return b0.a(c2Var.f4331a);
        }
    }

    public b0(byte[] bArr, boolean z) {
        if (bArr == null) {
            throw new NullPointerException("'contents' cannot be null");
        }
        this.f4275a = z ? c.a(bArr) : bArr;
    }

    @Override // com.geetest.core.o0
    public final int a(boolean z) {
        return m0.a(z, this.f4275a.length);
    }

    @Override // com.geetest.core.o0
    public final boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public final int hashCode() {
        return c.c(this.f4275a);
    }

    @Override // com.geetest.core.o0
    public final void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 25, this.f4275a);
    }

    @Override // com.geetest.core.o0
    public final boolean a(o0 o0Var) {
        if (o0Var instanceof b0) {
            return Arrays.equals(this.f4275a, ((b0) o0Var).f4275a);
        }
        return false;
    }

    public static b0 a(byte[] bArr) {
        return new y1(bArr, false);
    }
}
