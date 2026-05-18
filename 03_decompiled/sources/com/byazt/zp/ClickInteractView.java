package com.byazt.zp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.hd.i;
import com.byazt.qh.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 738})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ClickInteractView extends FrameLayout {
    public AnimatorSet ix;
    public ImageView st;

    public ClickInteractView(Context context) {
        super(context);
        l();
        k();
    }

    private void k() {
        this.ix = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.st, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        ofFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.st, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        ofFloat2.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.ix.playTogether(ofFloat, ofFloat2);
    }

    private void l() {
        ImageView imageView = new ImageView(getContext());
        this.st = imageView;
        imageView.setImageResource(i.eb(getContext(), "tt_white_hand"));
        int st = (int) dm.st(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(st, st);
        layoutParams.gravity = 17;
        addView(this.st, layoutParams);
    }

    public void ix() {
        AnimatorSet animatorSet = this.ix;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void st() {
        AnimatorSet animatorSet = this.ix;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }
}
