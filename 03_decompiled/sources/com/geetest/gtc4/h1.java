package com.geetest.gtc4;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class h1 implements f, i5 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4464a;

    public h1(c0 c0Var) {
        this.f4464a = c0Var;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        return new g1(this.f4464a.a());
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            return b();
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
