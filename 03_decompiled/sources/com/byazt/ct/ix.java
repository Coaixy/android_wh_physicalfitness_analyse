package com.byazt.ct;

import com.byazt.hv.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static boolean st;

    public static void st(boolean z) {
        st = z;
    }

    public static boolean st() {
        if (dm.iy().jz()) {
            return st;
        }
        return false;
    }
}
