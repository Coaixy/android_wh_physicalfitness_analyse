package com.geetest.gtc4;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class k extends w {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4477a;

    public k(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.f4477a = bArr;
        if (!a(0) || !a(1) || !a(2) || !a(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }

    public final boolean a(int i) {
        byte b;
        byte[] bArr = this.f4477a;
        return bArr.length > i && (b = bArr[i]) >= 48 && b <= 57;
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public w g() {
        return new d2(this.f4477a);
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4477a);
    }

    @Override // com.geetest.gtc4.w
    public int a(boolean z) {
        int length = this.f4477a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public void a(u uVar, boolean z) {
        uVar.a(z, 24, this.f4477a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof k) {
            return Arrays.equals(this.f4477a, ((k) wVar).f4477a);
        }
        return false;
    }
}
