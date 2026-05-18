package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f4451a;

    public f0(Class cls) {
        this.f4451a = cls;
    }

    public abstract w a(i2 i2Var);

    public w a(z zVar) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final w a(d0 d0Var) {
        int i = d0Var.b;
        if (i != 128) {
            throw new IllegalStateException("Expected CONTEXT tag but found ".concat(i != 64 ? i != 128 ? i != 192 ? "UNIVERSAL" : "PRIVATE" : "CONTEXT" : "APPLICATION"));
        }
        if (1 == d0Var.f4442a) {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        w d = d0Var.d.d();
        int i2 = d0Var.f4442a;
        if (i2 == 3) {
            d = a(d0Var.c(d));
        } else if (i2 == 4) {
            d = d instanceof z ? a((z) d) : a((i2) d);
        } else if (!this.f4451a.isInstance(d)) {
            throw new IllegalStateException("unexpected object: ".concat(d.getClass().getName()));
        }
        if (this.f4451a.isInstance(d)) {
            return d;
        }
        throw new IllegalStateException("unexpected object: ".concat(d.getClass().getName()));
    }
}
