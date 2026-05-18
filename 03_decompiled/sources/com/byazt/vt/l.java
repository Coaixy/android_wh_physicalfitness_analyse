package com.byazt.vt;

import android.text.TextUtils;
import com.byazt.mr.f;

@com.byazt.od.st(st = {0, 1, 901, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        if (TextUtils.isEmpty(lVar.getMemoryCacheKey())) {
            f eb = lVar.sl().eb();
            lVar.ix(eb.st(lVar));
            lVar.st(eb.ix(lVar));
        }
        lVar.st(new mi());
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "generate_key";
    }
}
