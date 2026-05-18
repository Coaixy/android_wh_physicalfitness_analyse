package com.byazt.se;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 512, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class x {
    public static boolean st;

    public static String st(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof f ? ((f) th).st : 0);
        sb.append(com.alipay.sdk.util.f.d);
        return sb.toString();
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String substring = st ? str.substring(1, str.length() - 1) : "";
        String str2 = "{\"code\":1,\"__data\":" + str;
        if (substring.isEmpty()) {
            return str2 + com.alipay.sdk.util.f.d;
        }
        return str2 + "," + substring + com.alipay.sdk.util.f.d;
    }

    public static String st() {
        return "";
    }

    public static void st(boolean z) {
        st = z;
    }
}
