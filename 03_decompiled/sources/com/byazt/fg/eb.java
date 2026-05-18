package com.byazt.fg;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.ClickSlideUpView;
import com.byazt.zp.ClickSlideUpView2;
import com.byazt.zp.SlideUpView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends iy<ClickSlideUpView> {
    public eb(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        super(context, dynamicBaseWidget, miVar);
        st(miVar);
    }

    private void st(com.byazt.ft.mi miVar) {
        this.st = new ClickSlideUpView2(this.ix);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.st.setLayoutParams(layoutParams);
        SlideUpView slideUpView = this.st;
        if (slideUpView instanceof ClickSlideUpView2) {
            ((ClickSlideUpView2) slideUpView).setButtonText(this.k.ja());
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
