package com.byazt.fd;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.autonavi.ae.svg.SVGParser;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.byazt.jw.DynamicBaseWidgetImp;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 258, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class k implements com.byazt.jw.eb {
    public com.byazt.ft.st ix;
    public View l;
    public Set<ScheduledFuture<?>> k = new HashSet();
    public List<ObjectAnimator> st = st();

    @com.byazt.od.st(st = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public class st implements Runnable {
        public ScheduledFuture<?> ix;
        public ObjectAnimator st;

        public st(ObjectAnimator objectAnimator) {
            this.st = objectAnimator;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.byazt.cb.st.st().l() != null) {
                com.byazt.cb.st.st().l().ix().post(new Runnable() { // from class: com.byazt.fd.k.st.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.st.resume();
                    }
                });
                if (this.ix != null) {
                    k.this.k.remove(this.ix);
                }
            }
        }

        public void st(ScheduledFuture<?> scheduledFuture) {
            this.ix = scheduledFuture;
        }
    }

    public k(View view, com.byazt.ft.st stVar) {
        this.l = view;
        this.ix = stVar;
    }

    @Override // com.byazt.jw.eb
    public void ix() {
        List<ObjectAnimator> list = this.st;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    public void l() {
        List<ObjectAnimator> list = this.st;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.ix.iy() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.byazt.fd.k.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        st stVar = k.this.new st(objectAnimator);
                        ScheduledFuture<?> st2 = com.byazt.qh.eb.st(stVar, (long) (k.this.ix.iy() * 1000.0d), TimeUnit.MILLISECONDS);
                        stVar.st(st2);
                        k.this.k.add(st2);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        }
    }

    public abstract List<ObjectAnimator> st();

    public ObjectAnimator st(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.ix.ax() * 1000.0d));
        if (this.ix.ek() > 0) {
            objectAnimator.setRepeatCount(this.ix.ek() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!PrerollVideoResponse.NORMAL.equals(this.ix.e())) {
            if (SVGParser.XML_STYLESHEET_ATTR_ALTERNATE.equals(this.ix.e()) || "alternate-reverse".equals(this.ix.e())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.ix.t())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.ix.e())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.ix.e())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.fd.k.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    k.this.l.setVisibility(0);
                    if (k.this.l.getParent() instanceof DynamicBaseWidgetImp) {
                        ((View) k.this.l.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }
}
