package com.geetest.core;

import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class d3 extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f4285a;
    public int b;

    public d3(InputStream inputStream, int i) {
        this.f4285a = inputStream;
        this.b = i;
    }

    public void a(boolean z) {
        InputStream inputStream = this.f4285a;
        if (inputStream instanceof b3) {
            b3 b3Var = (b3) inputStream;
            b3Var.f = z;
            b3Var.a();
        }
    }
}
