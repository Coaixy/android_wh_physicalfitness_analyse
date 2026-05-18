package com.byazt.zp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.hd.wy;
import com.byazt.qh.dm;
import com.byazt.qh.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1403})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CircleLongPressView extends FrameLayout {
    public RingProgressView eb;
    public ImageView ix;
    public TextView k;
    public ImageView l;
    public AnimatorSet re;
    public Context st;

    public CircleLongPressView(Context context) {
        super(context);
        this.re = new AnimatorSet();
        this.st = context;
        eb();
        re();
    }

    private void eb() {
        FrameLayout frameLayout = new FrameLayout(this.st);
        this.eb = new RingProgressView(this.st);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) dm.st(this.st, 95.0f), (int) dm.st(this.st, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.eb, layoutParams);
        this.ix = new ImageView(this.st);
        int st = wy.st(this.st, 60.0f);
        this.ix.setImageDrawable(lg.st(1, null, null, new int[]{st, st}, Integer.valueOf(wy.st(this.st, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) dm.st(this.st, 75.0f), (int) dm.st(this.st, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.ix, layoutParams2);
        this.l = new ImageView(this.st);
        int st2 = wy.st(this.st, 50.0f);
        this.l.setImageDrawable(lg.st(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{st2, st2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) dm.st(this.st, 63.0f), (int) dm.st(this.st, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.l, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.st);
        this.k = textView;
        textView.setTextColor(-1);
        this.k.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.k, layoutParams4);
    }

    private void re() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.l, "scaleX", 1.0f, 0.9f);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setRepeatMode(2);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.l, "scaleY", 1.0f, 0.9f);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.re.setDuration(800L);
        this.re.playTogether(ofFloat, ofFloat2);
    }

    public void ix() {
        this.re.cancel();
    }

    public void k() {
        this.eb.ix();
        this.eb.l();
    }

    public void l() {
        this.eb.st();
    }

    public void setGuideText(String str) {
        this.k.setText(str);
    }

    public void st() {
        this.re.start();
    }
}
