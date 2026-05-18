package com.byazt.xo;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public int dm = 1;
    public re eb;
    public dm k;
    public int lg;
    public com.byazt.cy.ix m;
    public String mi;
    public Context re;
    public boolean sl;
    public boolean v;

    public l(Context context, String str, re reVar, dm dmVar, com.byazt.cy.ix ixVar, boolean z) {
        this.re = context;
        this.mi = str;
        this.eb = reVar;
        this.v = reVar.eb();
        this.ix = reVar.ix();
        this.k = dmVar;
        this.m = ixVar;
        this.sl = z;
    }

    public int dm() {
        return this.lg;
    }

    public dm eb() {
        return this.k;
    }

    public Context getContext() {
        return this.re;
    }

    public re k() {
        return this.eb;
    }

    public boolean lg() {
        return this.v;
    }

    public com.byazt.cy.ix mi() {
        return this.m;
    }

    public String re() {
        return this.mi;
    }
}
