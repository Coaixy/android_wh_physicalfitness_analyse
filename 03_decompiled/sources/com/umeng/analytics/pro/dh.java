package com.umeng.analytics.pro;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class dh extends di {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f11270a;
    private int b;
    private int c;

    public dh() {
    }

    @Override // com.umeng.analytics.pro.di
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.di
    public void b() throws dj {
    }

    @Override // com.umeng.analytics.pro.di
    public void c() {
    }

    public void e() {
        this.f11270a = null;
    }

    @Override // com.umeng.analytics.pro.di
    public byte[] f() {
        return this.f11270a;
    }

    @Override // com.umeng.analytics.pro.di
    public int g() {
        return this.b;
    }

    @Override // com.umeng.analytics.pro.di
    public int h() {
        return this.c - this.b;
    }

    public dh(byte[] bArr) {
        a(bArr);
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.di
    public void b(byte[] bArr, int i, int i2) throws dj {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    public void c(byte[] bArr, int i, int i2) {
        this.f11270a = bArr;
        this.b = i;
        this.c = i + i2;
    }

    @Override // com.umeng.analytics.pro.di
    public int a(byte[] bArr, int i, int i2) throws dj {
        int h = h();
        if (i2 > h) {
            i2 = h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f11270a, this.b, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    public dh(byte[] bArr, int i, int i2) {
        c(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.di
    public void a(int i) {
        this.b += i;
    }
}
