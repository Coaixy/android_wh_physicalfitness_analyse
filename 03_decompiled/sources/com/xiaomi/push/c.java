package com.xiaomi.push;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final int f12097a;

    /* renamed from: a, reason: collision with other field name */
    private final OutputStream f215a;

    /* renamed from: a, reason: collision with other field name */
    private final byte[] f216a;
    private int b;

    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private c(OutputStream outputStream, byte[] bArr) {
        this.f215a = outputStream;
        this.f216a = bArr;
        this.b = 0;
        this.f12097a = bArr.length;
    }

    public static int b(int i) {
        return d(i);
    }

    public static int c(int i) {
        return d(f.a(i, 0));
    }

    public static int d(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public final int a() {
        if (this.f215a == null) {
            return this.f12097a - this.b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    private c(byte[] bArr, int i, int i2) {
        this.f215a = null;
        this.f216a = bArr;
        this.b = i;
        this.f12097a = i + i2;
    }

    public static int a(int i) {
        if (i >= 0) {
            return d(i);
        }
        return 10;
    }

    public static int b(int i, int i2) {
        return c(i) + b(i2);
    }

    public static int c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* renamed from: d, reason: collision with other method in class */
    public final void m299d(int i) {
        while ((i & (-128)) != 0) {
            m297c((i & 127) | 128);
            i >>>= 7;
        }
        m297c(i);
    }

    public static int a(int i, int i2) {
        return c(i) + a(i2);
    }

    public static int b(int i, long j) {
        return c(i) + b(j);
    }

    private void c() {
        OutputStream outputStream = this.f215a;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f216a, 0, this.b);
        this.b = 0;
    }

    public static int a(int i, long j) {
        return c(i) + a(j);
    }

    public static int b(long j) {
        return c(j);
    }

    /* renamed from: c, reason: collision with other method in class */
    public final void m297c(int i) {
        a((byte) i);
    }

    public static int a(int i, com.xiaomi.push.a aVar) {
        return c(i) + a(aVar);
    }

    public final void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void c(int i, int i2) {
        m299d(f.a(i, i2));
    }

    public static int a(int i, e eVar) {
        return c(i) + a(eVar);
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m293b(int i) {
        m299d(i);
    }

    /* renamed from: c, reason: collision with other method in class */
    public final void m298c(long j) {
        while (((-128) & j) != 0) {
            m297c((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m297c((int) j);
    }

    public static int a(int i, String str) {
        return c(i) + a(str);
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m294b(int i, int i2) {
        c(i, 0);
        m293b(i2);
    }

    public static int a(int i, boolean z) {
        return c(i) + a(z);
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m295b(int i, long j) {
        c(i, 0);
        m296b(j);
    }

    public static int a(long j) {
        return c(j);
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m296b(long j) {
        m298c(j);
    }

    public static int a(com.xiaomi.push.a aVar) {
        return d(aVar.a()) + aVar.a();
    }

    public static int a(e eVar) {
        int b = eVar.b();
        return d(b) + b;
    }

    public static int a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int a(boolean z) {
        return 1;
    }

    public static c a(OutputStream outputStream) {
        return a(outputStream, 4096);
    }

    public static c a(OutputStream outputStream, int i) {
        return new c(outputStream, new byte[i]);
    }

    public static c a(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m279a() {
        if (this.f215a != null) {
            c();
        }
    }

    public final void a(byte b) {
        if (this.b == this.f12097a) {
            c();
        }
        byte[] bArr = this.f216a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m280a(int i) {
        if (i >= 0) {
            m299d(i);
        } else {
            m298c(i);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m281a(int i, int i2) {
        c(i, 0);
        m280a(i2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m282a(int i, long j) {
        c(i, 0);
        m287a(j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m283a(int i, com.xiaomi.push.a aVar) {
        c(i, 2);
        m288a(aVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m284a(int i, e eVar) {
        c(i, 2);
        m289a(eVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m285a(int i, String str) {
        c(i, 2);
        m290a(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m286a(int i, boolean z) {
        c(i, 0);
        m291a(z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m287a(long j) {
        m298c(j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m288a(com.xiaomi.push.a aVar) {
        byte[] m210a = aVar.m210a();
        m299d(m210a.length);
        a(m210a);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m289a(e eVar) {
        m299d(eVar.a());
        eVar.a(this);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m290a(String str) {
        byte[] bytes = str.getBytes("UTF-8");
        m299d(bytes.length);
        a(bytes);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m291a(boolean z) {
        m297c(z ? 1 : 0);
    }

    public final void a(byte[] bArr) {
        m292a(bArr, 0, bArr.length);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final void m292a(byte[] bArr, int i, int i2) {
        int i3 = this.f12097a;
        int i4 = this.b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f216a, i4, i2);
            this.b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f216a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.b = this.f12097a;
        c();
        if (i7 > this.f12097a) {
            this.f215a.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.f216a, 0, i7);
            this.b = i7;
        }
    }
}
