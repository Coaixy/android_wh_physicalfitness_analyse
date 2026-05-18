package com.byazt.zc;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements com.byazt.ad.ix {
    public static ix st;

    private ix() {
    }

    @Override // com.byazt.ad.ix
    public String ix() {
        return "AdEventCollector";
    }

    @Override // com.byazt.ad.ix
    public void st(String str, String str2) {
    }

    public static synchronized ix st() {
        ix ixVar;
        synchronized (ix.class) {
            try {
                if (st == null) {
                    st = new ix();
                }
                ixVar = st;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ixVar;
    }

    @Override // com.byazt.ad.ix
    public String st(String str) {
        return "";
    }
}
