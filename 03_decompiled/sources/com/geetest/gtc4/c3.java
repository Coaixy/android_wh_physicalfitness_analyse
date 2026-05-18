package com.geetest.gtc4;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c3 implements f, i5 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4439a;

    public c3(c0 c0Var) {
        this.f4439a = c0Var;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        return x2.a(this.f4439a.a());
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            return x2.a(this.f4439a.a());
        } catch (IOException e) {
            throw new v(e.getMessage(), e);
        }
    }
}
