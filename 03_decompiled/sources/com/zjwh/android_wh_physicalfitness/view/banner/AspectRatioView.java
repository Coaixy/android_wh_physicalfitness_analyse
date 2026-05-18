package com.zjwh.android_wh_physicalfitness.view.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AspectRatioView extends FrameLayout {
    private boolean isHeightRatio;
    private float mAspectRatio;

    public AspectRatioView(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        float f = this.mAspectRatio;
        if (f != 0.0f) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (this.isHeightRatio ? size * f : size / f), 1073741824));
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setAspectRatio(float aspectRatio, boolean isHeightRatio) {
        this.mAspectRatio = aspectRatio;
        this.isHeightRatio = isHeightRatio;
        invalidate();
    }

    public AspectRatioView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public AspectRatioView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mAspectRatio = 0.0f;
        this.isHeightRatio = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.AspectRatioView, defStyle, 0);
        float f = obtainStyledAttributes.getFloat(R.styleable.AspectRatioView_aspectRatio, 1.0f);
        this.mAspectRatio = f;
        if (f != 0.0f) {
            obtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalArgumentException("You must specify an aspect ratio when using the AspectRatioView.");
    }
}
