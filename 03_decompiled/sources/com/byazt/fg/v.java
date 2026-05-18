package com.byazt.fg;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.HandLongPressView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v implements mi {
    public HandLongPressView st;

    public v(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        this.st = new HandLongPressView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.byazt.qh.dm.st(context, 180.0f), (int) com.byazt.qh.dm.st(context, 180.0f));
        layoutParams.gravity = 17;
        this.st.setLayoutParams(layoutParams);
        this.st.setGuideText(miVar.ja());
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
