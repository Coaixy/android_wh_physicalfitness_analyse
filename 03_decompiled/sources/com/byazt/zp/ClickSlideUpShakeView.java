package com.byazt.zp;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.byazt.ft.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 2078})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ClickSlideUpShakeView extends SlideUpView {
    public ShakeClickView st;

    public ClickSlideUpShakeView(Context context, m mVar, boolean z, int i) {
        super(context);
        st(context, mVar, z, i);
    }

    private void st(Context context, m mVar, boolean z, int i) {
        ShakeClickView shakeClickView = new ShakeClickView(context, com.byazt.ky.st.l(context), mVar, z, i);
        this.st = shakeClickView;
        addView(shakeClickView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.st.setLayoutParams(layoutParams);
    }

    public ShakeClickView getShakeView() {
        return this.st;
    }

    public void setShakeText(String str) {
        if (this.st == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.st.setShakeText("");
        } else {
            this.st.setShakeText(str);
        }
    }
}
