package com.geetest.captcha;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final int f4262a;
    public final int b;

    public w(int i, int i2) {
        this.f4262a = i;
        this.b = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f4262a == wVar.f4262a && this.b == wVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f4262a) * 31);
    }

    @NotNull
    public final String toString() {
        return "ScreenMetrics(width=" + this.f4262a + ", height=" + this.b + ')';
    }
}
