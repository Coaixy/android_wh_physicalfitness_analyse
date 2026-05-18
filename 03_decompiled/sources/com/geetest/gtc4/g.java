package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class g {
    public static final f[] d = new f[0];

    /* renamed from: a, reason: collision with root package name */
    public f[] f4458a;
    public int b;
    public boolean c;

    public g(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f4458a = i == 0 ? d : new f[i];
        this.b = 0;
        this.c = false;
    }

    public final void a(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        f[] fVarArr = this.f4458a;
        int length = fVarArr.length;
        int i = this.b + 1;
        if (this.c | (i > length)) {
            f[] fVarArr2 = new f[Math.max(fVarArr.length, (i >> 1) + i)];
            System.arraycopy(this.f4458a, 0, fVarArr2, 0, this.b);
            this.f4458a = fVarArr2;
            this.c = false;
        }
        this.f4458a[this.b] = fVar;
        this.b = i;
    }

    public final f a(int i) {
        if (i < this.b) {
            return this.f4458a[i];
        }
        throw new ArrayIndexOutOfBoundsException(i + " >= " + this.b);
    }
}
