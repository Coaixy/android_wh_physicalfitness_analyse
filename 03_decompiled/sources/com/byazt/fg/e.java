package com.byazt.fg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.SlideRightView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e implements mi {
    public Context ix;
    public com.byazt.ft.mi k;
    public DynamicBaseWidget l;
    public SlideRightView st;

    public e(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        this.ix = context;
        this.l = dynamicBaseWidget;
        this.k = miVar;
        k();
    }

    private void k() {
        this.st = new SlideRightView(this.ix);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.byazt.qh.dm.st(this.ix, 120.0f));
        layoutParams.gravity = 17;
        this.st.setLayoutParams(layoutParams);
        this.st.setClipChildren(false);
        this.st.setGuideText(this.k.ja());
        DynamicBaseWidget dynamicBaseWidget = this.l;
        if (dynamicBaseWidget != null) {
            this.st.setOnClickListener((View.OnClickListener) dynamicBaseWidget.getDynamicClickListener());
        }
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        SlideRightView slideRightView = this.st;
        if (slideRightView != null) {
            slideRightView.ix();
        }
    }

    @Override // com.byazt.fg.mi
    public ViewGroup l() {
        return this.st;
    }

    @Override // com.byazt.fg.mi
    public void st() {
        SlideRightView slideRightView = this.st;
        if (slideRightView != null) {
            slideRightView.st();
        }
    }
}
