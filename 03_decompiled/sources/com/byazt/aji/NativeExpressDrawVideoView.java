package com.byazt.aji;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.iv.tp;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 2071})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NativeExpressDrawVideoView extends NativeExpressVideoView {
    public int p;

    public NativeExpressDrawVideoView(Context context, zw zwVar, com.byazt.cy.ix ixVar, String str) {
        super(context, zwVar, ixVar, str);
        this.p = getResources().getConfiguration().orientation;
    }

    private void i() {
        int i = getResources().getConfiguration().orientation;
        if (this.p != i) {
            this.p = i;
            tp.st(this, new tp.st() { // from class: com.byazt.aji.NativeExpressDrawVideoView.1
                @Override // com.byazt.iv.tp.st
                public void st(View view) {
                    int width = NativeExpressDrawVideoView.this.getWidth();
                    int height = NativeExpressDrawVideoView.this.getHeight();
                    NativeExpressDrawVideoView nativeExpressDrawVideoView = NativeExpressDrawVideoView.this;
                    nativeExpressDrawVideoView.st(nativeExpressDrawVideoView.ax, width, height);
                    View findViewById = NativeExpressDrawVideoView.this.ax.findViewById(2114387714);
                    NativeExpressDrawVideoView.this.st(findViewById, width, height);
                    if (findViewById != null) {
                        findViewById.requestLayout();
                    }
                    NativeExpressDrawVideoView nativeExpressDrawVideoView2 = NativeExpressDrawVideoView.this;
                    nativeExpressDrawVideoView2.st(nativeExpressDrawVideoView2.getWebView(), width, height);
                    ExpressVideoView expressVideoView = NativeExpressDrawVideoView.this.v;
                    if (expressVideoView != null) {
                        expressVideoView.st(width, height);
                    }
                }
            });
        }
    }

    @Override // com.byazt.aji.NativeExpressVideoView, com.byazt.aji.NativeExpressView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i();
    }

    @Override // com.byazt.aji.NativeExpressView, android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        i();
    }

    @Override // com.byazt.aji.NativeExpressVideoView
    public ExpressVideoView st(Context context, zw zwVar, String str) {
        return new ExpressVideoView(context, zwVar, str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }
}
