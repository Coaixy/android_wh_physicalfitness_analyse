package com.byazt.ebz;

import android.text.TextUtils;
import com.byazt.esl.l;
import com.byazt.np.ix;
import com.byazt.np.m;
import com.byazt.orw.k;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1420, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static void st(ix ixVar, com.byazt.qjd.ix ixVar2, List<m> list) {
        if (ixVar == null || ixVar2 == null || list == null || list.size() == 0) {
            return;
        }
        Iterator<l> it = ixVar2.dm().iterator();
        while (it.hasNext()) {
            l next = it.next();
            Iterator<m> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    com.byazt.orw.ix.k("TTMediationSDK", k.st(ixVar) + "已经响应的广告: " + next.oy() + "  没有在severBidding的waterFall列表中，需要被移除掉");
                    ixVar2.dm().remove(next);
                    ixVar2.lg().add(next);
                    break;
                }
                m next2 = it2.next();
                if (next == null || next2 == null || !next.oy().equals(next2.f())) {
                }
            }
        }
        com.byazt.orw.ix.k("TTMediationSDK", k.st(ixVar) + "已经响应的广告被serverBidding过滤完还剩: " + ixVar2.dm().size());
    }

    public static boolean st(com.byazt.qjd.st stVar, List<m> list, String str) {
        if (list == null || stVar == null || TextUtils.isEmpty(str) || stVar.ix() != 1) {
            return false;
        }
        Iterator<m> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().f())) {
                return false;
            }
        }
        return true;
    }
}
