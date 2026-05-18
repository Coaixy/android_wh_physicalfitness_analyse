package com.byazt.pl;

import android.text.TextUtils;
import com.byazt.pl.ix;
import com.byazt.ty.t;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 265, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public ix ix;
    public st k;
    public com.byazt.ft.dm l;
    public com.byazt.ft.ix st;

    @com.byazt.od.st(st = {0, 1, 265, 163})
    public static class st {
        public float ix;
        public float l;
        public float st;
    }

    public eb(double d, int i, double d2, String str, t tVar) {
        this.ix = new ix(d, i, d2, str, tVar);
    }

    public void st(st stVar) {
        this.k = stVar;
    }

    public void st() {
        this.ix.st();
    }

    public void st(com.byazt.ft.dm dmVar, float f, float f2) {
        if (dmVar != null) {
            this.l = dmVar;
        }
        com.byazt.ft.dm dmVar2 = this.l;
        float dm = dmVar2.dm();
        float lg = dmVar2.lg();
        float f3 = TextUtils.equals(dmVar2.m().eb().gi(), "fixed") ? lg : 65536.0f;
        this.ix.st();
        this.ix.l(dmVar2, dm, f3);
        ix.l st2 = this.ix.st(dmVar2);
        com.byazt.ft.ix ixVar = new com.byazt.ft.ix();
        ixVar.st = f;
        ixVar.ix = f2;
        if (st2 != null) {
            dm = st2.st;
        }
        ixVar.l = dm;
        if (st2 != null) {
            lg = st2.ix;
        }
        ixVar.k = lg;
        ixVar.eb = "root";
        ixVar.lg = 1280.0f;
        ixVar.re = dmVar2;
        dmVar2.l(f);
        ixVar.re.k(ixVar.ix);
        ixVar.re.eb(ixVar.l);
        ixVar.re.re(ixVar.k);
        com.byazt.ft.ix st3 = st(ixVar, 0.0f);
        this.st = st3;
        st(st3);
    }

    public void st(com.byazt.ft.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        ixVar.re.m().getType();
        List<List<com.byazt.ft.ix>> list = ixVar.mi;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.byazt.ft.ix> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.byazt.ft.ix> it = list2.iterator();
                while (it.hasNext()) {
                    st(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.ft.ix st(com.byazt.ft.ix r37, float r38) {
        /*
            Method dump skipped, instructions count: 1013
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pl.eb.st(com.byazt.ft.ix, float):com.byazt.ft.ix");
    }

    private com.byazt.ft.lg st(com.byazt.ft.re reVar, ix.l lVar, ix.l lVar2) {
        float wg = reVar.wg();
        float uj = reVar.uj();
        float vu = reVar.vu();
        float gh = reVar.gh();
        boolean au = reVar.au();
        boolean ds = reVar.ds();
        boolean d = reVar.d();
        boolean o = reVar.o();
        if (!au) {
            if (ds) {
                float f = this.k.st;
                wg = ((f != 0.0f ? Math.min(f, lVar.st) : lVar.st) - vu) - lVar2.st;
            } else {
                wg = 0.0f;
            }
        }
        if (!d) {
            if (o) {
                float f2 = this.k.ix;
                if (f2 == 0.0f) {
                    f2 = lVar.ix;
                }
                uj = (f2 - gh) - lVar2.ix;
            } else {
                uj = 0.0f;
            }
        }
        return new com.byazt.ft.lg(wg, uj);
    }

    private com.byazt.ft.lg st(com.byazt.ft.ix ixVar, com.byazt.ft.re reVar, float f, float f2) {
        float f3;
        float f4;
        float f5 = ixVar.st;
        float f6 = ixVar.ix;
        float wg = reVar.wg();
        float uj = reVar.uj();
        float vu = reVar.vu();
        float gh = reVar.gh();
        boolean au = reVar.au();
        boolean ds = reVar.ds();
        boolean d = reVar.d();
        boolean o = reVar.o();
        String px = reVar.px();
        float f7 = ixVar.l;
        float f8 = ixVar.k;
        if (TextUtils.equals(px, "0")) {
            if (au) {
                f5 = ixVar.st + wg;
            } else if (ds) {
                f5 = ((ixVar.st + f7) - vu) - f;
            }
            if (d) {
                f4 = ixVar.ix;
                f6 = f4 + uj;
            } else if (o) {
                f3 = ixVar.ix;
                f6 = ((f3 + f8) - gh) - f2;
            }
        } else if (TextUtils.equals(px, "1")) {
            f5 = ixVar.st + ((f7 - f) / 2.0f);
            if (d) {
                f4 = ixVar.ix;
                f6 = f4 + uj;
            } else if (o) {
                f3 = ixVar.ix;
                f6 = ((f3 + f8) - gh) - f2;
            }
        } else if (TextUtils.equals(px, "2")) {
            f6 = ixVar.ix + ((f8 - f2) / 2.0f);
            if (au) {
                f5 = ixVar.st + wg;
            } else if (ds) {
                f5 = ((ixVar.st + f7) - vu) - f;
            }
        } else if (TextUtils.equals(px, "3")) {
            f5 = ixVar.st + ((f7 - f) / 2.0f);
            f6 = ixVar.ix + ((f8 - f2) / 2.0f);
        }
        return new com.byazt.ft.lg(f5, f6);
    }
}
