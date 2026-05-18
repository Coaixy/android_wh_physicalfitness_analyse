package com.geetest.gtc4;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b2 implements f, i5 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4432a;

    public b2(c0 c0Var) {
        this.f4432a = c0Var;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        try {
            return new w2(new z2(this.f4432a.a()));
        } catch (IllegalArgumentException e) {
            throw new i(e.getMessage(), e);
        }
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            return b();
        } catch (IOException e) {
            throw new v("unable to get DER object", e);
        } catch (IllegalArgumentException e2) {
            throw new v("unable to get DER object", e2);
        }
    }
}
