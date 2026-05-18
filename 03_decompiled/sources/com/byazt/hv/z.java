package com.byazt.hv;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.zjwh.android_wh_physicalfitness.config.Constant;

@com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class z {
    public static final int ix = 7421;
    public static final Boolean st = Boolean.TRUE;
    public static boolean l = false;
    public static int k = 7421;
    public static String eb = "7.4.2.1";
    public static int re = 999;
    public static boolean mi = true;
    public static String dm = "main";
    public static boolean lg = false;
    public static String m = "6.6.0.0";

    public static boolean dm() {
        return TextUtils.equals(UMModuleRegister.INNER, dm);
    }

    public static boolean eb() {
        return com.byazt.hi.ix.st().isTTVideoOk();
    }

    public static boolean ix() {
        return false;
    }

    public static boolean k() {
        return false;
    }

    public static boolean l() {
        return com.byazt.nf.re.ix();
    }

    public static String mi() {
        return st("com.byted.pangle", 7421);
    }

    public static String re() {
        StringBuilder sb = new StringBuilder();
        sb.append(dm);
        sb.append(st() ? "_plugin" : "");
        sb.append(lg ? "_open" : Constant.CLOSE);
        return sb.toString();
    }

    public static boolean st() {
        return true;
    }

    public static String st(String str, int i) {
        return "";
    }
}
