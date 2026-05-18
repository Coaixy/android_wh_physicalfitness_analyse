package com.byazt.fq;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;

@com.byazt.od.st(st = {0, 1, 268, 909})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SlideUpView extends RelativeLayout {
    public AnimatorSet dm;
    public AnimatorSet eb;
    public ImageView ix;
    public ImageView k;
    public ImageView l;
    public AnimatorSet mi;
    public AnimatorSet re;
    public ImageView st;

    public SlideUpView(Context context) {
        super(context);
        ix(context);
    }

    private void ix(Context context) {
        if (context == null) {
            context = jf.getContext();
        }
        View st = st(context);
        if (st == null) {
            return;
        }
        addView(st);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.eb;
    }

    private View st(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout.setGravity(16);
        relativeLayout.setClipChildren(false);
        relativeLayout.setLayoutParams(layoutParams);
        ImageView imageView = new ImageView(context);
        this.l = imageView;
        imageView.setId(2114387639);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        layoutParams2.addRule(14);
        layoutParams2.addRule(8, 2114387761);
        layoutParams2.bottomMargin = tp.l(context, -24.0f);
        i.st(context, "tt_splash_slide_up_circle", (View) this.l);
        this.l.setAlpha(0.0f);
        this.l.setLayoutParams(layoutParams2);
        relativeLayout.addView(this.l);
        ImageView imageView2 = new ImageView(context);
        this.ix = imageView2;
        imageView2.setId(2114387939);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()));
        layoutParams3.addRule(14);
        layoutParams3.addRule(1, 2114387761);
        layoutParams3.addRule(8, 2114387761);
        i.st(context, "tt_splash_slide_up_bg", (View) this.ix);
        layoutParams3.leftMargin = tp.l(context, -7.0f);
        this.ix.setLayoutParams(layoutParams3);
        relativeLayout.addView(this.ix);
        ImageView imageView3 = new ImageView(context);
        this.st = imageView3;
        imageView3.setId(2114387644);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 91.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 68.0f, resources.getDisplayMetrics()));
        layoutParams4.addRule(14);
        layoutParams4.addRule(1, 2114387761);
        layoutParams4.addRule(8, 2114387761);
        i.st(context, "tt_splash_slide_up_finger", (View) this.st);
        layoutParams4.leftMargin = tp.l(context, -7.0f);
        layoutParams4.bottomMargin = tp.l(context, -20.0f);
        this.st.setAlpha(0.0f);
        this.st.setLayoutParams(layoutParams4);
        relativeLayout.addView(this.st);
        ImageView imageView4 = new ImageView(context);
        this.k = imageView4;
        imageView4.setId(2114387761);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 124.0f, resources.getDisplayMetrics()));
        layoutParams5.addRule(14);
        i.st(context, "tt_splash_slide_up_arrow", (View) this.k);
        this.k.setLayoutParams(layoutParams5);
        relativeLayout.addView(this.k);
        return relativeLayout;
    }

    public void ix() {
        AnimatorSet animatorSet = this.eb;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.mi;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.re;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.dm;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
    }

    public void st() {
        this.re = new AnimatorSet();
        this.mi = new AnimatorSet();
        this.dm = new AnimatorSet();
        this.eb = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.st, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.st, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.st, "translationY", 0.0f, tp.l(getContext(), -110.0f));
        ofFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, tp.l(getContext(), 110.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.fq.SlideUpView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SlideUpView.this.ix.getLayoutParams();
                layoutParams.height = num.intValue();
                SlideUpView.this.ix.setLayoutParams(layoutParams);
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
        this.re.setDuration(50L);
        this.dm.setDuration(1500L);
        this.mi.setDuration(50L);
        this.re.playTogether(ofFloat2, ofFloat7, ofFloat5);
        this.mi.playTogether(ofFloat, ofFloat6, ofFloat8, ofFloat9, ofFloat4);
        this.dm.playTogether(ofFloat3, ofInt, ofFloat10);
        this.eb.playSequentially(this.mi, this.dm, this.re);
    }
}
