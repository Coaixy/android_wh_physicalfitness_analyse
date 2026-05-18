package com.byazt.zp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.byazt.qh.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1408})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ClickSlideUpView extends SlideUpView {
    public View ix;
    public AnimatorSet l;
    public TextView st;

    public ClickSlideUpView(Context context) {
        super(context);
        this.l = new AnimatorSet();
        ix(context);
    }

    private void ix(Context context) {
        View st = com.byazt.ky.st.st(context);
        this.ix = st;
        addView(st);
        setClipChildren(false);
        this.st = (TextView) findViewById(2097610748);
    }

    private void k() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ix, "translationY", 0.0f, dm.st(getContext(), -3.0f));
        ofFloat.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.ix, "alpha", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat2.setRepeatCount(-1);
        this.l.playTogether(ofFloat, ofFloat2);
        this.l.setDuration(1000L);
        this.l.start();
    }

    public void setButtonText(String str) {
        if (this.st == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.st.setText(str);
    }

    @Override // com.byazt.zp.SlideUpView
    public void st(Context context) {
    }

    @Override // com.byazt.zp.SlideUpView
    public void st() {
        k();
    }

    @Override // com.byazt.zp.SlideUpView
    public void ix() {
        this.l.cancel();
    }
}
