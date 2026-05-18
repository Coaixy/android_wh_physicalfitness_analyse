package com.opos.exoplayer.core.c;

import com.opos.exoplayer.core.i.y;
import java.io.EOFException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements f {
    private final com.opos.exoplayer.core.h.g b;
    private final long c;
    private long d;
    private int f;
    private int g;
    private byte[] e = new byte[65536];

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f7612a = new byte[4096];

    public b(com.opos.exoplayer.core.h.g gVar, long j, long j2) {
        this.b = gVar;
        this.d = j;
        this.c = j2;
    }

    private int d(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, min);
        f(min);
        return min;
    }

    private int e(int i) {
        int min = Math.min(this.g, i);
        f(min);
        return min;
    }

    private void f(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    private void g(int i) {
        if (i != -1) {
            this.d += i;
        }
    }

    @Override // com.opos.exoplayer.core.c.f
    public int a(int i) {
        int e = e(i);
        if (e == 0) {
            byte[] bArr = this.f7612a;
            e = a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        g(e);
        return e;
    }

    @Override // com.opos.exoplayer.core.c.f
    public long b() {
        return this.d + this.f;
    }

    @Override // com.opos.exoplayer.core.c.f
    public long c() {
        return this.d;
    }

    @Override // com.opos.exoplayer.core.c.f
    public int a(byte[] bArr, int i, int i2) {
        int d = d(bArr, i, i2);
        if (d == 0) {
            d = a(bArr, i, i2, 0, true);
        }
        g(d);
        return d;
    }

    @Override // com.opos.exoplayer.core.c.f
    public void b(int i) {
        a(i, false);
    }

    @Override // com.opos.exoplayer.core.c.f
    public void c(int i) {
        b(i, false);
    }

    @Override // com.opos.exoplayer.core.c.f
    public long d() {
        return this.c;
    }

    private int a(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int a2 = this.b.a(bArr, i + i3, i2 - i3);
        if (a2 != -1) {
            return i3 + a2;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    private void d(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, y.a(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    @Override // com.opos.exoplayer.core.c.f
    public void b(byte[] bArr, int i, int i2) {
        a(bArr, i, i2, false);
    }

    @Override // com.opos.exoplayer.core.c.f
    public void c(byte[] bArr, int i, int i2) {
        b(bArr, i, i2, false);
    }

    @Override // com.opos.exoplayer.core.c.f
    public void a() {
        this.f = 0;
    }

    public boolean b(int i, boolean z) {
        d(i);
        int min = Math.min(this.g - this.f, i);
        while (min < i) {
            min = a(this.e, this.f, i, min, z);
            if (min == -1) {
                return false;
            }
        }
        int i2 = this.f + i;
        this.f = i2;
        this.g = Math.max(this.g, i2);
        return true;
    }

    public boolean a(int i, boolean z) {
        int e = e(i);
        while (e < i && e != -1) {
            e = a(this.f7612a, -e, Math.min(i, this.f7612a.length + e), e, z);
        }
        g(e);
        return e != -1;
    }

    @Override // com.opos.exoplayer.core.c.f
    public boolean b(byte[] bArr, int i, int i2, boolean z) {
        if (!b(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // com.opos.exoplayer.core.c.f
    public boolean a(byte[] bArr, int i, int i2, boolean z) {
        int d = d(bArr, i, i2);
        while (d < i2 && d != -1) {
            d = a(bArr, i, i2, d, z);
        }
        g(d);
        return d != -1;
    }
}
