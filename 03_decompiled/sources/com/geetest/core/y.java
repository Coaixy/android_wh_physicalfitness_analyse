package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class y extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public j0 f4394a;
    public e0 b;
    public o0 c;
    public int d;
    public o0 e;

    public y(r0 r0Var) {
        int i = 0;
        o0 a2 = a(r0Var, 0);
        if (a2 instanceof j0) {
            this.f4394a = (j0) a2;
            a2 = a(r0Var, 1);
            i = 1;
        }
        if (a2 instanceof e0) {
            this.b = (e0) a2;
            i++;
            a2 = a(r0Var, i);
        }
        if (!(a2 instanceof y0)) {
            this.c = a2;
            i++;
            a2 = a(r0Var, i);
        }
        if (r0Var.m() != i + 1) {
            throw new IllegalArgumentException("input sequence too large");
        }
        if (!(a2 instanceof y0)) {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
        y0 y0Var = (y0) a2;
        this.d = a(y0Var.k());
        this.e = a(y0Var);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) throws IOException {
        return j().a(z);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return true;
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        return new u1(this.f4394a, this.b, this.c, this.d, this.e);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return (((c.a((Object) this.f4394a) ^ c.a((Object) this.b)) ^ c.a((Object) this.c)) ^ this.d) ^ this.e.hashCode();
    }

    @Override // com.geetest.core.o0
    public o0 i() {
        return new q2(this.f4394a, this.b, this.c, this.d, this.e);
    }

    public abstract r0 j();

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.b(z, 40);
        j().a(m0Var, false);
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (this == o0Var) {
            return true;
        }
        if (!(o0Var instanceof y)) {
            return false;
        }
        y yVar = (y) o0Var;
        return c.a(this.f4394a, yVar.f4394a) && c.a(this.b, yVar.b) && c.a(this.c, yVar.c) && this.d == yVar.d && this.e.b(yVar.e);
    }

    public static int a(int i) {
        if (i >= 0 && i <= 2) {
            return i;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i);
    }

    public static o0 a(int i, o0 o0Var) {
        if (i != 1) {
            return i != 2 ? o0Var : AbstractC1259r.b.a(o0Var);
        }
        return k0.b.a(o0Var);
    }

    public static o0 a(y0 y0Var) {
        c.a(y0Var);
        int i = y0Var.c;
        if (i == 0) {
            if (y0Var.l()) {
                u uVar = y0Var.d;
                return (uVar instanceof h0 ? (h0) uVar : uVar.d()).d();
            }
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        if (i == 1) {
            return (k0) k0.b.a(y0Var, false);
        }
        if (i == 2) {
            return (AbstractC1259r) AbstractC1259r.b.a(y0Var, false);
        }
        throw new IllegalArgumentException("invalid tag: " + c.a(y0Var.b, y0Var.c));
    }

    public y(j0 j0Var, e0 e0Var, o0 o0Var, int i, o0 o0Var2) {
        this.f4394a = j0Var;
        this.b = e0Var;
        this.c = o0Var;
        this.d = a(i);
        this.e = a(i, o0Var2);
    }

    public static o0 a(r0 r0Var, int i) {
        if (r0Var.m() > i) {
            return r0Var.a(i).d();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }
}
