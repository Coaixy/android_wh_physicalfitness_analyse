package com.hihonor.adsdk.base.api;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.init.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d {
    private static final String hnadsa = "LoadStrategy";

    public static IAdLoad hnadsa(AdSlot adSlot, IAdLoad iAdLoad, IAdLoad iAdLoad2) {
        boolean hnadsa2 = i.hnadsa(adSlot);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "isPolymerizationAdLoad = " + hnadsa2, new Object[0]);
        return hnadsa2 ? iAdLoad2 : iAdLoad;
    }
}
