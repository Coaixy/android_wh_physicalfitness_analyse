package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class i0 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final b0 f4318a;

    public i0(b0 b0Var) {
        this.f4318a = b0Var;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, this.f4318a.f4275a.length);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return false;
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        b0 b0Var = this.f4318a;
        b0Var.getClass();
        return b0Var == this.f4318a ? this : new i0(b0Var);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return ~c.c(this.f4318a.f4275a);
    }

    @Override // com.geetest.core.o0
    public o0 i() {
        b0 b0Var = this.f4318a;
        b0Var.getClass();
        return b0Var == this.f4318a ? this : new i0(b0Var);
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.b(z, 7);
        m0Var.a(false, 25, this.f4318a.f4275a);
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (o0Var instanceof i0) {
            return this.f4318a.a(((i0) o0Var).f4318a);
        }
        return false;
    }
}
