package com.byazt.xo;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    public long dm;
    public boolean eb;
    public com.byazt.tmb.st k;
    public long lg;
    public long mi;
    public long re;

    public re(com.byazt.tmb.st stVar, boolean z) {
        this.k = stVar;
        if (stVar != null && stVar.ix() != null && !this.k.ix().isEmpty()) {
            this.ix = this.k.ix().get(0);
        }
        this.eb = z;
    }

    public long dm() {
        return this.dm;
    }

    public boolean eb() {
        return this.eb;
    }

    public void ix(long j) {
        this.re = j;
    }

    public com.byazt.tmb.st k() {
        return this.k;
    }

    public void l(long j) {
        this.mi = j;
    }

    public long lg() {
        return this.lg;
    }

    public long mi() {
        return this.mi;
    }

    public long re() {
        return this.re;
    }

    public void eb(long j) {
        this.lg = j;
    }

    public void k(long j) {
        this.dm = j;
    }
}
