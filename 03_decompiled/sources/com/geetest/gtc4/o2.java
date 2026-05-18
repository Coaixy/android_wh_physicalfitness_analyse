package com.geetest.gtc4;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class o2 extends w {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4493a;

    public o2(byte[] bArr) {
        this.f4493a = bArr;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int length = this.f4493a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4493a);
    }

    public final String toString() {
        return n7.a(this.f4493a);
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 20, this.f4493a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof o2) {
            return Arrays.equals(this.f4493a, ((o2) wVar).f4493a);
        }
        return false;
    }
}
