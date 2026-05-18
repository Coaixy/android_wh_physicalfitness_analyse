package com.byazt.aji;

import android.content.Context;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class x extends c {
    public x(Context context, zw zwVar, com.byazt.cy.ix ixVar, int i) {
        super(context, zwVar, ixVar, i);
    }

    @Override // com.byazt.aji.c, com.byazt.aji.p
    public void st(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        this.k = "draw_ad";
        NativeExpressDrawVideoView nativeExpressDrawVideoView = new NativeExpressDrawVideoView(context, zwVar, ixVar, "draw_ad");
        ((p) this).st = nativeExpressDrawVideoView;
        st(nativeExpressDrawVideoView, this.l);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(boolean z) {
        NativeExpressView nativeExpressView = ((p) this).st;
        if (nativeExpressView != null) {
            ((NativeExpressVideoView) nativeExpressView).setCanInterruptVideoPlay(z);
        }
    }
}
