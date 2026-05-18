package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class o0 extends h0 {
    public abstract int a(boolean z) throws IOException;

    public abstract void a(m0 m0Var, boolean z) throws IOException;

    public abstract boolean a(o0 o0Var);

    public final boolean b(o0 o0Var) {
        return this == o0Var || a(o0Var);
    }

    @Override // com.geetest.core.h0, com.geetest.core.u
    public final o0 d() {
        return this;
    }

    @Override // com.geetest.core.h0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && a(((u) obj).d());
    }

    public abstract boolean g();

    public o0 h() {
        return this;
    }

    public o0 i() {
        return this;
    }
}
