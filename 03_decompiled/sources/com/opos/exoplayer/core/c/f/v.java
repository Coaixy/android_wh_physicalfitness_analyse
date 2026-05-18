package com.opos.exoplayer.core.c.f;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class v {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f7692a;
    public int b;
    private final int c;
    private boolean d;
    private boolean e;

    public v(int i, int i2) {
        this.c = i;
        byte[] bArr = new byte[i2 + 3];
        this.f7692a = bArr;
        bArr[2] = 1;
    }

    public void a() {
        this.d = false;
        this.e = false;
    }

    public boolean b() {
        return this.e;
    }

    public void a(int i) {
        com.opos.exoplayer.core.i.a.b(!this.d);
        boolean z = i == this.c;
        this.d = z;
        if (z) {
            this.b = 3;
            this.e = false;
        }
    }

    public boolean b(int i) {
        if (!this.d) {
            return false;
        }
        this.b -= i;
        this.d = false;
        this.e = true;
        return true;
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.d) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f7692a;
            int length = bArr2.length;
            int i4 = this.b + i3;
            if (length < i4) {
                this.f7692a = Arrays.copyOf(bArr2, i4 * 2);
            }
            System.arraycopy(bArr, i, this.f7692a, this.b, i3);
            this.b += i3;
        }
    }
}
