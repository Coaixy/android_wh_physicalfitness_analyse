package com.byazt.qi;

import android.os.Build;
import android.text.TextUtils;
import com.igexin.assist.util.AssistUtils;

@com.byazt.od.st(st = {0, 1, 1843, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static boolean ax() {
        return true;
    }

    public static boolean dm() {
        return Build.VERSION.SDK_INT <= 28;
    }

    public static boolean e() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return i == 28 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean eb() {
        return false;
    }

    public static boolean ek() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean f() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            return i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean g() {
        return TextUtils.equals(Build.BRAND.toLowerCase(), AssistUtils.BRAND_HW);
    }

    public static boolean ix() {
        return true;
    }

    public static boolean iy() {
        return Build.VERSION.SDK_INT == 29;
    }

    public static boolean jf() {
        return TextUtils.equals(Build.BRAND.toLowerCase(), "samsung");
    }

    public static boolean k() {
        return Build.VERSION.SDK_INT <= 28;
    }

    public static boolean l() {
        return false;
    }

    public static boolean lg() {
        int i = Build.VERSION.SDK_INT;
        return i >= 29 && i <= 30;
    }

    public static boolean m() {
        return true;
    }

    public static boolean mi() {
        return false;
    }

    public static boolean q() {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            return i == 30 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static boolean re() {
        return false;
    }

    public static boolean sl() {
        return false;
    }

    public static boolean st() {
        return true;
    }

    public static boolean t() {
        return Build.VERSION.SDK_INT <= 28;
    }

    public static boolean v() {
        return true;
    }
}
