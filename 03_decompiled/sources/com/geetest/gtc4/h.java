package com.geetest.gtc4;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class h extends w {
    public static final h[] b = new h[12];

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4462a;

    public h(byte[] bArr, boolean z) {
        if (n.a(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        int i = 0;
        if ((bArr[0] & 128) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f4462a = z ? o0.a(bArr) : bArr;
        int length = bArr.length - 1;
        while (i < length) {
            byte b2 = bArr[i];
            i++;
            if (b2 != (bArr[i] >> 7)) {
                return;
            }
        }
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int length = this.f4462a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4462a);
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 10, this.f4462a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof h) {
            return Arrays.equals(this.f4462a, ((h) wVar).f4462a);
        }
        return false;
    }

    public static h a(byte[] bArr, boolean z) {
        if (bArr.length > 1) {
            return new h(bArr, z);
        }
        if (bArr.length != 0) {
            int i = bArr[0] & 255;
            h[] hVarArr = b;
            if (i >= 12) {
                return new h(bArr, z);
            }
            h hVar = hVarArr[i];
            if (hVar != null) {
                return hVar;
            }
            h hVar2 = new h(bArr, z);
            hVarArr[i] = hVar2;
            return hVar2;
        }
        throw new IllegalArgumentException("ENUMERATED has zero length");
    }
}
