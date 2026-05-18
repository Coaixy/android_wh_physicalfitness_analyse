package com.byazt.fe;

import com.byazt.hd.ax;
import com.byazt.wg.k;
import com.byazt.wg.l;
import com.byazt.wg.re;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 1914, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements com.byazt.io.st {
    public List<com.byazt.nu.st> st = new CopyOnWriteArrayList();

    @Override // com.byazt.io.st
    public void ix(com.byazt.lq.st stVar, re reVar) {
        ax.st("Tme_node_line", "TTAdLoadNodeLineObserver onReq");
        this.st.add(new com.byazt.nu.st("ad_load", HiAnalyticsConstant.Direction.REQUEST, reVar != null ? reVar.st() : System.currentTimeMillis()));
    }

    @Override // com.byazt.io.st
    public void k(com.byazt.lq.st stVar, re reVar) {
        ax.st("Tme_node_line", "TTAdLoadNodeLineObserver onLoaded :" + stVar.st());
        this.st.add(new com.byazt.nu.st("ad_load", "loaded", reVar != null ? reVar.st() : System.currentTimeMillis(), stVar.l ? 1 : 2));
        Iterator<String> it = stVar.eb.iterator();
        while (it.hasNext()) {
            ((com.byazt.yl.ix) k.st(1)).st(it.next(), new l.st() { // from class: com.byazt.fe.st.1
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar2) {
                    if (stVar2 instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar2).lg.addAll(0, st.this.st);
                    }
                }
            });
        }
    }

    @Override // com.byazt.io.st
    public void l(com.byazt.lq.st stVar, re reVar) {
        ax.st("Tme_node_line", "TTAdLoadNodeLineObserver onReceive");
        this.st.add(new com.byazt.nu.st("ad_load", "receive", reVar != null ? reVar.st() : System.currentTimeMillis(), stVar.ix ? 1 : 2));
    }

    @Override // com.byazt.io.st
    public void st(com.byazt.lq.st stVar, re reVar) {
        ax.st("Tme_node_line", "TTAdLoadNodeLineObserver onStart");
        this.st.add(new com.byazt.nu.st("ad_load", "start", reVar != null ? reVar.st() : System.currentTimeMillis()));
    }
}
