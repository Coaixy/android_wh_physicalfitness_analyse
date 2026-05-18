package com.geetest.core;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class d2 implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public z2 f4284a;

    public d2(z2 z2Var) {
        this.f4284a = z2Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        return new c2(this.f4284a.a());
    }

    @Override // com.geetest.core.l0
    public InputStream c() {
        return this.f4284a;
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return new c2(this.f4284a.a());
        } catch (IOException e) {
            throw new n0("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }
}
