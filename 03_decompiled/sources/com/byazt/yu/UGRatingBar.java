package com.byazt.yu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.byazt.brl.dm;
import com.byazt.gnl.k;

@com.byazt.od.st(st = {0, 1, 693, 1763})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UGRatingBar extends FrameLayout {
    public k dm;
    public LinearLayout eb;
    public float ix;
    public float k;
    public double l;
    public Context mi;
    public LinearLayout re;
    public float st;

    public UGRatingBar(Context context) {
        super(context);
        this.mi = context;
        this.eb = new LinearLayout(context);
        this.re = new LinearLayout(context);
        this.eb.setOrientation(0);
        this.eb.setGravity(GravityCompat.START);
        this.re.setOrientation(0);
        this.re.setGravity(GravityCompat.START);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.st, (int) this.ix);
        float f = this.k;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.dm;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.dm;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.dm;
        if (kVar != null) {
            kVar.st(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.dm;
        if (kVar != null) {
            kVar.st(i, i2);
        }
        super.onMeasure(i, i2);
        this.eb.measure(i, i2);
        double floor = Math.floor(this.l);
        this.re.measure(View.MeasureSpec.makeMeasureSpec((int) (((r0 + r0 + r2) * floor) + this.k + ((this.l - floor) * this.st)), 1073741824), View.MeasureSpec.makeMeasureSpec(this.eb.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.dm;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.dm;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void st(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.eb.removeAllViews();
        this.re.removeAllViews();
        this.st = (int) dm.st(this.mi, f);
        this.ix = (int) dm.st(this.mi, f);
        this.l = d;
        this.k = i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(com.byazt.brl.k.ix(this.mi, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.re.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(com.byazt.brl.k.ix(this.mi, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i2);
            this.eb.addView(starImageView2);
        }
        addView(this.eb);
        addView(this.re);
        requestLayout();
    }

    public void st(k kVar) {
        this.dm = kVar;
    }
}
