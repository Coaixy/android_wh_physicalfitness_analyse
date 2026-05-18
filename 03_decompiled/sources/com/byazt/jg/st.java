package com.byazt.jg;

import com.byazt.gq.dw;
import com.byazt.gq.g;
import com.byazt.gq.p;
import com.byazt.gq.qj;
import com.byazt.gq.z;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 742, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st implements g {
    public final p st;

    public st(p pVar) {
        this.st = pVar;
    }

    @Override // com.byazt.gq.g
    public z st(g.st stVar) throws IOException {
        qj qjVar;
        com.byazt.dt.mi miVar = (com.byazt.dt.mi) stVar;
        dw st = miVar.st();
        if (st != null && (qjVar = st.re) != null) {
            qjVar.ix();
        }
        mi re = miVar.re();
        com.byazt.dt.l st2 = re.st(this.st, stVar, !st.ix().equals("GET"));
        l ix = re.ix();
        qj qjVar2 = st.re;
        if (qjVar2 != null) {
            qjVar2.l();
        }
        return miVar.st(st, re, st2, ix);
    }
}
