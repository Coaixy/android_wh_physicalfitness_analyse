package com.geetest.gtc4;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a3 implements f, i5 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4427a;

    public a3(c0 c0Var) {
        this.f4427a = c0Var;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        g a2 = this.f4427a.a();
        return a2.b < 1 ? x2.f4540a : new z2(a2);
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            g a2 = this.f4427a.a();
            return a2.b < 1 ? x2.f4540a : new z2(a2);
        } catch (IOException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
