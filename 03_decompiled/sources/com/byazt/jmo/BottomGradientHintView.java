package com.byazt.jmo;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.qh.dm;

@com.byazt.od.st(st = {0, 1, 1181, 1182})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BottomGradientHintView extends LinearLayout {
    public AnimatorSet ix;
    public ImageView st;

    public BottomGradientHintView(Context context) {
        super(context);
        this.ix = new AnimatorSet();
        st(context);
    }

    private void l() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.st, "translationY", 0.0f, dm.st(getContext(), -3.0f));
        ofFloat.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.st, "alpha", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat2.setRepeatCount(-1);
        this.ix.playTogether(ofFloat, ofFloat2);
        this.ix.setDuration(1000L);
        this.ix.start();
    }

    private void st(Context context) {
        setLayoutParams(new LinearLayout.LayoutParams(-1, st(context, 80.0f)));
        setOrientation(1);
        setGravity(17);
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.parseColor("#cc000000")}));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText("向上滑动浏览更多");
        textView.setTextSize(14.0f);
        textView.setTextColor(-1);
        ImageView imageView = new ImageView(context);
        this.st = imageView;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        i.st(context, "tt_splash_slide_up_10", (View) this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(st(context, 8.0f), st(context, 8.0f));
        layoutParams.leftMargin = st(context, 10.0f);
        this.st.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        linearLayout.addView(this.st);
        addView(linearLayout);
    }

    public void ix() {
        AnimatorSet animatorSet = this.ix;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        this.ix.cancel();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ix();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 8) {
            ix();
        }
        super.setVisibility(i);
    }

    public void st() {
        l();
    }

    private int st(Context context, float f) {
        return tp.l(context, f);
    }
}
