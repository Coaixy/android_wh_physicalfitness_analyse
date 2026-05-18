package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nd extends py {
    private static int g = 10000000;

    /* renamed from: a, reason: collision with root package name */
    protected int f3008a;
    protected long b;
    private boolean d;
    private boolean e;
    private int f;
    private long h;

    public nd(boolean z, py pyVar, long j, int i) {
        super(pyVar);
        this.e = false;
        this.d = z;
        this.f3008a = 600000;
        this.h = j;
        this.f = i;
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final int a() {
        return 320000;
    }

    public final long b() {
        return this.h;
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final boolean c() {
        if (this.e && this.h <= this.f) {
            return true;
        }
        if (!this.d || this.h >= this.f) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.b < this.f3008a) {
            return false;
        }
        this.b = currentTimeMillis;
        return true;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final void a(int i) {
        if (i <= 0) {
            return;
        }
        this.h += i;
    }
}
