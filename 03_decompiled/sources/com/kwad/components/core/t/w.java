package com.kwad.components.core.t;

import android.content.Context;
import android.os.Build;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.bd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class w {
    private static final String[] alr = {"ONEPLUS A6000", "ONEPLUS A6003", "IN2010"};
    private static Boolean als;

    public static boolean aQ(Context context) {
        Boolean bool = als;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (bd.Ur()) {
            als = Boolean.valueOf(aR(context));
        } else if (bd.Us()) {
            als = Boolean.valueOf(wX() || wY());
        } else if (bd.VR()) {
            als = Boolean.valueOf(wZ());
        } else if (bd.VS()) {
            als = Boolean.valueOf(xa());
        } else if (bd.VU()) {
            als = wW();
        } else {
            als = Boolean.valueOf(xb());
        }
        return als.booleanValue();
    }

    private static boolean aR(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    private static Boolean wW() {
        Boolean bool;
        try {
            bool = (Boolean) ab.a("smartisanos.api.DisplayUtilsSmt", "isFeatureSupport", 1);
        } catch (Exception unused) {
            bool = null;
        }
        return Boolean.valueOf(bool != null && bool.booleanValue());
    }

    private static boolean wX() {
        Boolean bool;
        try {
            bool = (Boolean) ab.a("android.util.FtFeature", "isFeatureSupport", 32);
        } catch (Exception unused) {
            bool = null;
        }
        return bool != null && bool.booleanValue();
    }

    private static boolean wY() {
        Boolean bool;
        try {
            bool = (Boolean) ab.a("android.util.FtFeature", "isFeatureSupport", "vivo.hardware.holescreen");
        } catch (Exception unused) {
            bool = null;
        }
        return bool != null && bool.booleanValue();
    }

    private static boolean wZ() {
        Boolean bool;
        try {
            bool = (Boolean) ab.a("com.huawei.android.util.HwNotchSizeUtil", "hasNotchInScreen", new Object[0]);
        } catch (Exception unused) {
            bool = null;
        }
        return bool != null && bool.booleanValue();
    }

    private static boolean xa() {
        Integer num;
        try {
            num = (Integer) ab.a("android.os.SystemProperties", "getInt", "ro.miui.notch", 0);
        } catch (Exception unused) {
            num = null;
        }
        return num != null && num.intValue() == 1;
    }

    private static boolean xb() {
        for (String str : alr) {
            if (str.equalsIgnoreCase(Build.MODEL)) {
                return true;
            }
        }
        return false;
    }
}
