package com.byazt.kx;

import android.graphics.PointF;

@com.byazt.od.st(st = {0, 1, 97, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements l {
    public final boolean eb;
    public final com.byazt.fu.t<PointF, PointF> ix;
    public final boolean k;
    public final com.byazt.fu.re l;
    public final String st;

    public ix(String str, com.byazt.fu.t<PointF, PointF> tVar, com.byazt.fu.re reVar, boolean z, boolean z2) {
        this.st = str;
        this.ix = tVar;
        this.l = reVar;
        this.k = z;
        this.eb = z2;
    }

    public boolean eb() {
        return this.eb;
    }

    public com.byazt.fu.t<PointF, PointF> ix() {
        return this.ix;
    }

    public boolean k() {
        return this.k;
    }

    public com.byazt.fu.re l() {
        return this.l;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.re(dmVar, lVar, this);
    }

    public String st() {
        return this.st;
    }
}
