package com.geetest.gtc4;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c2 extends w {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4438a;

    public c2(byte[] bArr) {
        this.f4438a = bArr;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int length = this.f4438a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4438a);
    }

    public final String toString() {
        return n7.a(this.f4438a);
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 27, this.f4438a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof c2) {
            return Arrays.equals(this.f4438a, ((c2) wVar).f4438a);
        }
        return false;
    }
}
