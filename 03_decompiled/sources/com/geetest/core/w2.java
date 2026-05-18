package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class w2 implements u, a3 {

    /* renamed from: a, reason: collision with root package name */
    public w0 f4388a;

    public w2(w0 w0Var) {
        this.f4388a = w0Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        return r2.b(this.f4388a.b());
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return r2.b(this.f4388a.b());
        } catch (IOException e) {
            throw new n0(e.getMessage(), e);
        }
    }
}
