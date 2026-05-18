package com.cmic.tyrz_android_common.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static String a(Context context) {
        String str = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            String str2 = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(c(context), 0));
            if (str2 != null) {
                return str2;
            }
            try {
                PackageInfo b = b(context);
                if (b == null) {
                    return null;
                }
                return context.getResources().getString(b.applicationInfo.labelRes);
            } catch (Exception e) {
                e = e;
                str = str2;
                e.printStackTrace();
                return str;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static PackageInfo b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String c(Context context) {
        PackageInfo b = b(context);
        return b == null ? "" : b.packageName;
    }

    public static String d(Context context) {
        try {
            PackageInfo b = b(context);
            if (b == null) {
                return "";
            }
            return b.packageName + "&" + b.versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
