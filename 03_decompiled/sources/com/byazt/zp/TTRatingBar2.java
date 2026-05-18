package com.byazt.zp;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.byazt.hd.i;
import com.byazt.pl.v;
import com.byazt.qh.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1058})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTRatingBar2 extends FrameLayout {
    public static final int lg = (v.ix("", 0.0f, true)[1] / 2) + 1;
    public static final int m = (v.ix("", 0.0f, true)[1] / 2) + 3;
    public float dm;
    public Drawable eb;
    public LinearLayout ix;
    public float k;
    public float l;
    public double mi;
    public Drawable re;
    public LinearLayout st;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.st = new LinearLayout(getContext());
        this.ix = new LinearLayout(getContext());
        this.st.setOrientation(0);
        this.st.setGravity(GravityCompat.START);
        this.ix.setOrientation(0);
        this.ix.setGravity(GravityCompat.START);
        this.eb = i.l(context, "tt_star_thick");
        this.re = i.l(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.l, (int) this.k));
        imageView.setPadding(1, lg, 1, m);
        return imageView;
    }

    public Drawable getStarEmptyDrawable() {
        return this.eb;
    }

    public Drawable getStarFillDrawable() {
        return this.re;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.st.measure(i, i2);
        double d = this.mi;
        float f = this.l;
        this.ix.measure(View.MeasureSpec.makeMeasureSpec((int) ((((int) d) * f) + 1.0f + ((f - 2.0f) * (d - ((int) d)))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.st.getMeasuredHeight(), 1073741824));
        if (this.dm > 0.0f) {
            this.st.setPadding(0, ((int) (r7.getMeasuredHeight() - this.dm)) / 2, 0, 0);
            this.ix.setPadding(0, ((int) (this.st.getMeasuredHeight() - this.dm)) / 2, 0, 0);
        }
    }

    public void st(double d, int i, int i2, int i3) {
        float f = i2;
        this.l = (int) dm.l(getContext(), f);
        this.k = (int) dm.l(getContext(), f);
        this.mi = d;
        this.dm = i3;
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.ix.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.st.addView(starImageView2);
        }
        addView(this.st);
        addView(this.ix);
        requestLayout();
    }
}
