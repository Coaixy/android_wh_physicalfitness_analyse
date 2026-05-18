package com.geetest.core;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class p2 implements s {

    /* renamed from: a, reason: collision with root package name */
    public final z2 f4356a;
    public int b = 0;

    public p2(z2 z2Var) {
        this.f4356a = z2Var;
    }

    @Override // com.geetest.core.s
    public InputStream a() throws IOException {
        z2 z2Var = this.f4356a;
        int i = z2Var.d;
        if (i < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int read = z2Var.read();
        this.b = read;
        if (read > 0) {
            if (i < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (read > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
        }
        return this.f4356a;
    }

    @Override // com.geetest.core.a3
    public o0 b() throws IOException {
        return AbstractC1259r.a(this.f4356a.a());
    }

    @Override // com.geetest.core.u
    public o0 d() {
        try {
            return AbstractC1259r.a(this.f4356a.a());
        } catch (IOException e) {
            throw new n0("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }

    @Override // com.geetest.core.s
    public int e() {
        return this.b;
    }
}
