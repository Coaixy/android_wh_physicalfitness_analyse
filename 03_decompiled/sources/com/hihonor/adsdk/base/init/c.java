package com.hihonor.adsdk.base.init;

import com.hihonor.adsdk.common.f.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String hnadsa = "key_oaid";
    private static final String hnadsb = "key_limit";

    public static void hnadsa(String str) {
        t.hnadsc().hnadsb(hnadsa, str);
    }

    public static String hnadsb() {
        return t.hnadsc().hnadsg(hnadsa);
    }

    public static void hnadsa(boolean z) {
        t.hnadsc().hnadsb(hnadsb, z);
    }

    public static boolean hnadsa() {
        return t.hnadsc().hnadsb(hnadsb);
    }
}
