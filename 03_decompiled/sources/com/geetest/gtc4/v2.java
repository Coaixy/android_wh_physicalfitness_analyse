package com.geetest.gtc4;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class v2 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final h3 f4530a;
    public int b = 0;

    public v2(h3 h3Var) {
        this.f4530a = h3Var;
    }

    @Override // com.geetest.gtc4.c
    public final InputStream a() {
        h3 h3Var = this.f4530a;
        int i = h3Var.d;
        if (i < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int read = h3Var.read();
        this.b = read;
        if (read > 0) {
            if (i < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (read > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
        }
        return this.f4530a;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        return b.a(this.f4530a.b());
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            return b.a(this.f4530a.b());
        } catch (IOException e) {
            throw new v("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }

    @Override // com.geetest.gtc4.c
    public final int e() {
        return this.b;
    }
}
