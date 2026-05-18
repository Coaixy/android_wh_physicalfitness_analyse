package com.geetest.core;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class g1 implements s {

    /* renamed from: a, reason: collision with root package name */
    public w0 f4305a;
    public q1 b;

    public g1(w0 w0Var) {
        this.f4305a = w0Var;
    }

    @Override // com.geetest.core.s
    public InputStream a() throws IOException {
        q1 q1Var = new q1(this.f4305a, false);
        this.b = q1Var;
        return q1Var;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        q1 q1Var = new q1(this.f4305a, false);
        return new f1(n3.a(q1Var), q1Var.d, 1000);
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            q1 q1Var = new q1(this.f4305a, false);
            return new f1(n3.a(q1Var), q1Var.d, 1000);
        } catch (IOException e) {
            throw new n0("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }

    @Override // com.geetest.core.s
    public int e() {
        return this.b.d;
    }
}
