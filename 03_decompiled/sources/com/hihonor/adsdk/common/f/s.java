package com.hihonor.adsdk.common.f;

import android.content.res.Resources;
import androidx.annotation.StringRes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class s {
    private static final String hnadsa = "ResourcesUtils";

    public static Resources hnadsa() {
        try {
            return com.hihonor.adsdk.common.a.hnadsa().hnadsb().getResources();
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "get Resources error. msg: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static String hnadsa(@StringRes int i) {
        try {
            return hnadsa().getString(i);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "get String error. msg: " + e.getMessage(), new Object[0]);
            return "";
        }
    }

    public static String hnadsa(@StringRes int i, Object... objArr) {
        try {
            return hnadsa().getString(i, objArr);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "get String format error. msg: " + e.getMessage(), new Object[0]);
            return "";
        }
    }
}
