package com.byazt.kx;

import java.util.Arrays;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 97, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements l {
    public final List<l> ix;
    public final boolean l;
    public final String st;

    public e(String str, List<l> list, boolean z) {
        this.st = str;
        this.ix = list;
        this.l = z;
    }

    public List<l> ix() {
        return this.ix;
    }

    public boolean l() {
        return this.l;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.st + "' Shapes: " + Arrays.toString(this.ix.toArray()) + '}';
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.k(dmVar, lVar, this, reVar);
    }
}
