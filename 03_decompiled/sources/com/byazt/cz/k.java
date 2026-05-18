package com.byazt.cz;

import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.byazt.id.lg;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.tmb.zw;
import java.util.List;

@com.byazt.od.st(st = {0, 1, GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements eb {
    public final int st;

    public k(int i) {
        this.st = i;
    }

    @Override // com.byazt.cz.eb
    public void ix(com.byazt.cy.ix ixVar, List<zw> list) {
    }

    @Override // com.byazt.cz.eb
    public void st(com.byazt.cy.ix ixVar, zw zwVar, Object obj, boolean z) {
    }

    @Override // com.byazt.cz.eb
    public void ix(String str) {
        com.byazt.be.eb.st(this.st).ix(str);
    }

    @Override // com.byazt.cz.eb
    public void st(com.byazt.cy.ix ixVar, List<zw> list) {
    }

    @Override // com.byazt.cz.eb
    public boolean st(String str) {
        return true;
    }

    @Override // com.byazt.cz.eb
    public void st(final com.byazt.cy.ix ixVar, final zw zwVar) {
        if (zwVar.sn() <= 0) {
            zwVar.eb((System.currentTimeMillis() + 10500000) / 1000);
        }
        mi.k(new lg("PreloadStrategyShowDelete-onNetworkResponse") { // from class: com.byazt.cz.k.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.be.eb.st(k.this.st).st(ixVar, zwVar, false);
            }
        });
    }

    @Override // com.byazt.cz.eb
    public zw st(String str, long j) {
        return com.byazt.be.eb.st(this.st).st(str, false, j);
    }

    @Override // com.byazt.cz.eb
    public List<zw> st(String str, long j, int i, double d) {
        List<zw> st = com.byazt.be.eb.st(this.st).st(str, false, j, i, d);
        st.size();
        return st;
    }

    @Override // com.byazt.cz.eb
    public void st(String str, zw zwVar) {
        com.byazt.be.eb.st(this.st).st(str, zwVar.nr());
    }

    @Override // com.byazt.cz.eb
    public void st(final zw zwVar) {
        final int sl = uh.sl(zwVar);
        mi.st(new lg("PreloadStrategyShowDelete-onShow") { // from class: com.byazt.cz.k.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.be.eb st = com.byazt.be.eb.st(k.this.st);
                StringBuilder sb = new StringBuilder();
                sb.append(sl);
                st.st(sb.toString(), zwVar.nr());
            }
        });
    }
}
