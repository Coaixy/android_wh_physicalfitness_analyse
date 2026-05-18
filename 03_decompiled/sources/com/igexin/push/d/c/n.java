package com.igexin.push.d.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n extends c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6256a = 26;
    private static final String j = "com.igexin.push.d.c.n";
    public int b;
    public int c;
    public long d;
    public String e;
    public Object f;
    public Object g;
    public String h;
    public String i = "UTF-8";

    public n() {
        this.m = 26;
    }

    private boolean e() {
        return this.c == 64;
    }

    private boolean f() {
        return this.c == 192;
    }

    private void g() {
        this.c = 128;
    }

    private void h() {
        this.c = 64;
    }

    private void i() {
        this.c = 192;
    }

    @Override // com.igexin.push.d.c.c, com.igexin.c.a.d.a.a
    public final void a() {
        this.e = null;
        this.g = null;
        this.f = null;
        this.i = null;
    }

    @Override // com.igexin.push.d.c.c
    public final byte[] b() {
        byte[] bArr = null;
        try {
            byte[] bytes = this.e.getBytes(this.i);
            byte[] bytes2 = this.h.getBytes(this.i);
            byte[] bytes3 = !"".equals(this.f) ? this.c == 192 ? (byte[]) this.f : ((String) this.f).getBytes(this.i) : null;
            Object obj = this.g;
            byte[] bArr2 = obj != null ? (byte[]) obj : null;
            int length = bytes3 == null ? 0 : bytes3.length;
            int length2 = bArr2 == null ? 0 : bArr2.length;
            byte[] a2 = com.igexin.c.a.b.g.a(length);
            byte[] a3 = com.igexin.c.a.b.g.a(length2);
            bArr = new byte[bytes.length + 13 + a2.length + length + a3.length + length2 + bytes2.length];
            com.igexin.c.a.b.g.b(this.b, bArr, 0);
            bArr[2] = (byte) (this.c | c.a(this.i));
            com.igexin.c.a.b.g.a(this.d, bArr, 3);
            bArr[11] = (byte) bytes.length;
            int a4 = com.igexin.c.a.b.g.a(bytes, bArr, 12, bytes.length) + 12;
            int a5 = a4 + com.igexin.c.a.b.g.a(a2, bArr, a4, a2.length);
            if (length > 0) {
                a5 += com.igexin.c.a.b.g.a(bytes3, bArr, a5, length);
            }
            int a6 = a5 + com.igexin.c.a.b.g.a(a3, bArr, a5, a3.length);
            if (length2 > 0) {
                a6 += com.igexin.c.a.b.g.a(bArr2, bArr, a6, length2);
            }
            bArr[a6] = (byte) bytes2.length;
            com.igexin.c.a.b.g.a(bytes2, bArr, a6 + 1, bytes2.length);
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
        }
        return bArr;
    }

    public final boolean d() {
        return this.c == 128;
    }

    public String toString() {
        return "{\"msgID\":" + this.b + ", \"msgType\":" + this.c + ", \"msgDate\":" + this.d + ", \"msgAddress\":\"" + this.e + "\", \"msgContent\":" + this.f + ", \"msgExtra\":" + this.g + ", \"msgCID\":\"" + this.h + "\", \"charset\":\"" + this.i + "\", \"command\":" + this.m + ", \"property\":" + ((int) this.n) + ", \"expandProperty\":" + ((int) this.o) + ", \"tag\":\"" + this.y + "\"}";
    }

    @Override // com.igexin.push.d.c.c
    public final void a(byte[] bArr) {
        int i;
        int i2;
        this.b = com.igexin.c.a.b.g.b(bArr, 0);
        byte b = bArr[2];
        this.c = b & 192;
        this.i = c.a(b);
        this.d = com.igexin.c.a.b.g.d(bArr, 3);
        int i3 = bArr[11] & 255;
        try {
            this.e = new String(bArr, 12, i3, this.i);
        } catch (Exception e) {
            this.e = "";
            com.igexin.c.a.c.a.a(e);
        }
        int i4 = i3 + 12;
        int i5 = 0;
        while (true) {
            int i6 = bArr[i4];
            i = i5 | (i6 & 127);
            if ((i6 & 128) == 0) {
                break;
            }
            i5 = i << 7;
            i4++;
        }
        int i7 = i4 + 1;
        if (i > 0) {
            if (this.c == 192) {
                byte[] bArr2 = new byte[i];
                this.f = bArr2;
                System.arraycopy(bArr, i7, bArr2, 0, i);
            } else {
                try {
                    this.f = new String(bArr, i7, i, this.i);
                } catch (Exception e2) {
                    com.igexin.c.a.c.a.a(e2);
                }
            }
        }
        int i8 = i7 + i;
        int i9 = 0;
        while (true) {
            int i10 = bArr[i8];
            i2 = i9 | (i10 & 127);
            if ((i10 & 128) == 0) {
                break;
            }
            i9 = i2 << 7;
            i8++;
        }
        int i11 = i8 + 1;
        if (i2 > 0) {
            byte[] bArr3 = new byte[i2];
            this.g = bArr3;
            System.arraycopy(bArr, i11, bArr3, 0, i2);
        }
        int i12 = i11 + i2;
        if (bArr.length > i12) {
            try {
                this.h = new String(bArr, i12 + 1, bArr[i12] & 255, this.i);
            } catch (Exception e3) {
                com.igexin.c.a.c.a.a(e3);
            }
        }
    }
}
