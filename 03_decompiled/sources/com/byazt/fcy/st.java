package com.byazt.fcy;

import android.os.SystemClock;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 211, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static void st(com.byazt.qjd.ix ixVar, List<com.byazt.esl.l> list, boolean z) {
        if (ixVar == null) {
            return;
        }
        com.byazt.esl.l st = st(list);
        if (ixVar.y()) {
            return;
        }
        ixVar.l(SystemClock.elapsedRealtime());
        com.byazt.vmi.re.st(st, ixVar.q(), ixVar.sl(), ixVar.mp() - ixVar.wy(), ixVar.vr().st, !ixVar.p(), list != null ? list.size() : 0, ixVar.vr().eb, z);
        ixVar.k(true);
    }

    private static com.byazt.esl.l st(List<com.byazt.esl.l> list) {
        com.byazt.esl.l lVar = null;
        if (list != null && list.size() != 0) {
            for (com.byazt.esl.l lVar2 : list) {
                if (lVar == null || lVar2.nh() < lVar.nh()) {
                    lVar = lVar2;
                }
            }
        }
        return lVar;
    }
}
