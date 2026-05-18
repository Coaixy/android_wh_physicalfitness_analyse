package com.byazt.ie;

import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.tmb.iy;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPENED_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static boolean st(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        return st(zwVar.ps());
    }

    public static boolean st(iy iyVar) {
        if (iyVar == null) {
            return false;
        }
        String ix = iyVar.ix();
        if (TextUtils.isEmpty(ix)) {
            return false;
        }
        return ix.startsWith("snssdk2329") || ix.startsWith("snssdk1128");
    }

    public static boolean st(String str) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("snssdk1128")) {
            return uh.ix("com.ss.android.ugc.aweme");
        }
        if (str.startsWith("snssdk2329")) {
            return uh.ix("com.ss.android.ugc.aweme.lite");
        }
        return false;
    }
}
