package com.byazt.ka;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.byazt.hd.i;
import com.byazt.od.st;

@st(st = {0, 1, 160, 1883})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTRatingBar extends LinearLayout {
    public Drawable dm;
    public float eb;
    public int ix;
    public float k;
    public int l;
    public Drawable lg;
    public Drawable mi;
    public float re;
    public int st;

    public TTRatingBar(Context context) {
        super(context);
        this.st = 5;
        this.ix = 0;
        this.l = 0;
        st(context);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(Math.round(this.k), Math.round(this.eb)));
        imageView.setPadding(0, 0, Math.round(this.re), 0);
        return imageView;
    }

    private void st(Context context) {
        setOrientation(0);
        this.mi = i.l(context, "tt_star_empty_bg");
        this.dm = i.l(context, "tt_star_full_bg");
        this.lg = i.l(context, "tt_star_empty_bg");
        this.k = st(context, 15.0f);
        this.eb = st(context, 15.0f);
        this.re = st(context, 5.0f);
    }

    public Drawable getStarEmptyDrawable() {
        return this.mi;
    }

    public int getStarEmptyNum() {
        return this.l;
    }

    public Drawable getStarFillDrawable() {
        return this.dm;
    }

    public int getStarFillNum() {
        return this.st;
    }

    public Drawable getStarHalfDrawable() {
        return this.lg;
    }

    public int getStarHalfNum() {
        return this.ix;
    }

    public float getStarImageHeight() {
        return this.eb;
    }

    public float getStarImagePadding() {
        return this.re;
    }

    public float getStarImageWidth() {
        return this.k;
    }

    public void setStarEmptyDrawable(Drawable drawable) {
        this.mi = drawable;
    }

    public void setStarEmptyNum(int i) {
        this.l = i;
    }

    public void setStarFillDrawable(Drawable drawable) {
        this.dm = drawable;
    }

    public void setStarFillNum(int i) {
        this.st = i;
    }

    public void setStarHalfDrawable(Drawable drawable) {
        this.lg = drawable;
    }

    public void setStarHalfNum(int i) {
        this.ix = i;
    }

    public void setStarImageHeight(float f) {
        this.eb = f;
    }

    public void setStarImagePadding(float f) {
        this.re = f;
    }

    public void setStarImageWidth(float f) {
        this.k = f;
    }

    private int st(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void st() {
        removeAllViews();
        for (int i = 0; i < getStarFillNum(); i++) {
            ImageView starImageView = getStarImageView();
            starImageView.setImageDrawable(getStarFillDrawable());
            addView(starImageView);
        }
        for (int i2 = 0; i2 < getStarHalfNum(); i2++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setImageDrawable(getStarHalfDrawable());
            addView(starImageView2);
        }
        for (int i3 = 0; i3 < getStarEmptyNum(); i3++) {
            ImageView starImageView3 = getStarImageView();
            starImageView3.setImageDrawable(getStarEmptyDrawable());
            addView(starImageView3);
        }
    }
}
