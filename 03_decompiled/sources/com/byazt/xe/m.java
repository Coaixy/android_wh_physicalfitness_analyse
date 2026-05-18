package com.byazt.xe;

@com.byazt.od.st(st = {0, 1, 292, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class m {
    public static void ix(Throwable th) {
        if (com.byazt.ku.dm.eb().re()) {
            com.byazt.hd.ax.ix("npth", "NPTH Catch Error", th);
        }
    }

    public static void st(String str) {
        if (com.byazt.ku.dm.eb().re()) {
            com.byazt.hd.ax.st("npth", str);
        }
    }

    public static void st(Throwable th) {
        if (com.byazt.ku.dm.eb().re()) {
            com.byazt.hd.ax.l("npth", "NPTH Catch Error", th);
        }
    }

    public static void st(String str, Throwable th) {
        if (com.byazt.ku.dm.eb().re()) {
            com.byazt.hd.ax.l(str, "NPTH Catch Error", th);
        }
    }
}
