package com.byazt.hk;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.cft.lg;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1056, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class re implements com.byazt.bg.eb {
    public com.byazt.nk.st ix;
    public boolean k;
    public com.byazt.ym.l l;
    public lg st;

    public re(Context context, com.byazt.nk.st stVar, com.byazt.ym.l lVar, boolean z) {
        this.ix = stVar;
        this.k = z;
        if (stVar != null) {
            this.st = new lg(context);
            this.l = lVar;
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        com.byazt.wf.ix ixVar = new com.byazt.wf.ix(5, this.ix.wy());
        ixVar.st(this.k);
        this.st.st(ixVar, new com.byazt.tuv.k() { // from class: com.byazt.hk.re.1
            @Override // com.byazt.tuv.k
            public void st(@NonNull List<com.byazt.esl.l> list) {
                if (list == null) {
                    st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "list is null"));
                    return;
                }
                if (re.this.l != null) {
                    LinkedList linkedList = new LinkedList();
                    Iterator<com.byazt.esl.l> it = list.iterator();
                    while (it.hasNext()) {
                        linkedList.add(new ix(re.this.st, it.next(), re.this.st.g()));
                    }
                    re.this.l.st(linkedList);
                }
            }

            @Override // com.byazt.tuv.k
            public void st(@NonNull com.byazt.rc.st stVar) {
                if (stVar == null || re.this.l == null) {
                    return;
                }
                re.this.l.st(stVar.st, stVar.ix);
            }
        });
    }
}
