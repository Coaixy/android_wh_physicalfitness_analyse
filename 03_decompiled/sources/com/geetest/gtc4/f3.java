package com.geetest.gtc4;

import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class f3 {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f4454a;
    public o7 b;

    public f3(p5 p5Var) {
        this.f4454a = p5Var;
        Objects.requireNonNull(p5Var, "majorType is null");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) obj;
        o7 o7Var = this.b;
        return o7Var != null ? o7Var.equals(f3Var.b) && this.f4454a == f3Var.f4454a : f3Var.b == null && this.f4454a == f3Var.f4454a;
    }

    public int hashCode() {
        return Objects.hash(this.f4454a, this.b);
    }
}
