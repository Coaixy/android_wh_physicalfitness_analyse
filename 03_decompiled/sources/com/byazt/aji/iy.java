package com.byazt.aji;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iy {
    public float dm;
    public float ix;
    public float l;
    public float lg;
    public float m;
    public View st;
    public float v;
    public float k = 0.0f;
    public float eb = 0.0f;
    public float re = 0.0f;
    public float mi = 0.0f;
    public boolean sl = false;
    public boolean t = false;
    public boolean ax = false;
    public boolean ek = false;

    public iy(View view) {
        this.st = view;
    }

    public boolean ix(MotionEvent motionEvent) {
        this.ix = ((ViewGroup) this.st.getParent()).getWidth();
        this.l = ((ViewGroup) this.st.getParent()).getHeight();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                this.t = false;
                this.ax = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = x - this.k;
                float f2 = y - this.eb;
                this.dm = this.st.getLeft() + f;
                this.lg = this.st.getTop() + f2;
                this.m = this.st.getRight() + f;
                this.v = this.st.getBottom() + f2;
                if (this.dm < 0.0f) {
                    this.ax = true;
                    this.dm = 0.0f;
                    this.m = this.st.getWidth() + 0.0f;
                }
                float f3 = this.m;
                float f4 = this.ix;
                if (f3 > f4) {
                    this.t = true;
                    this.m = f4;
                    this.dm = f4 - this.st.getWidth();
                }
                if (this.lg < 0.0f) {
                    this.lg = 0.0f;
                    this.v = 0.0f + this.st.getHeight();
                }
                float f5 = this.v;
                float f6 = this.l;
                if (f5 > f6) {
                    this.v = f6;
                    this.lg = f6 - this.st.getHeight();
                }
                this.st.offsetLeftAndRight((int) f);
                this.st.offsetTopAndBottom((int) f2);
                if (this.ax) {
                    View view = this.st;
                    view.offsetLeftAndRight(-view.getLeft());
                }
                if (this.t) {
                    this.st.offsetLeftAndRight((int) (this.ix - r7.getRight()));
                }
            }
        } else {
            if (!this.ek) {
                return false;
            }
            if (((int) motionEvent.getRawX()) > this.ix / 2.0f) {
                this.sl = false;
                this.st.animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(this.ix - this.st.getWidth()).start();
                this.st.offsetLeftAndRight((int) (this.ix - r7.getRight()));
            } else {
                this.sl = true;
                this.st.animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(0.0f).start();
                View view2 = this.st;
                view2.offsetLeftAndRight(-view2.getLeft());
            }
            this.st.invalidate();
        }
        return true;
    }

    public boolean st(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.k = motionEvent.getX();
            this.eb = motionEvent.getY();
            return false;
        }
        if (action != 2) {
            return false;
        }
        this.re = motionEvent.getX();
        this.mi = motionEvent.getY();
        if (Math.abs(this.re - this.k) < 5.0f || Math.abs(this.mi - this.eb) < 5.0f) {
            this.ek = false;
            return false;
        }
        this.ek = true;
        return true;
    }
}
