package com.geetest.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f4280a;

    public c1(Class cls, int i) {
        this.f4280a = cls;
    }

    public abstract o0 a(c2 c2Var);

    public final o0 a(o0 o0Var) {
        if (this.f4280a.isInstance(o0Var)) {
            return o0Var;
        }
        throw new IllegalStateException("unexpected object: " + o0Var.getClass().getName());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public o0 a(r0 r0Var) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public final o0 a(y0 y0Var, boolean z) {
        o0 a2;
        y0 a3 = c.a(y0Var);
        if (z) {
            if (a3.l()) {
                a2 = a(a3.d.d());
            } else {
                throw new IllegalStateException("object explicit - implicit expected.");
            }
        } else if (1 != a3.f4395a) {
            o0 d = a3.d.d();
            int i = a3.f4395a;
            if (i == 3) {
                a2 = a(a3.c(d));
            } else if (i != 4) {
                a2 = a(d);
            } else if (d instanceof r0) {
                a2 = a((r0) d);
            } else {
                a2 = a((c2) d);
            }
        } else {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        return a(a2);
    }
}
