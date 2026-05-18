package com.byazt.zqe;

import android.content.Context;
import com.byazt.cy.ix;
import com.byazt.hv.wy;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 260, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends ix {
    public com.byazt.wf.ix ix;
    public com.byazt.rq.ix l;

    public m(com.byazt.ag.ix ixVar) {
        super(ixVar);
    }

    private void st(wy wyVar, ix.st stVar) {
        if (this.ix.t() > 0.0f) {
            stVar.st(this.ix.sl()).ix(this.ix.t());
        } else {
            stVar.st(this.ix.sl()).ix(0.0f);
        }
        new lg().st(this.l.st(), wyVar, stVar.st(), this);
    }

    @Override // com.byazt.wew.ix
    public void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        wy st;
        this.ix = ixVar2;
        this.l = ixVar;
        if (ixVar2 == null) {
            st(new com.byazt.rc.st("load ad fail adSlot is null"));
            return;
        }
        if (map == null || (st = st(context.getApplicationContext())) == null) {
            return;
        }
        ix.st st2 = com.byazt.gs.ix.st(this.ix, this.l, false);
        int jf = this.ix.jf();
        int i = this.ix.i();
        if (jf > 0 && i > 0) {
            st2.st(jf).ix(i);
        }
        Object obj = map.get("tt_ad_origin_type");
        if (obj != null) {
            int intValue = ((Integer) obj).intValue();
            if (intValue == 1) {
                st(st, st2);
            } else if (intValue == 2) {
                ix(st, st2);
            } else if (intValue == 3) {
                st(new com.byazt.rc.st("渲染类型错误"));
            }
        }
    }

    private void ix(wy wyVar, ix.st stVar) {
        com.byazt.orw.ix.ix("TTMediationSDK", "PangleNativeLoader_loadNativeAd_renderControl:" + this.ix.ax());
        stVar.l(this.ix.ax());
        new dm().st(this.l.st(), wyVar, stVar.st(), this);
    }
}
