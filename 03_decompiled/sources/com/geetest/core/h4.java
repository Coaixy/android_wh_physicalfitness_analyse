package com.geetest.core;

import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class h4 {

    /* renamed from: a, reason: collision with root package name */
    public final l4 f4313a;
    public v4 b;

    public h4(l4 l4Var) {
        this.f4313a = l4Var;
        Objects.requireNonNull(l4Var, "majorType is null");
    }

    public void a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("tag number must be 0 or greater");
        }
        this.b = new v4(j);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        v4 v4Var = this.b;
        return v4Var != null ? v4Var.equals(h4Var.b) && this.f4313a == h4Var.f4313a : h4Var.b == null && this.f4313a == h4Var.f4313a;
    }

    public int hashCode() {
        return Objects.hash(this.f4313a, this.b);
    }
}
