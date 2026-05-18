package com.geetest.core;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class j1 implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public w0 f4329a;

    public j1(w0 w0Var) {
        this.f4329a = w0Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        return new i1(n3.a(new r1(this.f4329a)), null, 1000);
    }

    @Override // com.geetest.core.l0
    public InputStream c() {
        return new r1(this.f4329a);
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return new i1(n3.a(new r1(this.f4329a)), 1000);
        } catch (IOException e) {
            throw new n0("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }
}
