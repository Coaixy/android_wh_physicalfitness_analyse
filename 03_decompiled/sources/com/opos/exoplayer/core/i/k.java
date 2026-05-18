package com.opos.exoplayer.core.i;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private int f7835a;
    private long[] b;

    public k() {
        this(32);
    }

    public int a() {
        return this.f7835a;
    }

    public long[] b() {
        return Arrays.copyOf(this.b, this.f7835a);
    }

    public k(int i) {
        this.b = new long[i];
    }

    public long a(int i) {
        if (i >= 0 && i < this.f7835a) {
            return this.b[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f7835a);
    }

    public void a(long j) {
        int i = this.f7835a;
        long[] jArr = this.b;
        if (i == jArr.length) {
            this.b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.b;
        int i2 = this.f7835a;
        this.f7835a = i2 + 1;
        jArr2[i2] = j;
    }
}
