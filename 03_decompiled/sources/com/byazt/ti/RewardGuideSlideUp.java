package com.byazt.ti;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 1185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RewardGuideSlideUp extends RelativeLayout {
    public final AnimatorSet eb;
    public ImageView ix;
    public AnimatorSet k;
    public ImageView l;
    public final AnimatorSet mi;
    public final AnimatorSet re;
    public ImageView st;

    public RewardGuideSlideUp(Context context) {
        super(context);
        this.eb = new AnimatorSet();
        this.re = new AnimatorSet();
        this.mi = new AnimatorSet();
        st(context);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.k;
    }

    public void ix() {
        try {
            AnimatorSet animatorSet = this.k;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.re;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.eb;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.mi;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable th) {
            ax.l(th.getMessage());
        }
    }

    private void st(Context context) {
        if (context == null) {
            context = jf.getContext();
        }
        addView(com.byazt.jm.eb.v(context));
        this.st = (ImageView) findViewById(2114387644);
        this.ix = (ImageView) findViewById(2114387939);
        this.l = (ImageView) findViewById(2114387639);
    }

    public void st() {
        this.k = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.st, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.st, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.st, "translationY", 0.0f, tp.l(getContext(), -110.0f));
        ofFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, tp.l(getContext(), 110.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ti.RewardGuideSlideUp.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) RewardGuideSlideUp.this.ix.getLayoutParams();
                layoutParams.height = num.intValue();
                RewardGuideSlideUp.this.ix.setLayoutParams(layoutParams);
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.ix, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.ix, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.l, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.l, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.l, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.l, "translationY", 0.0f, tp.l(getContext(), -110.0f));
        ofFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.eb.setDuration(50L);
        this.mi.setDuration(3000L);
        this.re.setDuration(50L);
        this.eb.playTogether(ofFloat2, ofFloat7, ofFloat5);
        this.re.playTogether(ofFloat, ofFloat6, ofFloat8, ofFloat9, ofFloat4);
        this.mi.playTogether(ofFloat3, ofInt, ofFloat10);
        this.k.playSequentially(this.re, this.mi, this.eb);
    }
}
