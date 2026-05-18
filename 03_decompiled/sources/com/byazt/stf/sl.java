package com.byazt.stf;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 314, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl {
    public static volatile com.byazt.juy.t ix;
    public static volatile com.byazt.juy.t st;

    public static com.byazt.juy.t st(boolean z) {
        if (z && com.byazt.juy.l.b()) {
            if (ix == null) {
                synchronized (sl.class) {
                    try {
                        if (ix == null) {
                            ix = com.byazt.juy.l.a().ix();
                        }
                    } finally {
                    }
                }
            }
            return ix;
        }
        if (st == null) {
            synchronized (sl.class) {
                try {
                    if (st == null) {
                        st = new e();
                    }
                } finally {
                }
            }
        }
        return st;
    }
}
