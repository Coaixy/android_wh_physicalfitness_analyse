package com.geetest.core;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class y0 extends o0 implements u, a3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f4395a;
    public final int b;
    public final int c;
    public final u d;

    public y0(boolean z, int i, u uVar) {
        this(z, 128, i, uVar);
    }

    public static o0 a(int i, int i2, v vVar) {
        return vVar.b == 1 ? new x2(3, i, i2, vVar.a(0)) : new x2(4, i, i2, r2.a(vVar));
    }

    @Override // com.geetest.core.a3
    public final o0 b() {
        return this;
    }

    public abstract r0 c(o0 o0Var);

    @Override // com.geetest.core.o0
    public o0 h() {
        return new j2(this.f4395a, this.b, this.c, this.d);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return (((this.b * 7919) ^ this.c) ^ (l() ? 15 : 240)) ^ this.d.d().hashCode();
    }

    @Override // com.geetest.core.o0
    public o0 i() {
        return new x2(this.f4395a, this.b, this.c, this.d);
    }

    public h0 j() {
        u uVar = this.d;
        return uVar instanceof h0 ? (h0) uVar : uVar.d();
    }

    public int k() {
        return this.c;
    }

    public boolean l() {
        int i = this.f4395a;
        return i == 1 || i == 3;
    }

    public String toString() {
        return c.a(this.b, this.c) + this.d;
    }

    public y0(boolean z, int i, int i2, u uVar) {
        this(z ? 1 : 2, i, i2, uVar);
    }

    public y0(int i, int i2, int i3, u uVar) {
        if (uVar == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i2 != 0 && (i2 & 192) == i2) {
            this.f4395a = i;
            this.b = i2;
            this.c = i3;
            this.d = uVar;
            return;
        }
        throw new IllegalArgumentException("invalid tag class: " + i2);
    }

    @Override // com.geetest.core.o0
    public final boolean a(o0 o0Var) {
        if (!(o0Var instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) o0Var;
        if (this.c != y0Var.c || this.b != y0Var.b) {
            return false;
        }
        if (this.f4395a != y0Var.f4395a && l() != y0Var.l()) {
            return false;
        }
        o0 d = this.d.d();
        o0 d2 = y0Var.d.d();
        if (d == d2) {
            return true;
        }
        if (!l()) {
            try {
                return Arrays.equals(f(), y0Var.f());
            } catch (IOException unused) {
                return false;
            }
        }
        return d.a(d2);
    }
}
