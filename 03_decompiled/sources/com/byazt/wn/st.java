package com.byazt.wn;

import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.zw;
import com.byazt.ty.t;

@com.byazt.od.st(st = {0, 1, 1338, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements ix {
    private static int eb(zw zwVar) {
        int v;
        if (zwVar == null) {
            return -1;
        }
        com.byazt.cy.ix tf = zwVar.tf();
        int g = tf != null ? tf.g() : -1;
        return ((g <= 0 || g >= 10) && (v = uh.v(zwVar)) > 0 && v < 10) ? v : g;
    }

    public static boolean ix(zw zwVar) {
        return zwVar != null && a.l(zwVar) == 2 && l(zwVar);
    }

    private int k(zw zwVar) {
        if (zwVar == null) {
            return -1;
        }
        return zwVar.lx();
    }

    public static boolean l(zw zwVar) {
        return eb(zwVar) == 5;
    }

    @Override // com.byazt.wn.ix
    public String st(zw zwVar) {
        int eb = eb(zwVar);
        int k = k(zwVar);
        if (eb <= 0 || eb > 9 || k == -1) {
            return null;
        }
        return st(zwVar, eb, k);
    }

    public abstract String st(zw zwVar, int i, int i2);

    public static ix st(zw zwVar, t tVar) {
        if (zwVar == null || eb(zwVar) != 5) {
            return null;
        }
        if ((tVar instanceof com.byazt.qw.ix) && ((com.byazt.qw.ix) tVar).ut()) {
            return new com.byazt.vh.st();
        }
        return new com.byazt.sd.st();
    }
}
