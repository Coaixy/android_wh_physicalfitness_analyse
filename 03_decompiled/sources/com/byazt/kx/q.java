package com.byazt.kx;

import com.byazt.tj.jf;

@com.byazt.od.st(st = {0, 1, 97, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class q implements l {
    public final com.byazt.fu.ix eb;
    public final st ix;
    public final com.byazt.fu.ix k;
    public final com.byazt.fu.ix l;
    public final boolean re;
    public final String st;

    public enum st {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static st st(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i)));
        }
    }

    public q(String str, st stVar, com.byazt.fu.ix ixVar, com.byazt.fu.ix ixVar2, com.byazt.fu.ix ixVar3, boolean z) {
        this.st = str;
        this.ix = stVar;
        this.l = ixVar;
        this.k = ixVar2;
        this.eb = ixVar3;
        this.re = z;
    }

    public boolean eb() {
        return this.re;
    }

    public st getType() {
        return this.ix;
    }

    public com.byazt.fu.ix ix() {
        return this.k;
    }

    public com.byazt.fu.ix k() {
        return this.eb;
    }

    public com.byazt.fu.ix l() {
        return this.l;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "Trim Path: {start: " + this.l + ", end: " + this.k + ", offset: " + this.eb + com.alipay.sdk.util.f.d;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new jf(lVar, this);
    }
}
