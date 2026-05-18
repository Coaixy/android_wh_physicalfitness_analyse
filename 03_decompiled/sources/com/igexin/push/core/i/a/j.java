package com.igexin.push.core.i.a;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    static final int f6216a = 2;
    static final int b = 10;
    private static final String e = "GifHeaderParser";
    private static final int f = 255;
    private static final int g = 44;
    private static final int h = 33;
    private static final int i = 59;
    private static final int j = 249;
    private static final int k = 255;
    private static final int l = 254;
    private static final int m = 1;
    private static final int n = 28;
    private static final int o = 2;
    private static final int p = 1;
    private static final int q = 128;
    private static final int r = 64;
    private static final int s = 7;
    private static final int t = 128;
    private static final int u = 7;
    private static final int v = 256;
    ByteBuffer c;
    i d;
    private final byte[] w = new byte[256];
    private int x = 0;

    private void c() {
        this.c = null;
        Arrays.fill(this.w, (byte) 0);
        this.d = new i();
        this.x = 0;
    }

    private boolean d() {
        i();
        if (!p()) {
            a(2);
        }
        return this.d.e > 1;
    }

    private void e() {
        a(Integer.MAX_VALUE);
    }

    private void f() {
        n();
        int n2 = n();
        g gVar = this.d.f;
        int i2 = (n2 & 28) >> 2;
        gVar.k = i2;
        if (i2 == 0) {
            gVar.k = 1;
        }
        gVar.j = (n2 & 1) != 0;
        short s2 = this.c.getShort();
        if (s2 < 2) {
            s2 = 10;
        }
        g gVar2 = this.d.f;
        gVar2.m = s2 * 10;
        gVar2.l = n();
        n();
    }

    private void g() {
        this.d.f.e = this.c.getShort();
        this.d.f.f = this.c.getShort();
        this.d.f.g = this.c.getShort();
        this.d.f.h = this.c.getShort();
        int n2 = n();
        boolean z = (n2 & 128) != 0;
        int pow = (int) Math.pow(2.0d, (n2 & 7) + 1);
        g gVar = this.d.f;
        gVar.i = (n2 & 64) != 0;
        if (z) {
            gVar.o = b(pow);
        } else {
            gVar.o = null;
        }
        this.d.f.n = this.c.position();
        k();
        if (p()) {
            return;
        }
        i iVar = this.d;
        iVar.e++;
        iVar.g.add(iVar.f);
    }

    private void h() {
        do {
            m();
            byte[] bArr = this.w;
            if (bArr[0] == 1) {
                this.d.o = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.x <= 0) {
                return;
            }
        } while (!p());
    }

    private void i() {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 6; i2++) {
            sb.append((char) n());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.d.d = 1;
            return;
        }
        j();
        if (!this.d.j || p()) {
            return;
        }
        i iVar = this.d;
        iVar.c = b(iVar.k);
        i iVar2 = this.d;
        iVar2.n = iVar2.c[iVar2.l];
    }

    private void j() {
        this.d.h = this.c.getShort();
        this.d.i = this.c.getShort();
        int n2 = n();
        i iVar = this.d;
        iVar.j = (n2 & 128) != 0;
        iVar.k = (int) Math.pow(2.0d, (n2 & 7) + 1);
        this.d.l = n();
        this.d.m = n();
    }

    private void k() {
        n();
        l();
    }

    private void l() {
        int n2;
        do {
            n2 = n();
            this.c.position(Math.min(this.c.position() + n2, this.c.limit()));
        } while (n2 > 0);
    }

    private void m() {
        int n2 = n();
        this.x = n2;
        if (n2 <= 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                i3 = this.x;
                if (i2 >= i3) {
                    return;
                }
                i3 -= i2;
                this.c.get(this.w, i2, i3);
                i2 += i3;
            } catch (Exception e2) {
                com.igexin.c.a.c.a.b(e, "Error Reading Block n: " + i2 + " count: " + i3 + " blockSize: " + this.x + e2.getMessage());
                this.d.d = 1;
                return;
            }
        }
    }

    private int n() {
        try {
            return this.c.get() & 255;
        } catch (Exception unused) {
            this.d.d = 1;
            return 0;
        }
    }

    private int o() {
        return this.c.getShort();
    }

    private boolean p() {
        return this.d.d != 0;
    }

    public final j a(ByteBuffer byteBuffer) {
        c();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.c = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.c.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public final i b() {
        if (this.c == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (p()) {
            return this.d;
        }
        i();
        if (!p()) {
            e();
            i iVar = this.d;
            if (iVar.e < 0) {
                iVar.d = 1;
            }
        }
        return this.d;
    }

    private j a(byte[] bArr) {
        if (bArr != null) {
            a(ByteBuffer.wrap(bArr));
        } else {
            this.c = null;
            this.d.d = 2;
        }
        return this;
    }

    private int[] b(int i2) {
        byte[] bArr = new byte[i2 * 3];
        int[] iArr = null;
        try {
            this.c.get(bArr);
            iArr = new int[256];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = bArr[i4] & 255;
                int i6 = i4 + 2;
                int i7 = bArr[i4 + 1] & 255;
                i4 += 3;
                int i8 = i3 + 1;
                iArr[i3] = (i7 << 8) | (i5 << 16) | (-16777216) | (bArr[i6] & 255);
                i3 = i8;
            }
        } catch (BufferUnderflowException e2) {
            com.igexin.c.a.c.a.b(e, "Format Error Reading Color Table " + e2.getMessage());
            this.d.d = 1;
        }
        return iArr;
    }

    public final void a() {
        this.c = null;
        this.d = null;
    }

    private void a(int i2) {
        boolean z = false;
        while (!z && !p() && this.d.e <= i2) {
            int n2 = n();
            if (n2 == 33) {
                int n3 = n();
                if (n3 != 1) {
                    if (n3 == 249) {
                        this.d.f = new g();
                        f();
                    } else if (n3 != 254 && n3 == 255) {
                        m();
                        StringBuilder sb = new StringBuilder();
                        for (int i3 = 0; i3 < 11; i3++) {
                            sb.append((char) this.w[i3]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            h();
                        }
                    }
                }
                l();
            } else if (n2 == 44) {
                i iVar = this.d;
                if (iVar.f == null) {
                    iVar.f = new g();
                }
                g();
            } else if (n2 != 59) {
                this.d.d = 1;
            } else {
                z = true;
            }
        }
    }
}
