package com.byazt.dm;

import android.text.TextUtils;
import com.byazt.dn.re;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends st {
    public k(com.byazt.lr.l lVar, String str, re.st stVar) {
        super(lVar, str, stVar);
    }

    @Override // com.byazt.dm.st
    public void ix() {
    }

    @Override // com.byazt.dm.st
    public void st() {
        com.byazt.lr.l lVar;
        com.byazt.lr.l ix;
        com.byazt.iwb.st m;
        Map<String, String> map = this.re;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.re.get("name");
        if (TextUtils.isEmpty(str) || (ix = (lVar = this.l).ix(lVar)) == null || (m = ix.re(str).m(str)) == null) {
            return;
        }
        m.ix();
        m.st(new com.byazt.iwb.ix() { // from class: com.byazt.dm.k.1
            @Override // com.byazt.iwb.ix
            public void ix() {
                k.this.l();
            }

            @Override // com.byazt.iwb.ix
            public void st() {
            }
        });
    }
}
