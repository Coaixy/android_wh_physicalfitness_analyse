package com.byazt.tz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.nf.mi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_AUDIO_QUEUE_SIZE, 1574})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class LazeLayout<T extends View> extends View {
    public T dm;
    public AtomicBoolean eb;
    public volatile Context ix;
    public AtomicBoolean k;
    public st l;
    public View.OnTouchListener mi;
    public View.OnClickListener re;
    public volatile com.byazt.tz.st<T> st;

    public interface st<T extends View> {
        void st(T t);
    }

    public LazeLayout(Context context, com.byazt.tz.st stVar, st stVar2) {
        super(context);
        this.k = new AtomicBoolean(false);
        this.eb = new AtomicBoolean(false);
        this.st = stVar;
        this.ix = context;
        this.l = stVar2;
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.eb.set(true);
        if (this.k.get()) {
            return;
        }
        this.k.set(true);
        T t = this.dm;
        if (t != null) {
            st((LazeLayout<T>) t, getParent());
        } else {
            lg.l().post(new Runnable() { // from class: com.byazt.tz.LazeLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        LazeLayout lazeLayout = LazeLayout.this;
                        lazeLayout.dm = lazeLayout.st.ix(LazeLayout.this.ix);
                        if (LazeLayout.this.dm == null) {
                            return;
                        }
                        LazeLayout lazeLayout2 = LazeLayout.this;
                        lazeLayout2.st((LazeLayout) lazeLayout2.dm, LazeLayout.this.getParent());
                    } catch (Exception e) {
                        ax.ix("LazeLayout", "inflate error", e);
                    }
                }
            });
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.eb.set(false);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.re = onClickListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mi = onTouchListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final T t, final ViewParent viewParent) {
        if (t == null) {
            return;
        }
        if (viewParent == null) {
            if (this.eb.get()) {
                lg.l().postDelayed(new Runnable() { // from class: com.byazt.tz.LazeLayout.2
                    @Override // java.lang.Runnable
                    public void run() {
                        LazeLayout lazeLayout = LazeLayout.this;
                        lazeLayout.st((LazeLayout) t, lazeLayout.getParent());
                    }
                }, 50L);
                return;
            } else {
                this.k.set(false);
                return;
            }
        }
        if (viewParent instanceof ViewGroup) {
            mi.st(new Runnable() { // from class: com.byazt.tz.LazeLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    if (LazeLayout.this.eb.get()) {
                        LazeLayout.this.st((LazeLayout) t, (ViewGroup) viewParent);
                    } else {
                        LazeLayout.this.k.set(false);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(T t, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        this.ix = null;
        this.st = null;
        ViewParent parent = t.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(t);
        }
        View.OnClickListener onClickListener = this.re;
        if (onClickListener != null) {
            t.setOnClickListener(onClickListener);
        }
        View.OnTouchListener onTouchListener = this.mi;
        if (onTouchListener != null) {
            t.setOnTouchListener(onTouchListener);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(t, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(t, indexOfChild);
        }
        st stVar = this.l;
        if (stVar != null) {
            stVar.st(t);
        }
        this.dm = null;
    }

    public void st() {
        this.dm = null;
        this.st = null;
        this.ix = null;
        this.l = null;
    }
}
