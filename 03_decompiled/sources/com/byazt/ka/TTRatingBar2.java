package com.byazt.ka;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.byazt.hd.i;
import com.byazt.od.st;

@st(st = {0, 1, 160, 1058})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTRatingBar2 extends FrameLayout {
    public int dm;
    public double eb;
    public LinearLayout ix;
    public int k;
    public int l;
    public int lg;
    public Drawable m;
    public int mi;
    public int re;
    public LinearLayout st;
    public Drawable v;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.st = new LinearLayout(getContext());
        this.ix = new LinearLayout(getContext());
        this.st.setOrientation(0);
        this.st.setGravity(GravityCompat.START);
        this.ix.setOrientation(0);
        this.ix.setGravity(GravityCompat.START);
        this.m = i.l(context, "tt_ratingbar_empty_star2");
        this.v = i.l(context, "tt_ratingbar_full_star2");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.l, this.k);
        layoutParams.leftMargin = this.re;
        layoutParams.topMargin = this.mi;
        layoutParams.rightMargin = this.dm;
        layoutParams.bottomMargin = this.lg;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public Drawable getEmptyStarDrawable() {
        return this.m;
    }

    public Drawable getFillStarDrawable() {
        return this.v;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.st.measure(i, i2);
        double floor = Math.floor(this.eb);
        int i3 = this.re;
        int i4 = this.dm + i3;
        this.ix.measure(View.MeasureSpec.makeMeasureSpec((int) (((i4 + r2) * floor) + i3 + ((this.eb - floor) * this.l)), 1073741824), View.MeasureSpec.makeMeasureSpec(this.st.getMeasuredHeight(), 1073741824));
    }

    public void setRating(double d) {
        this.eb = d;
    }

    public void st(int i, int i2) {
        this.l = i2;
        this.k = i;
    }

    public void st() {
        removeAllViews();
        for (int i = 0; i < 5; i++) {
            ImageView starImageView = getStarImageView();
            starImageView.setImageDrawable(getFillStarDrawable());
            this.ix.addView(starImageView);
        }
        for (int i2 = 0; i2 < 5; i2++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setImageDrawable(getEmptyStarDrawable());
            this.st.addView(starImageView2);
        }
        addView(this.st);
        addView(this.ix);
        requestLayout();
    }

    public void st(int i, int i2, int i3, int i4) {
        this.re = i;
        this.mi = i2;
        this.dm = i3;
        this.lg = i4;
    }
}
