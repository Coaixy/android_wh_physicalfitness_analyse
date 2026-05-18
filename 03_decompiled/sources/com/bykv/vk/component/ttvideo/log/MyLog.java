package com.bykv.vk.component.ttvideo.log;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class MyLog {
    private static final boolean DEBUG = false;
    private static final boolean INFO = true;

    private MyLog() {
    }

    public static void d(String str, String str2) {
    }

    public static void e(String str, String str2) {
        ax.k(str, str2);
    }

    public static void i(String str, String str2) {
        ax.ix(str, str2);
    }

    public static void t(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        if (str2.length() > 3072) {
            while (str2.length() > 3072) {
                String substring = str2.substring(0, 3072);
                str2 = str2.replace(substring, "");
                ax.k(str, substring);
            }
        }
        ax.k(str, str2);
    }

    public static void w(String str, String str2) {
        ax.ix(str, str2);
    }
}
