package com.kwad.components.ad.interstitial.b;

import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static int b(AdInfo adInfo) {
        int i;
        int intValue = a.lW.getValue().intValue();
        if (com.kwad.sdk.core.response.b.a.bg(adInfo)) {
            i = com.kwad.sdk.core.response.b.a.N(adInfo);
            if (intValue != 0) {
                return Math.min(intValue, i);
            }
        } else {
            i = 60;
            if (intValue <= 60 && intValue > 0) {
                return intValue;
            }
        }
        return i;
    }

    public static boolean dJ() {
        return a.lY.getValue().booleanValue();
    }

    public static boolean dK() {
        return a.lS.getValue().intValue() == 1;
    }

    public static int dL() {
        return a.lT.getValue().intValue();
    }

    public static boolean dM() {
        return a.lU.getValue().intValue() == 1;
    }

    public static boolean dN() {
        return a.lV.getValue().intValue() == 1;
    }

    public static boolean dO() {
        return a.lX.getValue().intValue() == 1;
    }

    public static boolean dP() {
        return a.lZ.getValue().intValue() == 1;
    }
}
