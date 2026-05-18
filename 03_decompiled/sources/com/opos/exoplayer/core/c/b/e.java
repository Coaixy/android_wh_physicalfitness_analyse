package com.opos.exoplayer.core.c.b;

import com.opos.exoplayer.core.i.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    private final p f7619a = new p(8);
    private int b;

    private long b(com.opos.exoplayer.core.c.f fVar) {
        int i = 0;
        fVar.c(this.f7619a.f7840a, 0, 1);
        int i2 = this.f7619a.f7840a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        fVar.c(this.f7619a.f7840a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f7619a.f7840a[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public boolean a(com.opos.exoplayer.core.c.f fVar) {
        long d = fVar.d();
        long j = 1024;
        if (d != -1 && d <= 1024) {
            j = d;
        }
        int i = (int) j;
        fVar.c(this.f7619a.f7840a, 0, 4);
        long m = this.f7619a.m();
        this.b = 4;
        while (m != 440786851) {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == i) {
                return false;
            }
            fVar.c(this.f7619a.f7840a, 0, 1);
            m = ((m << 8) & (-256)) | (this.f7619a.f7840a[0] & 255);
        }
        long b = b(fVar);
        long j2 = this.b;
        if (b == Long.MIN_VALUE) {
            return false;
        }
        if (d != -1 && j2 + b >= d) {
            return false;
        }
        while (true) {
            long j3 = this.b;
            long j4 = j2 + b;
            if (j3 >= j4) {
                return j3 == j4;
            }
            if (b(fVar) == Long.MIN_VALUE) {
                return false;
            }
            long b2 = b(fVar);
            if (b2 < 0 || b2 > 2147483647L) {
                break;
            }
            if (b2 != 0) {
                fVar.c((int) b2);
                this.b = (int) (this.b + b2);
            }
        }
        return false;
    }
}
