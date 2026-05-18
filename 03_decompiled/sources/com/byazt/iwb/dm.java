package com.byazt.iwb;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements mi {
    public float eb;
    public float ix;
    public float k;
    public float l;
    public float re;
    public View st;

    public dm(View view) {
        this.st = view;
    }

    public void eb(float f) {
        this.re = f;
        this.st.postInvalidate();
    }

    @Override // com.byazt.iwb.mi
    public float getRipple() {
        return this.l;
    }

    @Override // com.byazt.iwb.mi
    public float getRubIn() {
        return this.re;
    }

    @Override // com.byazt.iwb.mi
    public float getShine() {
        return this.k;
    }

    @Override // com.byazt.iwb.mi
    public float getStretch() {
        return this.eb;
    }

    public void ix(float f) {
        View view = this.st;
        if (view == null) {
            return;
        }
        this.l = f;
        view.postInvalidate();
    }

    public void k(float f) {
        this.eb = f;
        this.st.postInvalidate();
    }

    public void l(float f) {
        View view = this.st;
        if (view == null) {
            return;
        }
        this.k = f;
        view.postInvalidate();
    }

    public void st(float f) {
        View view = this.st;
        if (view == null) {
            return;
        }
        this.ix = f;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    public float st() {
        return this.ix;
    }

    public void st(int i) {
        View view = this.st;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i);
        }
    }
}
