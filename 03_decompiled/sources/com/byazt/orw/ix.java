package com.byazt.orw;

import com.byazt.hd.ax;
import com.byazt.ys.sl;

@com.byazt.od.st(st = {0, 1, 1150, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static boolean ix = false;
    public static int l = 4;
    public static boolean st = true;

    public static boolean ix() {
        return sl.st || ix;
    }

    public static void k(String str, String str2) {
        if (ix() && str2 != null && l <= 6) {
            ax.k(str, str2);
        }
    }

    public static void l(String str, String str2) {
        if (ix() && str2 != null && l <= 5) {
            ax.ix(str, str2);
        }
    }

    public static void st(int i) {
        l = i;
    }

    public static void ix(String str) {
        if (ix()) {
            ix("Logger", str);
        }
    }

    public static void st() {
        ix = true;
        st(3);
    }

    public static void ix(String str, String str2) {
        if (ix() && str2 != null && l <= 4) {
            ax.st(str, str2);
        }
    }

    public static void l(String str) {
        if (ix()) {
            k("Logger", str);
        }
    }

    public static void st(String str) {
        if (ix()) {
            st("Logger", str);
        }
    }

    public static void st(String str, String str2) {
        ix();
    }

    public static void ix(String str, String str2, Throwable th) {
        if (ix()) {
            if (!(str2 == null && th == null) && l <= 6) {
                ax.l(str, str2, th);
            }
        }
    }

    public static void st(String str, String str2, Throwable th) {
        ix();
    }
}
