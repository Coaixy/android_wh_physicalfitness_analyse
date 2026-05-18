package com.kwad.components.ad.reward.a;

import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static int hG() {
        return a.tR.getValue().intValue();
    }

    public static String hH() {
        return a.tV.getValue();
    }

    public static int hI() {
        return a.tS.getValue().intValue();
    }

    public static boolean hJ() {
        return a.tU.getValue().booleanValue();
    }

    public static int hK() {
        return a.tT.getValue().intValue();
    }

    private static boolean hL() {
        return a.tX.getValue().intValue() == 1;
    }

    public static float hM() {
        return a.uc.getValue().floatValue();
    }

    public static boolean hN() {
        return a.uc.getValue().floatValue() > 0.0f && a.uc.getValue().floatValue() < 1.0f;
    }

    public static boolean hO() {
        return a.ud.getValue().booleanValue();
    }

    public static long hP() {
        return a.ua.getValue().intValue();
    }

    public static int hQ() {
        return a.ub.getValue().intValue();
    }

    public static int hR() {
        return a.ue.getValue().intValue();
    }

    public static boolean hS() {
        return a.uf.getValue().booleanValue();
    }

    public static boolean hT() {
        return a.ug.getValue().intValue() == 1 || a.ug.getValue().intValue() == 3;
    }

    public static boolean hU() {
        return a.uh.getValue().booleanValue();
    }

    public static boolean hV() {
        return a.ui.getValue().booleanValue();
    }

    public static boolean j(AdInfo adInfo) {
        return !k(adInfo) && com.kwad.sdk.core.response.b.a.cU(adInfo) && hL();
    }

    public static boolean k(AdInfo adInfo) {
        return com.kwad.sdk.core.response.b.a.cU(adInfo) && a.tZ.getValue().intValue() == 1;
    }

    public static boolean l(AdInfo adInfo) {
        return j(adInfo);
    }
}
