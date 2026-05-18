package com.byazt.mq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.pm.l implements Runnable {
    public final Runnable k;

    public l(Runnable runnable) {
        super(runnable);
        this.k = runnable;
        ix(false);
        st(false);
    }

    @Override // com.byazt.pm.l, java.lang.Runnable
    public void run() {
        this.k.run();
    }
}
