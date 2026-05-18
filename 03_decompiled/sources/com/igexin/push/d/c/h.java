package com.igexin.push.d.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class h extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6250a = 97;
    public byte b;
    public byte c;

    public h() {
        this.m = 97;
    }

    @Override // com.igexin.push.d.c.c, com.igexin.c.a.d.a.a
    public final void a() {
        this.b = (byte) 0;
        this.c = (byte) 0;
    }

    @Override // com.igexin.push.d.c.c
    public final byte[] b() {
        return new byte[]{this.b, this.c};
    }

    @Override // com.igexin.push.d.c.c
    public final void a(byte[] bArr) {
        this.b = bArr[0];
        this.c = bArr[1];
    }
}
