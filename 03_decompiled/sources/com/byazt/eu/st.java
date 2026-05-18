package com.byazt.eu;

import com.byazt.mr.dm;
import com.byazt.mr.e;
import com.byazt.tmb.n;
import com.byazt.tp.st;

@com.byazt.od.st(st = {0, 1, 2082, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends com.byazt.tp.st {
    public n st;

    private void eb() {
        if (k()) {
            long currentTimeMillis = System.currentTimeMillis();
            n nVar = this.st;
            nVar.dm(currentTimeMillis - nVar.q());
            this.st.t(currentTimeMillis);
        }
    }

    private boolean k() {
        n nVar = this.st;
        return nVar != null && nVar.i();
    }

    private void st(e eVar) {
        dm httpTime = eVar.getHttpTime();
        if (httpTime == null || !k()) {
            return;
        }
        st(httpTime.getStartRequestTime(), httpTime.getFirstFrameTime());
    }

    public n l() {
        return this.st;
    }

    private void st(long j, long j2) {
        this.st.ax(j2);
        n nVar = this.st;
        nVar.lg(j2 - nVar.jf());
        this.st.q(j2 - j);
    }

    public void st(n nVar) {
        this.st = nVar;
    }

    @Override // com.byazt.tp.st
    public void st(e eVar, st.ix ixVar) {
        st(eVar);
        super.st(eVar, ixVar);
    }

    @Override // com.byazt.tp.st
    public void st() {
        eb();
    }
}
