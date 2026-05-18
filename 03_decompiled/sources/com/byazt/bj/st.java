package com.byazt.bj;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.amap.api.services.core.AMapException;
import com.igexin.assist.util.AssistUtils;

@com.byazt.od.st(st = {0, 1, AMapException.CODE_AMAP_CLIENT_ERROR_PROTOCOL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    private static boolean eb(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0) != 0;
    }

    private static boolean ix(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) != 0;
    }

    private static boolean k(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", 0) != 0;
    }

    private static boolean l(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0) != 0;
    }

    private static boolean re(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) != 0;
    }

    public static boolean st(Context context) {
        try {
            String lowerCase = Build.MANUFACTURER.toLowerCase();
            if (!lowerCase.contains(AssistUtils.BRAND_HW) && !lowerCase.contains(AssistUtils.BRAND_HON)) {
                if (lowerCase.contains(AssistUtils.BRAND_VIVO)) {
                    return k(context);
                }
                if (lowerCase.contains(AssistUtils.BRAND_OPPO)) {
                    return eb(context);
                }
                if (!lowerCase.contains("xiaomi") && !lowerCase.contains("redmi")) {
                    if (lowerCase.contains("samsung")) {
                        return false;
                    }
                    return re(context);
                }
                return l(context);
            }
            return ix(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean st() {
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        return lowerCase.contains(AssistUtils.BRAND_HW) || lowerCase.contains(AssistUtils.BRAND_HON) || lowerCase.contains(AssistUtils.BRAND_VIVO) || lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase.contains(AssistUtils.BRAND_OPPO);
    }
}
