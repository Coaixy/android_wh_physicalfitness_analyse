package com.byazt.hk;

import android.content.Context;
import com.byazt.cft.lg;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1056, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class eb implements com.byazt.bg.eb {
    public com.byazt.ym.re ix;
    public boolean k;
    public lg l;
    public com.byazt.nk.st st;

    public eb(Context context, com.byazt.nk.st stVar, com.byazt.ym.re reVar, boolean z) {
        this.st = stVar;
        this.k = z;
        if (stVar != null) {
            this.l = new lg(context);
            this.ix = reVar;
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        com.byazt.wf.ix ixVar = new com.byazt.wf.ix(5, this.st.wy());
        ixVar.st(this.k);
        this.l.st(ixVar, new com.byazt.tuv.k() { // from class: com.byazt.hk.eb.1
            @Override // com.byazt.tuv.k
            public void st(List<com.byazt.esl.l> list) {
                com.byazt.nk.ix qj;
                if (list == null) {
                    st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "list is null"));
                    return;
                }
                if (eb.this.ix != null) {
                    com.byazt.ml.ix m = (eb.this.st == null || (qj = eb.this.st.qj()) == null) ? null : qj.m();
                    LinkedList linkedList = new LinkedList();
                    Iterator<com.byazt.esl.l> it = list.iterator();
                    while (it.hasNext()) {
                        linkedList.add(new k(eb.this.l, it.next(), eb.this.l.g(), m));
                    }
                    eb.this.ix.st(linkedList);
                }
            }

            @Override // com.byazt.tuv.k
            public void st(com.byazt.rc.st stVar) {
                if (stVar == null || eb.this.ix == null) {
                    return;
                }
                eb.this.ix.st(stVar.st, stVar.ix);
            }
        });
    }
}
