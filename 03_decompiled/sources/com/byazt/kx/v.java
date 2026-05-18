package com.byazt.kx;

import android.graphics.PointF;

@com.byazt.od.st(st = {0, 1, 97, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements l {
    public final boolean eb;
    public final com.byazt.fu.t<PointF, PointF> ix;
    public final com.byazt.fu.ix k;
    public final com.byazt.fu.t<PointF, PointF> l;
    public final String st;

    public v(String str, com.byazt.fu.t<PointF, PointF> tVar, com.byazt.fu.t<PointF, PointF> tVar2, com.byazt.fu.ix ixVar, boolean z) {
        this.st = str;
        this.ix = tVar;
        this.l = tVar2;
        this.k = ixVar;
        this.eb = z;
    }

    public boolean eb() {
        return this.eb;
    }

    public com.byazt.fu.ix ix() {
        return this.k;
    }

    public com.byazt.fu.t<PointF, PointF> k() {
        return this.ix;
    }

    public com.byazt.fu.t<PointF, PointF> l() {
        return this.l;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "RectangleShape{position=" + this.ix + ", size=" + this.l + '}';
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.ek(dmVar, lVar, this);
    }
}
