package com.byazt.brl;

import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 1352, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class l {
    public static float st(String str, float f) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            ax.st(e);
            return f;
        }
    }

    public static int st(String str, int i) {
        if (str == null) {
            return i;
        }
        try {
            return (int) Float.parseFloat(str);
        } catch (ClassCastException e) {
            ax.st(e);
            return i;
        } catch (NumberFormatException e2) {
            ax.st(e2);
            return i;
        }
    }

    public static long st(String str, long j) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            ax.st(e);
            return j;
        }
    }

    public static double st(String str, double d) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            ax.st(e);
            return d;
        }
    }

    public static boolean st(String str, boolean z) {
        try {
            return Boolean.parseBoolean(str);
        } catch (NumberFormatException e) {
            ax.st(e);
            return z;
        }
    }
}
