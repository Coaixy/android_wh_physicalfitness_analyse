package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.navi.AmapNaviPage;
import com.amap.api.navi.AmapNaviType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class id {
    public static int a(Context context) {
        if (AmapNaviPage.getInstance().getNaviType() != AmapNaviType.MOTORCYCLE) {
            return ic.a(ga.a(context, "NAVI_STRATEGY_TAB1"), ga.a(context, "NAVI_STRATEGY_TAB3"), ga.a(context, "NAVI_STRATEGY_TAB2"), ga.a(context, "NAVI_STRATEGY_TAB4"));
        }
        boolean a2 = ga.a(context, "NAVI_STRATEGY_TAB2_MOTO");
        boolean a3 = ga.a(context, "NAVI_STRATEGY_TAB3_MOTO");
        boolean a4 = ga.a(context, "NAVI_STRATEGY_TAB4_MOTO");
        if (a2) {
            return 2004;
        }
        if (a3) {
            return 2002;
        }
        return a4 ? 2003 : 2001;
    }
}
