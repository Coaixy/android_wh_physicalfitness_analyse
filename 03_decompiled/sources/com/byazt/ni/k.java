package com.byazt.ni;

import com.byazt.kx.e;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1383, 44})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public final String eb;
    public final char ix;
    public final double k;
    public final double l;
    public final String re;
    public final List<e> st;

    public k(List<e> list, char c, double d, double d2, String str, String str2) {
        this.st = list;
        this.ix = c;
        this.l = d;
        this.k = d2;
        this.eb = str;
        this.re = str2;
    }

    public static int st(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public int hashCode() {
        return st(this.ix, this.re, this.eb);
    }

    public double ix() {
        return this.k;
    }

    public List<e> st() {
        return this.st;
    }
}
