package com.xiaomi.push;

import com.google.common.base.Ascii;
import java.io.InputStream;
import java.util.Vector;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private int f12068a;

    /* renamed from: a, reason: collision with other field name */
    private final InputStream f178a;

    /* renamed from: a, reason: collision with other field name */
    private final byte[] f179a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    private b(InputStream inputStream) {
        this.f = Integer.MAX_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f179a = new byte[4096];
        this.f12068a = 0;
        this.c = 0;
        this.f178a = inputStream;
    }

    public final byte a() {
        if (this.c == this.f12068a) {
            a(true);
        }
        byte[] bArr = this.f179a;
        int i = this.c;
        this.c = i + 1;
        return bArr[i];
    }

    /* renamed from: b, reason: collision with other method in class */
    public final int m254b() {
        return d();
    }

    public final int c() {
        return d();
    }

    public final int d() {
        int i;
        byte a2 = a();
        if (a2 >= 0) {
            return a2;
        }
        int i2 = a2 & Byte.MAX_VALUE;
        byte a3 = a();
        if (a3 >= 0) {
            i = a3 << 7;
        } else {
            i2 |= (a3 & Byte.MAX_VALUE) << 7;
            byte a4 = a();
            if (a4 >= 0) {
                i = a4 << 14;
            } else {
                i2 |= (a4 & Byte.MAX_VALUE) << 14;
                byte a5 = a();
                if (a5 < 0) {
                    int i3 = i2 | ((a5 & Byte.MAX_VALUE) << 21);
                    byte a6 = a();
                    int i4 = i3 | (a6 << Ascii.FS);
                    if (a6 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (a() >= 0) {
                            return i4;
                        }
                    }
                    throw d.c();
                }
                i = a5 << Ascii.NAK;
            }
        }
        return i2 | i;
    }

    public final int e() {
        return (a() & 255) | ((a() & 255) << 8) | ((a() & 255) << 16) | ((a() & 255) << 24);
    }

    private b(byte[] bArr, int i, int i2) {
        this.f = Integer.MAX_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f179a = bArr;
        this.f12068a = i2 + i;
        this.c = i;
        this.f178a = null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final int m245a() {
        if (m256b()) {
            this.d = 0;
            return 0;
        }
        int d = d();
        this.d = d;
        if (d != 0) {
            return d;
        }
        throw d.d();
    }

    /* renamed from: b, reason: collision with other method in class */
    public final long m255b() {
        return m257c();
    }

    /* renamed from: c, reason: collision with other method in class */
    public final long m257c() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((a() & 128) == 0) {
                return j;
            }
        }
        throw d.c();
    }

    /* renamed from: d, reason: collision with other method in class */
    public final long m258d() {
        return ((a() & 255) << 8) | (a() & 255) | ((a() & 255) << 16) | ((a() & 255) << 24) | ((a() & 255) << 32) | ((a() & 255) << 40) | ((a() & 255) << 48) | ((a() & 255) << 56);
    }

    private void b() {
        int i = this.f12068a + this.b;
        this.f12068a = i;
        int i2 = this.e + i;
        int i3 = this.f;
        if (i2 <= i3) {
            this.b = 0;
            return;
        }
        int i4 = i2 - i3;
        this.b = i4;
        this.f12068a = i - i4;
    }

    public final int a(int i) {
        if (i < 0) {
            throw d.b();
        }
        int i2 = i + this.e + this.c;
        int i3 = this.f;
        if (i2 > i3) {
            throw d.a();
        }
        this.f = i2;
        b();
        return i3;
    }

    public final void c(int i) {
        if (i < 0) {
            throw d.b();
        }
        int i2 = this.e;
        int i3 = this.c;
        int i4 = i2 + i3 + i;
        int i5 = this.f;
        if (i4 > i5) {
            c((i5 - i2) - i3);
            throw d.a();
        }
        int i6 = this.f12068a;
        if (i <= i6 - i3) {
            this.c = i3 + i;
            return;
        }
        int i7 = i6 - i3;
        this.e = i2 + i6;
        this.c = 0;
        this.f12068a = 0;
        while (i7 < i) {
            InputStream inputStream = this.f178a;
            int skip = inputStream == null ? -1 : (int) inputStream.skip(i - i7);
            if (skip <= 0) {
                throw d.a();
            }
            i7 += skip;
            this.e += skip;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public final long m246a() {
        return m257c();
    }

    public final void b(int i) {
        this.f = i;
        b();
    }

    /* renamed from: a, reason: collision with other method in class */
    public final a m247a() {
        int d = d();
        int i = this.f12068a;
        int i2 = this.c;
        if (d > i - i2 || d <= 0) {
            return a.a(m253a(d));
        }
        a a2 = a.a(this.f179a, i2, d);
        this.c += d;
        return a2;
    }

    /* renamed from: b, reason: collision with other method in class */
    public final boolean m256b() {
        return this.c == this.f12068a && !a(false);
    }

    public static b a(InputStream inputStream) {
        return new b(inputStream);
    }

    public static b a(byte[] bArr, int i, int i2) {
        return new b(bArr, i, i2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final String m248a() {
        int d = d();
        int i = this.f12068a;
        int i2 = this.c;
        if (d > i - i2 || d <= 0) {
            return new String(m253a(d), "UTF-8");
        }
        String str = new String(this.f179a, i2, d, "UTF-8");
        this.c += d;
        return str;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m249a() {
        int m245a;
        do {
            m245a = m245a();
            if (m245a == 0) {
                return;
            }
        } while (m252a(m245a));
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m250a(int i) {
        if (this.d != i) {
            throw d.e();
        }
    }

    public final void a(e eVar) {
        int d = d();
        if (this.g >= this.h) {
            throw d.g();
        }
        int a2 = a(d);
        this.g++;
        eVar.a(this);
        m250a(0);
        this.g--;
        b(a2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final boolean m251a() {
        return d() != 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final boolean m252a(int i) {
        int a2 = f.a(i);
        if (a2 == 0) {
            m254b();
            return true;
        }
        if (a2 == 1) {
            m258d();
            return true;
        }
        if (a2 == 2) {
            c(d());
            return true;
        }
        if (a2 == 3) {
            m249a();
            m250a(f.a(f.b(i), 4));
            return true;
        }
        if (a2 == 4) {
            return false;
        }
        if (a2 != 5) {
            throw d.f();
        }
        e();
        return true;
    }

    private boolean a(boolean z) {
        int i = this.c;
        int i2 = this.f12068a;
        if (i < i2) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        int i3 = this.e;
        if (i3 + i2 == this.f) {
            if (z) {
                throw d.a();
            }
            return false;
        }
        this.e = i3 + i2;
        this.c = 0;
        InputStream inputStream = this.f178a;
        int read = inputStream == null ? -1 : inputStream.read(this.f179a);
        this.f12068a = read;
        if (read == 0 || read < -1) {
            throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f12068a + "\nThe InputStream implementation is buggy.");
        }
        if (read == -1) {
            this.f12068a = 0;
            if (z) {
                throw d.a();
            }
            return false;
        }
        b();
        int i4 = this.e + this.f12068a + this.b;
        if (i4 > this.i || i4 < 0) {
            throw d.h();
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final byte[] m253a(int i) {
        if (i < 0) {
            throw d.b();
        }
        int i2 = this.e;
        int i3 = this.c;
        int i4 = i2 + i3 + i;
        int i5 = this.f;
        if (i4 > i5) {
            c((i5 - i2) - i3);
            throw d.a();
        }
        int i6 = this.f12068a;
        if (i <= i6 - i3) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.f179a, i3, bArr, 0, i);
            this.c += i;
            return bArr;
        }
        if (i >= 4096) {
            this.e = i2 + i6;
            this.c = 0;
            this.f12068a = 0;
            int i7 = i6 - i3;
            int i8 = i - i7;
            Vector vector = new Vector();
            while (i8 > 0) {
                int min = Math.min(i8, 4096);
                byte[] bArr2 = new byte[min];
                int i9 = 0;
                while (i9 < min) {
                    InputStream inputStream = this.f178a;
                    int read = inputStream == null ? -1 : inputStream.read(bArr2, i9, min - i9);
                    if (read == -1) {
                        throw d.a();
                    }
                    this.e += read;
                    i9 += read;
                }
                i8 -= min;
                vector.addElement(bArr2);
            }
            byte[] bArr3 = new byte[i];
            System.arraycopy(this.f179a, i3, bArr3, 0, i7);
            for (int i10 = 0; i10 < vector.size(); i10++) {
                byte[] bArr4 = (byte[]) vector.elementAt(i10);
                System.arraycopy(bArr4, 0, bArr3, i7, bArr4.length);
                i7 += bArr4.length;
            }
            return bArr3;
        }
        byte[] bArr5 = new byte[i];
        int i11 = i6 - i3;
        System.arraycopy(this.f179a, i3, bArr5, 0, i11);
        this.c = this.f12068a;
        while (true) {
            a(true);
            int i12 = i - i11;
            int i13 = this.f12068a;
            if (i12 <= i13) {
                System.arraycopy(this.f179a, 0, bArr5, i11, i12);
                this.c = i12;
                return bArr5;
            }
            System.arraycopy(this.f179a, 0, bArr5, i11, i13);
            int i14 = this.f12068a;
            i11 += i14;
            this.c = i14;
        }
    }
}
