package com.opos.exoplayer.core.i;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f7834a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;

    public i(byte[] bArr, int i) {
        o oVar = new o(bArr);
        oVar.a(i * 8);
        this.f7834a = oVar.c(16);
        this.b = oVar.c(16);
        this.c = oVar.c(24);
        this.d = oVar.c(24);
        this.e = oVar.c(20);
        this.f = oVar.c(3) + 1;
        this.g = oVar.c(5) + 1;
        this.h = ((oVar.c(4) & 15) << 32) | (oVar.c(32) & KeyboardMap.kValueMask);
    }

    public int a() {
        return this.g * this.e;
    }

    public long b() {
        return (this.h * 1000000) / this.e;
    }
}
