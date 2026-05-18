package com.byazt.iwb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.byazt.exm.st;
import com.byazt.iwb.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends AnimatorListenerAdapter {
    public String dm;
    public int eb;
    public l ix;
    public Context k;
    public ValueAnimator l;
    public ix lg;
    public com.byazt.exm.st mi;
    public int re = 1;
    public com.byazt.lr.l st;

    public st(Context context, com.byazt.lr.l lVar, l lVar2) {
        this.st = lVar;
        this.ix = lVar2;
        this.k = context;
    }

    public String eb() {
        return this.dm;
    }

    public void ix() {
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public ValueAnimator k() {
        String key;
        com.byazt.ly.st lVar;
        l lVar2 = this.ix;
        if (lVar2 == null || this.st == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> ix = lVar2.ix();
        ArrayList arrayList = new ArrayList();
        if (ix != null && !ix.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : ix.entrySet()) {
                if (entry != null) {
                    key = entry.getKey();
                    String l = eb.st(key).l();
                    l.hashCode();
                    switch (l) {
                        case "int":
                            lVar = new com.byazt.ly.l(this.k, this.st, key, entry.getValue());
                            break;
                        case "float":
                            lVar = new com.byazt.ly.ix(this.k, this.st, key, entry.getValue());
                            break;
                        case "point":
                            lVar = new com.byazt.ly.k(this.k, this.st, key, entry.getValue());
                            break;
                        default:
                            lVar = null;
                            break;
                    }
                    if (lVar != null) {
                        arrayList.addAll(lVar.eb());
                    }
                }
            }
        }
        JSONObject st = this.ix.st();
        if (st != null) {
            com.byazt.exm.st st2 = st.C0149st.st(this.st, st);
            this.mi = st2;
            if (st2 != null) {
                arrayList.addAll(st2.l());
            }
        }
        final View lg = this.st.lg();
        if (lg == null) {
            return null;
        }
        final l.st mi = this.ix.mi();
        if (mi != null) {
            lg.post(new Runnable() { // from class: com.byazt.iwb.st.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = lg.getWidth();
                    int height = lg.getHeight();
                    lg.setPivotX(k.st(mi.st, width));
                    lg.setPivotY(k.st(mi.ix, height));
                }
            });
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(lg, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.eb = k.st(this.ix.k());
        ofPropertyValuesHolder.setDuration(this.ix.l());
        int i = this.eb;
        if (i != Integer.MIN_VALUE) {
            ofPropertyValuesHolder.setRepeatCount(i);
        }
        this.re = this.ix.m();
        this.dm = this.ix.lg();
        ofPropertyValuesHolder.setStartDelay(this.ix.re());
        ofPropertyValuesHolder.setRepeatMode(k.st(this.ix.eb()));
        ofPropertyValuesHolder.setInterpolator(k.ix(this.ix.dm()));
        ofPropertyValuesHolder.addListener(this);
        this.l = ofPropertyValuesHolder;
        return ofPropertyValuesHolder;
    }

    public void l() {
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        ix ixVar = this.lg;
        if (ixVar != null) {
            ixVar.ix();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        ix ixVar = this.lg;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    public void st() {
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator == null || this.re == 0 || this.eb == Integer.MIN_VALUE) {
            return;
        }
        valueAnimator.start();
    }

    public void ix(Canvas canvas) {
        com.byazt.exm.st stVar = this.mi;
        if (stVar != null) {
            stVar.ix(canvas);
        }
    }

    public void st(ix ixVar) {
        this.lg = ixVar;
    }

    public void st(Canvas canvas) {
        com.byazt.exm.st stVar = this.mi;
        if (stVar != null) {
            stVar.st(canvas);
        }
    }

    public void st(int i, int i2) {
        com.byazt.exm.st stVar = this.mi;
        if (stVar != null) {
            stVar.st(i, i2);
        }
    }
}
