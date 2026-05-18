package com.byazt.iv;

import com.byazt.tmb.ja;
import com.byazt.tmb.sp;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 111, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class x {
    private static int dm(com.byazt.tmb.zw zwVar) {
        if (com.byazt.tmb.q.st(zwVar)) {
            return 3;
        }
        return sp.st(zwVar) ? 4 : 0;
    }

    public static int eb(com.byazt.tmb.zw zwVar) {
        if (zwVar != null && dm(zwVar) == 3) {
            return com.byazt.tmb.q.v(zwVar);
        }
        return 0;
    }

    public static boolean ix(com.byazt.tmb.zw zwVar) {
        return (zwVar == null || dm(zwVar) == 0) ? false : true;
    }

    public static boolean k(com.byazt.tmb.zw zwVar) {
        return zwVar != null && dm(zwVar) == 4;
    }

    public static boolean l(com.byazt.tmb.zw zwVar) {
        if (zwVar == null || ja.st(zwVar) || dm(zwVar) != 3) {
            return false;
        }
        return com.byazt.tmb.q.st(zwVar);
    }

    public static boolean mi(com.byazt.tmb.zw zwVar) {
        return dm(zwVar) == 3;
    }

    public static int re(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return -1;
        }
        if (dm(zwVar) != 3) {
            return 0;
        }
        return com.byazt.tmb.q.sl(zwVar);
    }

    public static String st(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return "";
        }
        int dm = dm(zwVar);
        return dm != 3 ? dm != 4 ? "" : sp.eb(zwVar) : com.byazt.tmb.q.dm(zwVar);
    }
}
