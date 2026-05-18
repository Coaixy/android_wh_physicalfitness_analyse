package com.byazt.se;

import android.util.Log;

@com.byazt.od.st(st = {0, 1, 512, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static boolean st;

    public static void ix(String str) {
        if (st) {
            com.byazt.hd.ax.ix("JsBridge2", str);
        }
    }

    public static void st(boolean z) {
        st = z;
    }

    public static void st(String str) {
        if (st) {
            com.byazt.hd.ax.st("JsBridge2", str);
        }
    }

    public static void ix(String str, Throwable th) {
        if (st) {
            com.byazt.hd.ax.l("JsBridge2", str, th);
            com.byazt.hd.ax.k("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    public static void st(String str, Throwable th) {
        if (st) {
            com.byazt.hd.ax.ix("JsBridge2", str, th);
            com.byazt.hd.ax.ix("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    public static void st(RuntimeException runtimeException) {
        if (st) {
            throw runtimeException;
        }
    }
}
