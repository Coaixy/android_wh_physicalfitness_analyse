package com.byazt.zp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1658})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ClickSlideUpView2 extends SlideUpView {
    public int eb;
    public ImageView ix;
    public ImageView k;
    public ImageView l;
    public AnimatorSet re;
    public TextView st;

    public ClickSlideUpView2(Context context) {
        super(context);
        this.re = new AnimatorSet();
        ix(context);
    }

    private void ix(Context context) {
        addView(com.byazt.ky.st.ix(context));
        this.ix = (ImageView) findViewById(2097610751);
        this.l = (ImageView) findViewById(2097610750);
        this.k = (ImageView) findViewById(2097610749);
        this.st = (TextView) findViewById(2097610748);
    }

    private void k() {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofInt.setRepeatCount(-1);
        ofInt.start();
    }

    public float getAlphaColor() {
        return this.eb;
    }

    public void setAlphaColor(int i) {
        if (i < 0 || i > 60) {
            return;
        }
        int i2 = i + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        ImageView imageView = this.k;
        int rgb = Color.rgb(i2, i2, i2);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(rgb, mode);
        int i3 = ((i + 20) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.l.setColorFilter(Color.rgb(i3, i3, i3), mode);
        int i4 = ((i + 40) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.ix.setColorFilter(Color.rgb(i4, i4, i4), mode);
    }

    public void setButtonText(String str) {
        if (this.st == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.st.setText(str);
    }

    @Override // com.byazt.zp.SlideUpView
    public void st(Context context) {
    }

    @Override // com.byazt.zp.SlideUpView
    public void st() {
        k();
    }

    @Override // com.byazt.zp.SlideUpView
    public void ix() {
        this.re.cancel();
    }
}
