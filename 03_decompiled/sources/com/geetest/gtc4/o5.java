package com.geetest.gtc4;

import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class o5 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f4496a;
    public final int b;

    public o5(InputStream inputStream, int i) {
        this.f4496a = inputStream;
        this.b = i;
    }

    public final void a() {
        InputStream inputStream = this.f4496a;
        if (inputStream instanceof j5) {
            j5 j5Var = (j5) inputStream;
            j5Var.f = true;
            j5Var.b();
        }
    }
}
