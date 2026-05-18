package com.byazt.fg;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.PressButtonInteractView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl implements mi {
    public PressButtonInteractView st;

    public sl(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        this.st = new PressButtonInteractView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicBaseWidget.getDynamicHeight(), dynamicBaseWidget.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.st.setLayoutParams(layoutParams);
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        this.st.ix();
    }

    @Override // com.byazt.fg.mi
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public PressButtonInteractView l() {
        return this.st;
    }

    @Override // com.byazt.fg.mi
    public void st() {
        this.st.st();
    }
}
