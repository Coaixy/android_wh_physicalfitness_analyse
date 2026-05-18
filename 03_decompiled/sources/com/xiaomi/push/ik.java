package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ik extends il {

    /* renamed from: a, reason: collision with root package name */
    private int f12286a;

    /* renamed from: a, reason: collision with other field name */
    private byte[] f878a;
    private int b;

    @Override // com.xiaomi.push.il
    public final int a(byte[] bArr, int i, int i2) {
        int b = b();
        if (i2 > b) {
            i2 = b;
        }
        if (i2 > 0) {
            System.arraycopy(this.f878a, this.f12286a, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.il
    public final int a_() {
        return this.f12286a;
    }

    @Override // com.xiaomi.push.il
    public final int b() {
        return this.b - this.f12286a;
    }

    @Override // com.xiaomi.push.il
    public final void a(int i) {
        this.f12286a += i;
    }

    public final void b(byte[] bArr, int i, int i2) {
        this.f878a = bArr;
        this.f12286a = i;
        this.b = i + i2;
    }

    public final void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.il
    /* renamed from: a */
    public final void mo703a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.il
    public final byte[] a() {
        return this.f878a;
    }
}
