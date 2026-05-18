package com.igexin.push.d.c;

import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class l extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6254a = 36;
    public long b;

    public l() {
        this.m = 36;
        this.n = Ascii.DC4;
    }

    @Override // com.igexin.push.d.c.c
    public final void a(byte[] bArr) {
        this.b = com.igexin.c.a.b.g.d(bArr, 0);
    }

    @Override // com.igexin.push.d.c.c
    public final byte[] b() {
        byte[] bArr = new byte[8];
        com.igexin.c.a.b.g.a(this.b, bArr, 0);
        return bArr;
    }
}
