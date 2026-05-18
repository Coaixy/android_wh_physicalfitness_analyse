package com.byazt.yxa;

import android.text.TextUtils;
import com.byazt.fcy.mi;
import com.byazt.np.m;
import com.byazt.ys.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1484, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st {
    @Override // com.byazt.yxa.st
    public boolean st(com.byazt.qjd.ix ixVar, com.byazt.esl.l lVar, List<m> list) {
        if (lVar == null || ixVar == null) {
            return false;
        }
        if (ixVar.t().re(mi.st(ixVar.sl(), lVar)) == 0) {
            return true;
        }
        return st(lVar, list);
    }

    public boolean st(com.byazt.esl.l lVar, List<m> list) {
        if (lVar == null || TextUtils.isEmpty(lVar.oy()) || !lVar.nb() || z.st(list)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Collections.sort(arrayList);
        return !z.ix(arrayList) && lVar.oy().equals(((m) arrayList.get(0)).f());
    }
}
