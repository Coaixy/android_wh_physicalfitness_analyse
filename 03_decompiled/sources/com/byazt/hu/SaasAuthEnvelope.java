package com.byazt.hu;

import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.od.st;
import com.byazt.pv.l;
import com.byazt.va.ix;

@st(st = {0, 1, 414, 415})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SaasAuthEnvelope extends RelativeLayout {
    public ImageView ix;
    public ImageView l;
    public AnimationSet st;

    public SaasAuthEnvelope(@NonNull Context context) {
        super(context);
        st(context);
        setVisibility(8);
    }

    private void st(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setId(2114387464);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        addView(linearLayout);
        this.l = new ImageView(context);
        try {
            ix.st(l.st("saas_red_envelope.webp")).to(this.l);
        } catch (Error unused) {
        }
        linearLayout.addView(this.l, new LinearLayout.LayoutParams(-2, -2));
        ImageView imageView = new ImageView(context);
        this.ix = imageView;
        try {
            imageView.setImageResource(i.eb(context, "tt_saas_close"));
        } catch (Error unused2) {
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = tp.l(context, 25.0f);
        linearLayout.addView(this.ix, layoutParams2);
    }

    public void ix() {
        AnimationSet animationSet = this.st;
        if (animationSet != null) {
            animationSet.cancel();
            this.st = null;
        }
        setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ix();
    }

    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.ix;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void st() {
        setVisibility(0);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(800L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
        alphaAnimation.setDuration(800L);
        AnimationSet animationSet = new AnimationSet(true);
        this.st = animationSet;
        animationSet.addAnimation(alphaAnimation);
        this.st.addAnimation(scaleAnimation);
        startAnimation(this.st);
    }
}
