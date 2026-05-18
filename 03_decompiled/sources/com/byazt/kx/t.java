package com.byazt.kx;

@com.byazt.od.st(st = {0, 1, 97, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t implements l {
    public final com.byazt.fu.t<Float, Float> ix;
    public final String st;

    public t(String str, com.byazt.fu.t<Float, Float> tVar) {
        this.st = str;
        this.ix = tVar;
    }

    public com.byazt.fu.t<Float, Float> ix() {
        return this.ix;
    }

    public String st() {
        return this.st;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.iy(dmVar, lVar, this);
    }
}
