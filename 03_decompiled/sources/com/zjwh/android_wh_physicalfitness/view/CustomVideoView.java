package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.VideoView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CustomVideoView extends VideoView {
    private int videoHeight;
    private int videoWidth;

    public CustomVideoView(Context context) {
        super(context);
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int defaultSize = View.getDefaultSize(this.videoWidth, widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(this.videoHeight, heightMeasureSpec);
        int i2 = this.videoWidth;
        if (i2 > 0 && (i = this.videoHeight) > 0) {
            if (i2 * defaultSize2 > defaultSize * i) {
                defaultSize2 = (i * defaultSize) / i2;
            } else if (i2 * defaultSize2 < defaultSize * i) {
                defaultSize = (i2 * defaultSize2) / i;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    public void setVideoHeight(int videoHeight) {
        this.videoHeight = videoHeight;
    }

    public void setVideoWidth(int videoWidth) {
        this.videoWidth = videoWidth;
    }

    public CustomVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public CustomVideoView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
