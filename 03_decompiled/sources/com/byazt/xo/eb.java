package com.byazt.xo;

import com.byazt.tmb.rt;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public static int eb = 2;
    public static int k = 1;
    public String dm;
    public com.byazt.yd.eb lg;
    public rt mi;
    public com.byazt.cy.ix re;

    public eb(com.byazt.cy.ix ixVar, rt rtVar, com.byazt.yd.eb ebVar) {
        this.re = ixVar;
        this.mi = rtVar;
        if (ixVar != null) {
            this.dm = ixVar.k();
        }
        this.lg = ebVar;
    }

    public rt eb() {
        return this.mi;
    }

    public com.byazt.cy.ix k() {
        return this.re;
    }

    public com.byazt.yd.eb mi() {
        return this.lg;
    }

    public String re() {
        return this.dm;
    }
}
