package com.geetest.gtc4;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f4497a;
    public final byte[] b;

    public p(byte[] bArr) {
        this.f4497a = o0.b(bArr);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return Arrays.equals(this.b, ((p) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4497a;
    }
}
