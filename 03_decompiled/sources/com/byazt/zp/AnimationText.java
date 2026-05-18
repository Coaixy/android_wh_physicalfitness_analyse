package com.byazt.zp;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.byazt.hd.ab;
import com.byazt.hd.i;
import com.byazt.pl.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1989})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AnimationText extends TextSwitcher implements ViewSwitcher.ViewFactory, ab.st {
    public Handler ax;
    public int dm;
    public Context eb;
    public List<String> ix;
    public final int k;
    public int l;
    public float lg;
    public int m;
    public int mi;
    public TextView re;
    public int sl;
    public Animation.AnimationListener st;
    public int t;
    public int v;

    public AnimationText(Context context, int i, float f, int i2, int i3) {
        super(context);
        this.ix = new ArrayList();
        this.l = 0;
        this.k = 1;
        this.ax = new ab(Looper.getMainLooper(), this);
        this.st = new Animation.AnimationListener() { // from class: com.byazt.zp.AnimationText.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (AnimationText.this.re != null) {
                    AnimationText.this.re.setText("");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.eb = context;
        this.dm = i;
        this.lg = f;
        this.m = i2;
        this.t = i3;
        l();
    }

    private void l() {
        setFactory(this);
    }

    public void ix() {
        List<String> list = this.ix;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i = this.l;
        this.l = i + 1;
        this.v = i;
        setText(this.ix.get(i));
        if (this.l > this.ix.size() - 1) {
            this.l = 0;
        }
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.re = textView;
        textView.setTextColor(this.dm);
        this.re.setTextSize(this.lg);
        this.re.setMaxLines(this.m);
        this.re.setTextAlignment(this.t);
        return this.re;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ax.sendEmptyMessageDelayed(1, this.mi);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.ax.removeMessages(1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(v.ix(this.ix.get(this.v), this.lg, false)[0], 1073741824), i);
        } catch (Exception unused) {
            super.onMeasure(i, i2);
        }
    }

    public void setAnimationDuration(int i) {
        this.mi = i;
    }

    public void setAnimationText(List<String> list) {
        this.ix = list;
    }

    public void setAnimationType(int i) {
        this.sl = i;
    }

    public void setMaxLines(int i) {
        this.m = i;
    }

    public void setTextColor(int i) {
        this.dm = i;
    }

    public void setTextSize(float f) {
        this.lg = f;
    }

    public void st() {
        int i = this.sl;
        if (i == 1) {
            setInAnimation(getContext(), i.v(this.eb, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), i.v(this.eb, "tt_text_animation_y_out"));
        } else if (i == 0) {
            setInAnimation(getContext(), i.v(this.eb, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), i.v(this.eb, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.st);
            getOutAnimation().setAnimationListener(this.st);
        }
        this.ax.sendEmptyMessage(1);
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what != 1) {
            return;
        }
        ix();
        this.ax.sendEmptyMessageDelayed(1, this.mi);
    }
}
