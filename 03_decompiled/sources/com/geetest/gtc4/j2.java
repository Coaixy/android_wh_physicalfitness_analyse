package com.geetest.gtc4;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class j2 implements t {

    /* renamed from: a, reason: collision with root package name */
    public final h3 f4474a;

    public j2(h3 h3Var) {
        this.f4474a = h3Var;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        return new i2(this.f4474a.b());
    }

    @Override // com.geetest.gtc4.t
    public final InputStream c() {
        return this.f4474a;
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            return new i2(this.f4474a.b());
        } catch (IOException e) {
            throw new v("IOException converting stream to byte array: " + e.getMessage(), e);
        }
    }
}
