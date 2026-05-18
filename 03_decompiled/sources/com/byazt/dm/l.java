package com.byazt.dm;

import com.byazt.dn.re;
import com.byazt.pvb.f;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends st {
    public f lg;

    public l(com.byazt.lr.l lVar, String str, re.st stVar) {
        super(lVar, str, stVar);
    }

    @Override // com.byazt.dm.st
    public void st() {
        f i = this.l.i();
        this.lg = i;
        if (i != null) {
            i.st(this.l, this.mi, this.ix);
        }
    }
}
