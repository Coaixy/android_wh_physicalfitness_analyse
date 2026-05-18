package com.opos.exoplayer.core.c.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class j {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f7661a;
    private final int b;
    private int c;
    private int d;

    public j(byte[] bArr) {
        this.f7661a = bArr;
        this.b = bArr.length;
    }

    private void c() {
        int i;
        int i2 = this.c;
        com.opos.exoplayer.core.i.a.b(i2 >= 0 && (i2 < (i = this.b) || (i2 == i && this.d == 0)));
    }

    public int a(int i) {
        int i2 = this.c;
        int min = Math.min(i, 8 - this.d);
        int i3 = i2 + 1;
        int i4 = ((this.f7661a[i2] & 255) >> this.d) & (255 >> (8 - min));
        while (min < i) {
            i4 |= (this.f7661a[i3] & 255) << min;
            min += 8;
            i3++;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        b(i);
        return i5;
    }

    public int b() {
        return (this.c * 8) + this.d;
    }

    public boolean a() {
        boolean z = (((this.f7661a[this.c] & 255) >> this.d) & 1) == 1;
        b(1);
        return z;
    }

    public void b(int i) {
        int i2 = i / 8;
        int i3 = this.c + i2;
        this.c = i3;
        int i4 = this.d + (i - (i2 * 8));
        this.d = i4;
        if (i4 > 7) {
            this.c = i3 + 1;
            this.d = i4 - 8;
        }
        c();
    }
}
