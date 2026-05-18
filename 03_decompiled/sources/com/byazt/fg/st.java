package com.byazt.fg;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.BluePressInteractView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements mi {
    public BluePressInteractView st;

    public st(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        double d = miVar.d();
        d = d == 0.0d ? 1.0d : d;
        double o = miVar.o();
        int dynamicWidth = (int) (dynamicBaseWidget.getDynamicWidth() * 0.32d * d);
        int dynamicWidth2 = (int) (dynamicBaseWidget.getDynamicWidth() * 0.32d * (o != 0.0d ? o : 1.0d));
        this.st = new BluePressInteractView(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.byazt.qh.dm.st(context, miVar.au() - 7);
        layoutParams.leftMargin = (int) com.byazt.qh.dm.st(context, miVar.ds() - 3);
        this.st.setLayoutParams(layoutParams);
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        this.st.ix();
    }

    @Override // com.byazt.fg.mi
    public ViewGroup l() {
        return this.st;
    }

    @Override // com.byazt.fg.mi
    public void st() {
        this.st.st();
    }
}
