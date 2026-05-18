package com.byazt.fq;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.tmb.aa;

@com.byazt.od.st(st = {0, 1, 268, 1961})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class RockView extends LinearLayout {
    public TextView ix;
    public TextView l;
    public ImageView st;

    @com.byazt.od.st(st = {0, 1, 268, 1623})
    public static class st implements Interpolator {
        private st() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * (-2.0f)) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }
    }

    public RockView(Context context) {
        super(context);
        ix(context);
    }

    private void ix(Context context) {
        if (context == null) {
            context = jf.getContext();
        }
        View st2 = st(context);
        if (st2 == null) {
            return;
        }
        addView(st2);
    }

    private View st(Context context) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 110.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 110.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = 17;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        OvalShape ovalShape = new OvalShape();
        int l = tp.l(context, 120.0f);
        shapeDrawable.setShape(ovalShape);
        shapeDrawable.setIntrinsicHeight(l);
        shapeDrawable.setIntrinsicWidth(l);
        shapeDrawable.getPaint().setColor(Color.parseColor("#57000000"));
        linearLayout2.setBackground(shapeDrawable);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        this.st = imageView;
        imageView.setId(2114387566);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        Drawable l2 = i.l(context, "tt_splash_rock");
        if (l2 != null) {
            this.st.setImageDrawable(l2);
        } else {
            com.byazt.va.ix.st(com.byazt.pv.l.st("splash_rock.png")).to(this.st);
        }
        this.st.setLayoutParams(layoutParams3);
        linearLayout2.addView(this.st);
        TextView textView = new TextView(context);
        this.ix = textView;
        textView.setId(2114387564);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        this.ix.setSingleLine();
        this.ix.setText(i.st(context, "tt_splash_rock_top"));
        this.ix.setTextColor(-1);
        this.ix.setTextSize(14.0f);
        this.ix.setLayoutParams(layoutParams4);
        linearLayout2.addView(this.ix);
        TextView textView2 = new TextView(context);
        this.l = textView2;
        textView2.setId(2114387563);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 17;
        layoutParams5.topMargin = tp.l(context, 12.0f);
        this.l.setLayoutParams(layoutParams5);
        this.l.setText(i.st(context, "tt_splash_rock_desc"));
        this.l.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        this.l.setTextColor(-1);
        linearLayout.addView(this.l);
        return linearLayout;
    }

    public void st(aa aaVar) {
        setVisibility(0);
        setAlpha(0.0f);
        TextView textView = this.ix;
        if (textView != null) {
            textView.setText(aaVar.v());
            this.ix.setTextSize(2, aaVar.t().ix());
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setText(aaVar.ix());
            this.l.setTextSize(2, aaVar.sl().ix());
            this.l.setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    public void st() {
        if (this.st != null) {
            final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
            rotateAnimation.setInterpolator(new st());
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.fq.RockView.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RockView.this.postDelayed(new Runnable() { // from class: com.byazt.fq.RockView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            RockView.this.st.startAnimation(rotateAnimation);
                        }
                    }, 250L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            this.st.startAnimation(rotateAnimation);
        }
    }
}
