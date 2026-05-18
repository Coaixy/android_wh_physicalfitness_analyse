package com.byazt.qo;

import com.byazt.uj.ek;
import com.byazt.uj.v;

@com.byazt.od.st(st = {0, 1, 76, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public com.byazt.ym.k ix;
    public com.byazt.ym.mi st;

    public k(com.byazt.ym.mi miVar) {
        this.st = miVar;
    }

    public void ix(Object obj) {
        com.byazt.ym.mi miVar = this.st;
        if (miVar != null && (obj instanceof ek)) {
            miVar.st();
            this.st.ix((ek) obj);
        }
        com.byazt.ym.k kVar = this.ix;
        if (kVar == null || !(obj instanceof v)) {
            return;
        }
        kVar.st();
        this.ix.ix((v) obj);
    }

    public void st(int i, String str) {
        com.byazt.ym.mi miVar = this.st;
        if (miVar != null) {
            miVar.st(i, str);
        }
        com.byazt.ym.k kVar = this.ix;
        if (kVar != null) {
            kVar.st(i, str);
        }
    }

    public k(com.byazt.ym.k kVar) {
        this.ix = kVar;
    }

    public void st(Object obj) {
        com.byazt.ym.mi miVar = this.st;
        if (miVar != null && (obj instanceof ek)) {
            miVar.st((ek) obj);
        }
        com.byazt.ym.k kVar = this.ix;
        if (kVar == null || !(obj instanceof v)) {
            return;
        }
        kVar.st((v) obj);
    }

    public long st() {
        Object obj = this.st;
        if (obj != null) {
            return obj instanceof com.byazt.gn.ix ? ((com.byazt.gn.ix) obj).ix() : System.currentTimeMillis();
        }
        Object obj2 = this.ix;
        if (obj2 != null) {
            return obj2 instanceof com.byazt.gn.ix ? ((com.byazt.gn.ix) obj2).ix() : System.currentTimeMillis();
        }
        return 0L;
    }
}
