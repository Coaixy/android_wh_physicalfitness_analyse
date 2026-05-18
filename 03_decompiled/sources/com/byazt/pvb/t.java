package com.byazt.pvb;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.byazt.pvb.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {
    public int eb;
    public st ix;
    public View k;
    public AnimatorSet l = new AnimatorSet();
    public String mi;
    public int re;
    public Paint st;

    public t(View view, st stVar) {
        this.k = view;
        this.ix = stVar;
        Paint paint = new Paint();
        this.st = paint;
        paint.setAntiAlias(true);
    }

    public void ix() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void st() {
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        List<st.C0252st> l = this.ix.l();
        if (l == null || l.size() <= 0) {
            return;
        }
        for (st.C0252st c0252st : l) {
            if (c0252st != null) {
                objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0252st.st());
                if (TextUtils.equals(c0252st.getType(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0252st.getType(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0252st.getType());
                }
                objectAnimator.setStartDelay(c0252st.k());
                objectAnimator.setTarget(this.k);
                if (TextUtils.equals(c0252st.getType(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setIntValues((int) c0252st.eb(), (int) c0252st.re());
                } else {
                    objectAnimator.setFloatValues(c0252st.eb(), c0252st.re());
                }
                int ix = (int) this.ix.ix();
                if (ix != 0) {
                    objectAnimator.setRepeatCount(ix);
                } else {
                    objectAnimator.setRepeatCount((int) c0252st.ix());
                }
                if (TextUtils.equals(c0252st.getType(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String re = this.ix.re();
                if (TextUtils.isEmpty(re)) {
                    re = c0252st.l();
                }
                if (TextUtils.equals(re, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0252st.mi() != null && c0252st.mi().length > 0) {
                    objectAnimator.setFloatValues(c0252st.mi());
                }
                if (TextUtils.equals(c0252st.getType(), "rotationX")) {
                    this.k.post(new Runnable() { // from class: com.byazt.pvb.t.1
                        @Override // java.lang.Runnable
                        public void run() {
                            t.this.k.setPivotX(t.this.k.getWidth() / 2.0f);
                            t.this.k.setPivotY(t.this.k.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0252st.getType(), "ripple")) {
                    this.mi = c0252st.lg();
                }
                String dm = c0252st.dm();
                dm.hashCode();
                switch (dm) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.ix.k() != 0) {
            this.l.setDuration(this.ix.k());
        }
        this.l.setStartDelay(this.ix.eb());
        if (TextUtils.equals(this.ix.st(), "sequentially")) {
            this.l.playSequentially(arrayList);
        } else {
            this.l.playTogether(arrayList);
        }
        this.l.start();
    }

    public void st(Canvas canvas, eb ebVar) {
        try {
            if (ebVar.getRipple() == 0.0f || TextUtils.isEmpty(this.mi)) {
                return;
            }
            this.st.setColor(com.byazt.brl.st.st(this.mi));
            this.st.setAlpha(90);
            ((ViewGroup) this.k.getParent()).setClipChildren(true);
            canvas.drawCircle(this.eb, this.re, Math.min(r0, r2) * 2 * ebVar.getRipple(), this.st);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void st(int i, int i2) {
        this.eb = i / 2;
        this.re = i2 / 2;
    }
}
