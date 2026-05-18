package com.hihonor.adsdk.common.video.g.l;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    public static final String hnadsa = "adsdk";

    public static String hnadsa(String str) {
        return hnadsb(str) ? str.substring(5) : "";
    }

    public static boolean hnadsb(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(hnadsa);
    }
}
