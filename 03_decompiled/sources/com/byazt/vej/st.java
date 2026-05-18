package com.byazt.vej;

import android.text.TextUtils;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 835, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static AbstractC0295st ix = null;
    public static int st = 4;

    @com.byazt.od.st(st = {0, 1, 835, 230})
    /* renamed from: com.byazt.vej.st$st, reason: collision with other inner class name */
    public static abstract class AbstractC0295st {
    }

    public static void eb(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (st <= 6) {
            ax.k(ix(str), str2);
        }
        if (ix != null) {
            ix(str);
        }
    }

    public static String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return "DownloaderLogger";
        }
        return "Downloader-" + str;
    }

    public static void k(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (st <= 5) {
            ax.ix(ix(str), str2);
        }
        if (ix != null) {
            ix(str);
        }
    }

    public static void l(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (st <= 4) {
            ax.st(ix(str), str2);
        }
        if (ix != null) {
            ix(str);
        }
    }

    public static void st(int i) {
        st = i;
    }

    public static boolean st() {
        return st <= 3;
    }

    public static void st(String str, String str2) {
        if (str2 == null || ix == null) {
            return;
        }
        ix(str);
    }

    public static void ix(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (st <= 3) {
            ix(str);
        }
        if (ix != null) {
            ix(str);
        }
    }

    public static void l(String str) {
        k("DownloaderLogger", str);
    }

    public static void st(String str) {
        ix("DownloaderLogger", str);
    }

    public static void st(String str, String str2, Throwable th) {
        if (str2 == null && th == null) {
            return;
        }
        if (st <= 3) {
            ix(str);
        }
        if (ix != null) {
            ix(str);
        }
    }

    public static void ix(String str, String str2, Throwable th) {
        if (str2 == null && th == null) {
            return;
        }
        if (st <= 6) {
            ax.l(ix(str), str2, th);
        }
        if (ix != null) {
            ix(str);
        }
    }
}
