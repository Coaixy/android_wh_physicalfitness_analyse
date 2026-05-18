package com.byazt.kx;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 97, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy implements l {
    public final int ix;
    public final boolean k;
    public final com.byazt.fu.dm l;
    public final String st;

    public iy(String str, int i, com.byazt.fu.dm dmVar, boolean z) {
        this.st = str;
        this.ix = i;
        this.l = dmVar;
        this.k = z;
    }

    public com.byazt.fu.dm ix() {
        return this.l;
    }

    public boolean l() {
        return this.k;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "ShapePath{name=" + this.st + ", index=" + this.ix + '}';
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.f(dmVar, lVar, this);
    }
}
