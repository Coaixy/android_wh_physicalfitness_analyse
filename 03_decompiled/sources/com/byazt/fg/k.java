package com.byazt.fg;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.ClickSlideUpView;
import com.byazt.zp.SlideUpView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends iy<ClickSlideUpView> {
    public k(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        super(context, dynamicBaseWidget, miVar);
        st(miVar);
    }

    private void st(com.byazt.ft.mi miVar) {
        this.st = new ClickSlideUpView(this.ix);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.byazt.qh.dm.st(this.ix, miVar.oj());
        this.st.setLayoutParams(layoutParams);
        this.st.setSlideText(this.k.ja());
        SlideUpView slideUpView = this.st;
        if (slideUpView instanceof ClickSlideUpView) {
            ((ClickSlideUpView) slideUpView).setButtonText(this.k.m());
        }
    }

    @Override // com.byazt.fg.iy, com.byazt.fg.mi
    public void ix() {
        this.st.ix();
    }

    @Override // com.byazt.fg.iy
    public void k() {
    }

    @Override // com.byazt.fg.iy, com.byazt.fg.mi
    public void st() {
        this.st.st();
    }
}
