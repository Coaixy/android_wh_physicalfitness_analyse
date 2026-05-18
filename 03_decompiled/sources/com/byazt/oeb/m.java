package com.byazt.oeb;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static boolean ix = false;
    public static boolean st;

    public static void ix(String str) {
        ix(str, null);
    }

    public static void k(String str, Throwable th) {
        ax.st("TeaLog", str, th);
    }

    public static void l(String str, Throwable th) {
        ax.l("TeaLog", str, th);
    }

    public static void st(String str) {
    }

    public static void ix(String str, Throwable th) {
        ax.ix("TeaLog", str, th);
    }

    public static void st(String str, Throwable th) {
    }

    public static void ix(Throwable th) {
        if (th != null) {
            ax.st("TeaLog", th.getMessage());
        }
    }

    public static void st(Throwable th) {
        ax.l("TeaLog", "", th);
    }
}
