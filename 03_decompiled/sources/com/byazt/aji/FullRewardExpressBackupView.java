package com.byazt.aji;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 2407})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class FullRewardExpressBackupView extends BackupView {
    public NativeExpressView ax;
    public FrameLayout ek;
    public View t;

    public FullRewardExpressBackupView(Context context) {
        super(context);
        this.st = context;
    }

    private void ix() {
        FrameLayout frameLayout = new FrameLayout(this.st);
        this.t = frameLayout;
        frameLayout.setId(2114387734);
        addView(this.t);
        FrameLayout frameLayout2 = (FrameLayout) this.t.findViewById(2114387734);
        this.ek = frameLayout2;
        frameLayout2.removeAllViews();
    }

    public FrameLayout getVideoContainer() {
        return this.ek;
    }

    public void st(zw zwVar, NativeExpressView nativeExpressView) {
        setBackgroundColor(-1);
        this.ix = zwVar;
        this.ax = nativeExpressView;
        if (uh.v(zwVar) == 7) {
            this.eb = "rewarded_video";
        } else {
            this.eb = "fullscreen_interstitial_ad";
        }
        st();
        this.ax.addView(this, new ViewGroup.LayoutParams(-2, -2));
    }

    private void st() {
        this.re = tp.l(this.st, this.ax.getExpectExpressWidth());
        this.mi = tp.l(this.st, this.ax.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.re, this.mi);
        }
        layoutParams.width = this.re;
        layoutParams.height = this.mi;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        ix();
    }

    @Override // com.byazt.aji.BackupView
    public void st(View view, int i, com.byazt.tmb.x xVar) {
        NativeExpressView nativeExpressView = this.ax;
        if (nativeExpressView != null) {
            nativeExpressView.st(view, i, xVar, -1);
        }
    }
}
