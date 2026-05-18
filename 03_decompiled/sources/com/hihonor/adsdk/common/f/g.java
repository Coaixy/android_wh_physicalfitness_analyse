package com.hihonor.adsdk.common.f;

import android.graphics.Color;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g {
    private static final String hnadsa = "ColorUtils";

    public static int hnadsa(String str) {
        return hnadsa(str, 0);
    }

    public static int hnadsa(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return Color.parseColor(str);
        } catch (NumberFormatException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "parseFloat, " + str + " convert Float exception  :{" + e.getMessage() + com.alipay.sdk.util.f.d, new Object[0]);
            return i;
        }
    }
}
