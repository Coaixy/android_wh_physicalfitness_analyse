package com.byazt.kx;

import android.graphics.PointF;

@com.byazt.od.st(st = {0, 1, 97, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements l {
    public final com.byazt.fu.ix dm;
    public final com.byazt.fu.ix eb;
    public final st ix;
    public final com.byazt.fu.t<PointF, PointF> k;
    public final com.byazt.fu.ix l;
    public final com.byazt.fu.ix lg;
    public final boolean m;
    public final com.byazt.fu.ix mi;
    public final com.byazt.fu.ix re;
    public final String st;
    public final boolean v;

    public enum st {
        STAR(1),
        POLYGON(2);

        public final int l;

        st(int i) {
            this.l = i;
        }

        public static st st(int i) {
            for (st stVar : values()) {
                if (stVar.l == i) {
                    return stVar;
                }
            }
            return null;
        }
    }

    public m(String str, st stVar, com.byazt.fu.ix ixVar, com.byazt.fu.t<PointF, PointF> tVar, com.byazt.fu.ix ixVar2, com.byazt.fu.ix ixVar3, com.byazt.fu.ix ixVar4, com.byazt.fu.ix ixVar5, com.byazt.fu.ix ixVar6, boolean z, boolean z2) {
        this.st = str;
        this.ix = stVar;
        this.l = ixVar;
        this.k = tVar;
        this.eb = ixVar2;
        this.re = ixVar3;
        this.mi = ixVar4;
        this.dm = ixVar5;
        this.lg = ixVar6;
        this.m = z;
        this.v = z2;
    }

    public com.byazt.fu.ix dm() {
        return this.lg;
    }

    public com.byazt.fu.ix eb() {
        return this.re;
    }

    public st getType() {
        return this.ix;
    }

    public com.byazt.fu.ix ix() {
        return this.l;
    }

    public com.byazt.fu.ix k() {
        return this.eb;
    }

    public com.byazt.fu.t<PointF, PointF> l() {
        return this.k;
    }

    public boolean lg() {
        return this.m;
    }

    public boolean m() {
        return this.v;
    }

    public com.byazt.fu.ix mi() {
        return this.dm;
    }

    public com.byazt.fu.ix re() {
        return this.mi;
    }

    public String st() {
        return this.st;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.ax(dmVar, lVar, this);
    }
}
