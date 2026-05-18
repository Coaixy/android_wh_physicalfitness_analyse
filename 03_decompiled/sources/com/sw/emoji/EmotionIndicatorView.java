package com.sw.emoji;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class EmotionIndicatorView extends LinearLayout {
    private static final int MARGIN_LEFT = 7;
    protected Context mContext;
    protected Drawable mDrawableNormal;
    protected Drawable mDrawableSelect;
    protected ArrayList<ImageView> mImageViews;
    protected LinearLayout.LayoutParams mLeftLayoutParams;

    public EmotionIndicatorView(Context context) {
        super(context);
        init(context, null);
    }

    private int dip2px(float dipValue) {
        return (int) ((dipValue * this.mContext.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void init(Context context, AttributeSet attrs) {
        this.mContext = context;
        setOrientation(0);
        if (attrs != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.EmoticonsIndicatorView, 0, 0);
            try {
                this.mDrawableSelect = obtainStyledAttributes.getDrawable(R.styleable.EmoticonsIndicatorView_bmpSelect);
                this.mDrawableNormal = obtainStyledAttributes.getDrawable(R.styleable.EmoticonsIndicatorView_bmpNormal);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        if (this.mDrawableNormal == null) {
            this.mDrawableNormal = ContextCompat.getDrawable(context, R.drawable.shape_oval_indicator_normal);
        }
        if (this.mDrawableSelect == null) {
            this.mDrawableSelect = ContextCompat.getDrawable(context, R.drawable.shape_oval_indicator_selected);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.mLeftLayoutParams = layoutParams;
        layoutParams.leftMargin = dip2px(7.0f);
    }

    public void playTo(int oldPosition, int position) {
        if (oldPosition == position) {
            return;
        }
        this.mImageViews.get(oldPosition).setImageDrawable(this.mDrawableNormal);
        this.mImageViews.get(position).setImageDrawable(this.mDrawableSelect);
    }

    public void updateIndicatorCount(int count) {
        if (this.mImageViews == null) {
            this.mImageViews = new ArrayList<>();
        }
        if (count > this.mImageViews.size()) {
            int i = 0;
            while (i < count) {
                ImageView imageView = new ImageView(this.mContext);
                imageView.setImageDrawable(i == 0 ? this.mDrawableSelect : this.mDrawableNormal);
                if (i == 0) {
                    addView(imageView);
                } else {
                    addView(imageView, this.mLeftLayoutParams);
                }
                this.mImageViews.add(imageView);
                i++;
            }
        }
    }

    public EmotionIndicatorView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    public EmotionIndicatorView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }
}
