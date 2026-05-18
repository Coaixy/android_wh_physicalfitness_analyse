package com.byazt.rir;

import android.os.Handler;

@com.byazt.od.st(st = {0, 1, 1331, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements st {
    public ix ix;
    public Handler st;

    @Override // com.byazt.rir.st
    public void st(Handler handler, com.byazt.np.ix ixVar, ix ixVar2) {
        this.st = handler;
        this.ix = ixVar2;
        if (handler == null || ixVar2 == null || ixVar == null) {
            return;
        }
        ixVar.mi().put("serverBidding_timeout", Boolean.FALSE);
        handler.postDelayed(ixVar2, ixVar.lg());
    }

    @Override // com.byazt.rir.st
    public void st() {
        ix ixVar;
        if (this.st == null || (ixVar = this.ix) == null || ixVar.st()) {
            return;
        }
        this.st.removeCallbacks(this.ix);
        this.ix.run();
    }
}
