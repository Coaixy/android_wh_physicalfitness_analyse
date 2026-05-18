package com.geetest.gtc4;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class l1 implements f, i5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f4480a;
    public final int b;
    public final c0 c;

    public l1(int i, int i2, c0 c0Var) {
        this.f4480a = i;
        this.b = i2;
        this.c = c0Var;
    }

    public w b() {
        return this.c.a(this.f4480a, this.b);
    }

    @Override // com.geetest.gtc4.f
    public final w d() {
        try {
            return b();
        } catch (IOException e) {
            throw new v(e.getMessage());
        }
    }
}
