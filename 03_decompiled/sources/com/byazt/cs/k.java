package com.byazt.cs;

import android.text.TextUtils;
import com.byazt.cft.mi;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 417, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends com.byazt.zs.st {
    public mi st;

    public k(mi miVar) {
        this.st = miVar;
    }

    public void ix(String str, final com.byazt.ym.ix ixVar) {
        mi miVar;
        if (TextUtils.isEmpty(str) || (miVar = this.st) == null || ixVar == null) {
            com.byazt.orw.ix.k("TMe", "adm 参数错误 或者 drawTokenInfo is null");
        } else {
            miVar.st(str, new com.byazt.lfw.ix() { // from class: com.byazt.cs.k.1
                @Override // com.byazt.lfw.ix
                public void st(List<com.byazt.esl.l> list) {
                    if (list == null) {
                        ixVar.st(null);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (com.byazt.esl.l lVar : list) {
                        if (lVar != null) {
                            arrayList.add(new st(k.this.st, lVar, k.this.st.g()));
                        }
                    }
                    ixVar.st(arrayList);
                }

                @Override // com.byazt.lfw.ix
                public void st(com.byazt.rc.st stVar) {
                    if (stVar != null) {
                        ixVar.st(stVar.st, stVar.ix);
                    }
                }
            });
        }
    }

    @Override // com.byazt.zs.st
    public void st(String str, com.byazt.ym.ix ixVar) {
        ix(str, ixVar);
    }
}
