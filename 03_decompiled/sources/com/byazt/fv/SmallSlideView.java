package com.byazt.fv;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.byazt.hd.i;
import com.byazt.iv.tp;

@com.byazt.od.st(st = {0, 1, 418, 945})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SmallSlideView extends RelativeLayout {
    public final ix ix;
    public ObjectAnimator k;
    public ObjectAnimator l;
    public final View st;

    @com.byazt.od.st(st = {0, 1, 418, 1569})
    public static class ix extends FrameLayout {
        public ix(Context context) {
            super(context);
            ImageView imageView = new ImageView(context);
            i.st(context, "tt_splash_slide_up_bg", (View) imageView);
            addView(imageView);
        }
    }

    @com.byazt.od.st(st = {0, 1, 418, 1604})
    public static class st extends FrameLayout {
        public st(Context context) {
            super(context);
            ImageView imageView = new ImageView(context);
            i.st(context, "tt_splash_slide_up_finger", imageView);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = tp.l(context, 38.0f);
            layoutParams.bottomMargin = tp.l(context, 10.0f);
            ImageView imageView2 = new ImageView(context);
            i.st(context, "tt_splash_slide_up_circle", imageView2);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            int l = tp.l(context, 30.0f);
            layoutParams2.setMargins(l, l, l, l);
            addView(imageView2, layoutParams2);
            addView(imageView, layoutParams);
        }
    }

    public SmallSlideView(Context context) {
        super(context);
        View stVar = new st(context);
        this.st = stVar;
        ix ixVar = new ix(context);
        this.ix = ixVar;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(tp.l(context, 10.0f), 0);
        layoutParams.setMargins(0, tp.l(context, 8.0f), 0, tp.l(context, 8.0f));
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        addView(ixVar, layoutParams);
        addView(stVar);
        setLayoutParams(new LinearLayout.LayoutParams(tp.l(context, 80.0f), tp.l(context, 80.0f)));
    }

    public void ix() {
        ObjectAnimator objectAnimator = this.l;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.k;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
    }

    public void st() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.st, "translationY", tp.l(getContext(), 30.0f), tp.l(getContext(), -20.0f));
        this.l = ofFloat;
        ofFloat.setDuration(800L);
        this.l.setRepeatCount(1);
        this.l.setRepeatMode(1);
        this.l.start();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.ix, "newHeight", tp.l(getContext(), 0.0f), tp.l(getContext(), 48.0f));
        this.k = ofInt;
        ofInt.setDuration(800L);
        this.k.setRepeatCount(1);
        this.k.setRepeatMode(1);
        this.k.start();
    }
}
