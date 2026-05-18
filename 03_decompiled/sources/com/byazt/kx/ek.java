package com.byazt.kx;

import android.graphics.Path;

@com.byazt.od.st(st = {0, 1, 97, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek implements l {
    public final com.byazt.fu.k eb;
    public final Path.FillType ix;
    public final com.byazt.fu.st k;
    public final String l;
    public final boolean re;
    public final boolean st;

    public ek(String str, boolean z, Path.FillType fillType, com.byazt.fu.st stVar, com.byazt.fu.k kVar, boolean z2) {
        this.l = str;
        this.st = z;
        this.ix = fillType;
        this.k = stVar;
        this.eb = kVar;
        this.re = z2;
    }

    public boolean eb() {
        return this.re;
    }

    public com.byazt.fu.st ix() {
        return this.k;
    }

    public Path.FillType k() {
        return this.ix;
    }

    public com.byazt.fu.k l() {
        return this.eb;
    }

    public String st() {
        return this.l;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.st + '}';
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.mi(dmVar, lVar, this);
    }
}
