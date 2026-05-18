package com.byazt.nw;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.ft.mi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_VIDEO_DIFF_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_EXIT})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AnimationImageView extends ImageView implements ix {
    public float eb;
    public float ix;
    public float k;
    public float l;
    public mi re;
    public st st;

    public AnimationImageView(Context context) {
        super(context);
        this.st = new st();
    }

    public mi getBrickNativeValue() {
        return this.re;
    }

    @Override // com.byazt.nw.ix
    public float getMarqueeValue() {
        return this.k;
    }

    @Override // com.byazt.nw.ix
    public float getRippleValue() {
        return this.ix;
    }

    @Override // com.byazt.nw.ix
    public float getShineValue() {
        return this.l;
    }

    public float getStretchValue() {
        return this.eb;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        mi miVar;
        super.onDraw(canvas);
        this.st.st(canvas, this, this);
        if (getRippleValue() == 0.0f || (miVar = this.re) == null || miVar.ix() <= 0) {
            return;
        }
        ((ViewGroup) getParent()).setClipChildren(false);
        ((ViewGroup) getParent().getParent()).setClipChildren(false);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.st.st(this, i, i2);
    }

    public void setBrickNativeValue(mi miVar) {
        this.re = miVar;
    }

    public void setMarqueeValue(float f) {
        this.k = f;
        postInvalidate();
    }

    public void setRippleValue(float f) {
        this.ix = f;
        postInvalidate();
    }

    public void setShineValue(float f) {
        this.l = f;
        postInvalidate();
    }

    public void setStretchValue(float f) {
        this.eb = f;
        this.st.st(this, f);
    }
}
