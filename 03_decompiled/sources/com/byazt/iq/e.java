package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class e {
    public static long ix;
    public static ek st;

    private e() {
    }

    public static ek st() {
        synchronized (e.class) {
            try {
                ek ekVar = st;
                if (ekVar == null) {
                    return new ek();
                }
                st = ekVar.re;
                ekVar.re = null;
                ix -= 8192;
                return ekVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void st(ek ekVar) {
        if (ekVar.re == null && ekVar.mi == null) {
            if (ekVar.k) {
                return;
            }
            synchronized (e.class) {
                try {
                    long j = ix;
                    if (j + 8192 > 65536) {
                        return;
                    }
                    ix = j + 8192;
                    ekVar.re = st;
                    ekVar.l = 0;
                    ekVar.ix = 0;
                    st = ekVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
