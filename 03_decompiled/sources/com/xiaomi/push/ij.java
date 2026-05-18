package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ij extends il {

    /* renamed from: a, reason: collision with root package name */
    private int f12285a;

    /* renamed from: a, reason: collision with other field name */
    private ht f877a;

    public ij(int i) {
        this.f877a = new ht(i);
    }

    public int a() {
        return this.f877a.size();
    }

    @Override // com.xiaomi.push.il
    public int a(byte[] bArr, int i, int i2) {
        byte[] m681a = this.f877a.m681a();
        if (i2 > this.f877a.a() - this.f12285a) {
            i2 = this.f877a.a() - this.f12285a;
        }
        if (i2 > 0) {
            System.arraycopy(m681a, this.f12285a, bArr, i, i2);
            this.f12285a += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.il
    /* renamed from: a */
    public void mo703a(byte[] bArr, int i, int i2) {
        this.f877a.write(bArr, i, i2);
    }
}
