package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class v1 implements u, a3 {

    /* renamed from: a, reason: collision with root package name */
    public w0 f4383a;

    public v1(w0 w0Var) {
        this.f4383a = w0Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        try {
            return new q2(new t2(this.f4383a.b()));
        } catch (IllegalArgumentException e) {
            throw new x(e.getMessage(), e);
        }
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return b();
        } catch (IOException e) {
            throw new n0("unable to get DER object", e);
        } catch (IllegalArgumentException e2) {
            throw new n0("unable to get DER object", e2);
        }
    }
}
