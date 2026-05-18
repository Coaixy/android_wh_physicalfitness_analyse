package com.byazt.cm;

import android.text.TextUtils;
import com.byazt.ys.mp;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tianmu.http.constant.HttpConstant;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static String ix;
    public static String st;

    private static String eb() {
        String re = re();
        return !TextUtils.isEmpty(re) ? re : "https://gromore.pangolin-sdk-toutiao.com";
    }

    public static String ix() {
        return mp.st(HttpConstant.HTTPS + ix.ix().sl());
    }

    public static String k() {
        return mp.st(eb() + "/api/ad/union/mediation/reward_video/reward/");
    }

    public static String l() {
        return mp.st(eb() + "/api/ad/union/mediation/exchange/");
    }

    private static String re() {
        String ix2 = com.byazt.wp.st.st().ix("server_dist_host");
        if (TextUtils.isEmpty(ix2)) {
            return null;
        }
        if (TextUtils.equals(ix2, st) && !TextUtils.isEmpty(ix)) {
            return ix;
        }
        st = ix2;
        ix = null;
        if (!TextUtils.isEmpty(ix2)) {
            ix = com.byazt.ys.st.ix(st, com.byazt.ys.ix.st());
        }
        if (TextUtils.isEmpty(ix)) {
            return null;
        }
        String str = HttpConstant.HTTPS + ix;
        ix = str;
        return str;
    }

    public static String st() {
        return mp.st(eb() + "/api/ad/union/mediation/config/");
    }
}
