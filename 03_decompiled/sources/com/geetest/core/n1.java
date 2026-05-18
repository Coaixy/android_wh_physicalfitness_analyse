package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class n1 implements u, a3 {

    /* renamed from: a, reason: collision with root package name */
    public w0 f4348a;

    public n1(w0 w0Var) {
        this.f4348a = w0Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        return new m1(this.f4348a.b());
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return new m1(this.f4348a.b());
        } catch (IOException e) {
            throw new n0(e.getMessage(), e);
        }
    }
}
