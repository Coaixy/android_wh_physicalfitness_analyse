package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class p1 implements u, a3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f4355a;
    public final int b;
    public final w0 c;

    public p1(int i, int i2, w0 w0Var) {
        this.f4355a = i;
        this.b = i2;
        this.c = w0Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        return this.c.a(this.f4355a, this.b);
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return b();
        } catch (IOException e) {
            throw new n0(e.getMessage());
        }
    }
}
