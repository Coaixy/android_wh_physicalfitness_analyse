package com.byazt.fg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.ClickSlideUpShakeView;
import com.byazt.zp.ShakeAnimationView;
import com.byazt.zp.ShakeClickView;
import com.byazt.zp.SlideUpView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends iy<ClickSlideUpShakeView> implements ek {
    public re(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar, com.byazt.ft.m mVar, boolean z, int i) {
        super(context, dynamicBaseWidget, miVar);
        this.ix = context;
        this.k = miVar;
        this.l = dynamicBaseWidget;
        st(mVar, miVar, z, i);
    }

    private void st(com.byazt.ft.m mVar, com.byazt.ft.mi miVar, boolean z, int i) {
        this.st = new ClickSlideUpShakeView(this.ix, mVar, z, i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.byazt.qh.dm.st(this.ix, 300.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.byazt.qh.dm.st(this.ix, miVar.oj() > 0 ? miVar.oj() : com.byazt.xf.k.st() ? 0 : 120);
        this.st.setLayoutParams(layoutParams);
        this.st.setClipChildren(false);
        this.st.setSlideText(this.k.ja());
        SlideUpView slideUpView = this.st;
        if (slideUpView instanceof ClickSlideUpShakeView) {
            ((ClickSlideUpShakeView) slideUpView).setShakeText(this.k.nh());
            final ShakeClickView shakeView = ((ClickSlideUpShakeView) this.st).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new ShakeAnimationView.st() { // from class: com.byazt.fg.re.1
                    @Override // com.byazt.zp.ShakeAnimationView.st
                    public void st(boolean z2) {
                        if (re.this.l.getDynamicClickListener() != null) {
                            re.this.l.getDynamicClickListener().st(z2, re.this);
                        }
                        shakeView.performClick();
                    }
                });
                shakeView.setOnClickListener((View.OnClickListener) this.l.getDynamicClickListener());
            }
        }
    }

    @Override // com.byazt.fg.ek
    public void eb() {
        if (this.st.getParent() != null) {
            ((ViewGroup) this.st.getParent()).setVisibility(8);
        }
    }

    @Override // com.byazt.fg.iy
    public void k() {
    }
}
