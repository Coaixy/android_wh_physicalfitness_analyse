package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class u2 implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public w0 f4378a;

    public u2(w0 w0Var) {
        this.f4378a = w0Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        return r2.a(this.f4378a.b());
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return r2.a(this.f4378a.b());
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
