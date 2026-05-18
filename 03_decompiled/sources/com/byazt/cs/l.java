package com.byazt.cs;

import android.content.Context;
import com.byazt.bg.eb;
import com.byazt.cft.mi;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 417, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements eb {
    public com.byazt.nk.st ix;
    public com.byazt.ym.ix l;
    public mi st;

    public l(Context context, com.byazt.nk.st stVar, com.byazt.ym.ix ixVar) {
        this.ix = stVar;
        if (stVar != null) {
            this.st = new mi(context);
            this.l = ixVar;
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        this.st.st(new com.byazt.wf.ix(9, this.ix.wy()), new com.byazt.lfw.ix() { // from class: com.byazt.cs.l.1
            @Override // com.byazt.lfw.ix
            public void st(List<com.byazt.esl.l> list) {
                if (list == null) {
                    st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "list is null"));
                    return;
                }
                if (l.this.l != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<com.byazt.esl.l> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new st(l.this.st, it.next(), l.this.st.g()));
                    }
                    l.this.l.st(arrayList);
                }
            }

            @Override // com.byazt.lfw.ix
            public void st(com.byazt.rc.st stVar) {
                if (stVar == null || l.this.l == null) {
                    return;
                }
                l.this.l.st(stVar.st, stVar.ix);
            }
        });
    }
}
