package com.byazt.kx;

import android.graphics.Path;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 97, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements l {
    public final com.byazt.fu.ix dm;
    public final com.byazt.fu.re eb;
    public final Path.FillType ix;
    public final com.byazt.fu.k k;
    public final com.byazt.fu.l l;
    public final com.byazt.fu.ix lg;
    public final boolean m;
    public final String mi;
    public final com.byazt.fu.re re;
    public final mi st;

    public eb(String str, mi miVar, Path.FillType fillType, com.byazt.fu.l lVar, com.byazt.fu.k kVar, com.byazt.fu.re reVar, com.byazt.fu.re reVar2, com.byazt.fu.ix ixVar, com.byazt.fu.ix ixVar2, boolean z) {
        this.st = miVar;
        this.ix = fillType;
        this.l = lVar;
        this.k = kVar;
        this.eb = reVar;
        this.re = reVar2;
        this.mi = str;
        this.dm = ixVar;
        this.lg = ixVar2;
        this.m = z;
    }

    public boolean dm() {
        return this.m;
    }

    public com.byazt.fu.k eb() {
        return this.k;
    }

    public mi ix() {
        return this.st;
    }

    public com.byazt.fu.l k() {
        return this.l;
    }

    public Path.FillType l() {
        return this.ix;
    }

    public com.byazt.fu.re mi() {
        return this.re;
    }

    public com.byazt.fu.re re() {
        return this.eb;
    }

    public String st() {
        return this.mi;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.dm(dmVar, reVar, lVar, this);
    }
}
