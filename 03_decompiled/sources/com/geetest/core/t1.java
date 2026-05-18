package com.geetest.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class t1 extends AbstractC1259r {
    public t1(byte[] bArr, boolean z) {
        super(bArr, z);
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, this.f4365a.length);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return false;
    }

    @Override // com.geetest.core.AbstractC1259r, com.geetest.core.o0
    public o0 h() {
        return this;
    }

    @Override // com.geetest.core.AbstractC1259r, com.geetest.core.o0
    public o0 i() {
        return this;
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        byte[] bArr = this.f4365a;
        int i = bArr[0] & 255;
        int length = bArr.length;
        int i2 = length - 1;
        byte b = bArr[i2];
        byte b2 = (byte) ((255 << i) & b);
        if (b == b2) {
            m0Var.a(z, 3, bArr);
            return;
        }
        m0Var.b(z, 3);
        m0Var.c(length);
        m0Var.f4343a.write(bArr, 0, i2);
        m0Var.f4343a.write(b2);
    }
}
