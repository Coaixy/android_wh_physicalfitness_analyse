package com.geetest.gtc4;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class z1 extends b {
    public z1(byte[] bArr) {
        super(bArr);
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int length = this.f4430a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.b, com.geetest.gtc4.w
    public final w g() {
        return this;
    }

    @Override // com.geetest.gtc4.b, com.geetest.gtc4.w
    public final w h() {
        return this;
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        byte[] bArr = this.f4430a;
        int i = bArr[0] & 255;
        int length = bArr.length;
        int i2 = length - 1;
        byte b = bArr[i2];
        byte b2 = (byte) ((255 << i) & b);
        if (b == b2) {
            uVar.a(z, 3, bArr);
            return;
        }
        uVar.a(z, 3);
        uVar.b(length);
        uVar.f4524a.write(bArr, 0, i2);
        uVar.f4524a.write(b2);
    }
}
