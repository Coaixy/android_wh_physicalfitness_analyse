package com.geetest.gtc4;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e0 extends w {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4446a;

    public e0(byte[] bArr) {
        byte b;
        byte b2;
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f4446a = bArr;
        if (bArr.length <= 0 || (b = bArr[0]) < 48 || b > 57 || bArr.length <= 1 || (b2 = bArr[1]) < 48 || b2 > 57) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int length = this.f4446a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4446a);
    }

    public final String toString() {
        return n7.a(this.f4446a);
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 23, this.f4446a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof e0) {
            return Arrays.equals(this.f4446a, ((e0) wVar).f4446a);
        }
        return false;
    }
}
