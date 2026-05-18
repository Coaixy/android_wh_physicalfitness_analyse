package com.byazt.xi;

import com.byazt.gx.l;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.oq.k;
import com.byazt.tmb.a;
import com.byazt.tmb.zw;
import com.byazt.to.mi;

@com.byazt.od.st(st = {0, 1, 1268, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static void st(zw zwVar, final l lVar) {
        final k lg;
        if (zwVar == null || a.dm(zwVar) || (lg = a.lg(zwVar)) == null) {
            return;
        }
        mi.st(new lg("saveTemplate") { // from class: com.byazt.xi.st.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.to.mi.st().st(lg, new mi.st() { // from class: com.byazt.xi.st.1.1
                    @Override // com.byazt.to.mi.st
                    public void ix() {
                        l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.st();
                        }
                    }

                    @Override // com.byazt.to.mi.st
                    public void st() {
                        l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.st(null);
                        }
                    }
                });
            }
        }, 10);
    }
}
