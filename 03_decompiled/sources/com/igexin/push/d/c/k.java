package com.igexin.push.d.c;

import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class k extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6253a = 5;
    public boolean b;
    public boolean c;
    public String d;
    public String e;
    public long f;

    public k() {
        this.m = 5;
    }

    @Override // com.igexin.push.d.c.c, com.igexin.c.a.d.a.a
    public final void a() {
        this.e = null;
        this.d = null;
    }

    @Override // com.igexin.push.d.c.c
    public final byte[] b() {
        int i;
        int i2;
        byte b = this.b ? SignedBytes.MAX_POWER_OF_TWO : (byte) 0;
        int i3 = 1;
        byte[] bArr = null;
        if (this.c) {
            byte b2 = (byte) (b | 128);
            try {
                bArr = this.e.getBytes(this.d);
                i = bArr.length;
                i2 = i + 3;
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
                i2 = 3;
                i = 0;
            }
            b = (byte) (b2 | c.a(this.d));
        } else {
            i = 0;
            i2 = 1;
        }
        byte[] bArr2 = new byte[i2 + 8];
        bArr2[0] = b;
        if (this.c) {
            i3 = com.igexin.c.a.b.g.b(i, bArr2, 1);
            if (bArr != null) {
                i3 = com.igexin.c.a.b.g.a(bArr, bArr2, 2, i) + 2;
            }
        }
        com.igexin.c.a.b.g.a(this.f, bArr2, i3);
        return bArr2;
    }

    @Override // com.igexin.push.d.c.c
    public final void a(byte[] bArr) {
        byte b = bArr[0];
        int i = 1;
        this.b = (b & SignedBytes.MAX_POWER_OF_TWO) != 0;
        boolean z = (b & 128) != 0;
        this.c = z;
        if (z) {
            this.d = c.a(b);
            int b2 = com.igexin.c.a.b.g.b(bArr, 1);
            i = b2 + 3;
            try {
                this.e = new String(bArr, 3, b2, this.d);
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
        }
        if (bArr.length > i) {
            this.f = com.igexin.c.a.b.g.d(bArr, i);
            com.igexin.c.a.c.a.a("LoginResult|session = " + this.f, new Object[0]);
        }
    }
}
