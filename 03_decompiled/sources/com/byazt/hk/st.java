package com.byazt.hk;

import android.text.TextUtils;
import com.byazt.cft.lg;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1056, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class st extends com.byazt.zs.ix {
    public lg st;

    public st(lg lgVar) {
        this.st = lgVar;
    }

    public void ix(String str, final com.byazt.ym.l lVar) {
        lg lgVar;
        if (TextUtils.isEmpty(str) || (lgVar = this.st) == null || lVar == null) {
            com.byazt.orw.ix.k("TMe", "adm 参数错误 或者 nativeAdManager is null");
        } else {
            lgVar.st(str, new com.byazt.tuv.k() { // from class: com.byazt.hk.st.1
                @Override // com.byazt.tuv.k
                public void st(List<com.byazt.esl.l> list) {
                    if (list == null) {
                        lVar.st(null);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (com.byazt.esl.l lVar2 : list) {
                        if (lVar2 != null) {
                            arrayList.add(new ix(st.this.st, lVar2, st.this.st.g()));
                        }
                    }
                    lVar.st(arrayList);
                }

                @Override // com.byazt.tuv.k
                public void st(com.byazt.rc.st stVar) {
                    if (stVar != null) {
                        lVar.st(stVar.st, stVar.ix);
                    }
                }
            });
        }
    }

    @Override // com.byazt.zs.ix
    public void st(String str, com.byazt.ym.l lVar) {
        ix(str, lVar);
    }
}
