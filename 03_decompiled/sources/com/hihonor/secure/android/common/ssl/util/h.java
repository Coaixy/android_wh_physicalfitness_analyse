package com.hihonor.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h {
    private static final String TAG = "h";

    public static boolean g(String str) {
        Context k = c.k();
        if (k != null && str != null) {
            try {
                PackageInfo packageInfo = k.getPackageManager().getPackageInfo(str, 0);
                if (packageInfo != null) {
                    return TextUtils.equals(str, packageInfo.packageName);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                g.e(TAG, "exception");
            }
        }
        return false;
    }

    public static String h(String str) {
        Context k = c.k();
        if (k == null) {
            return "";
        }
        try {
            return k.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            g.e(TAG, "getVersion NameNotFoundException : " + e.getMessage());
            return "";
        } catch (Exception e2) {
            g.e(TAG, "getVersion: " + e2.getMessage());
            return "";
        } catch (Throwable unused) {
            g.e(TAG, "throwable");
            return "";
        }
    }

    public static int i(String str) {
        Context k = c.k();
        if (k == null) {
            return 0;
        }
        try {
            return k.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            g.e(TAG, "getVersion NameNotFoundException");
            return 0;
        } catch (Exception e) {
            g.e(TAG, "getVersion: " + e.getMessage());
            return 0;
        }
    }
}
