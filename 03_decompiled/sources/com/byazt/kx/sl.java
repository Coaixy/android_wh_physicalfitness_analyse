package com.byazt.kx;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 97, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements l {
    public final boolean eb;
    public final com.byazt.fu.ix ix;
    public final com.byazt.fu.sl k;
    public final com.byazt.fu.ix l;
    public final String st;

    public sl(String str, com.byazt.fu.ix ixVar, com.byazt.fu.ix ixVar2, com.byazt.fu.sl slVar, boolean z) {
        this.st = str;
        this.ix = ixVar;
        this.l = ixVar2;
        this.k = slVar;
        this.eb = z;
    }

    public boolean eb() {
        return this.eb;
    }

    public com.byazt.fu.ix ix() {
        return this.ix;
    }

    public com.byazt.fu.sl k() {
        return this.k;
    }

    public com.byazt.fu.ix l() {
        return this.l;
    }

    public String st() {
        return this.st;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.e(dmVar, lVar, this);
    }
}
