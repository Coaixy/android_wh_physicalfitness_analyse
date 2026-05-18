package com.byazt.ya;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.bgb.i;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.IntRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 50, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends Drawable implements Animatable, Drawable.Callback {
    public Rect ab;
    public k ax;
    public RectF by;
    public q c;
    public boolean dm;
    public boolean dw;
    public Map<String, Typeface> e;
    public final com.byazt.fn.re eb;
    public com.byazt.tiw.st ek;
    public boolean f;
    public com.byazt.gj.k g;
    public final Matrix gi;
    public boolean i;
    public l ix;
    public boolean iy;
    public Matrix j;
    public int jf;
    public re k;
    public g l;
    public ix lg;
    public final ArrayList<st> m;
    public boolean mi;
    public Paint mp;
    public boolean p;
    public boolean q;
    public Bitmap qj;
    public boolean re;
    public com.byazt.tiw.ix sl;
    public String st;
    public String t;
    public LottieAnimationView tp;
    public jf uh;
    public RectF ut;
    public final ValueAnimator.AnimatorUpdateListener v;
    public Rect vr;
    public RectF wy;
    public boolean x;
    public Rect y;
    public Matrix yq;
    public Canvas z;
    public boolean zw;

    public enum ix {
        NONE,
        PLAY,
        RESUME
    }

    public interface st {
        void st(re reVar);
    }

    public dm(LottieAnimationView lottieAnimationView) {
        com.byazt.fn.re reVar = new com.byazt.fn.re();
        this.eb = reVar;
        this.re = true;
        this.mi = false;
        this.dm = false;
        this.lg = ix.NONE;
        this.m = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ya.dm.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (dm.this.g != null) {
                    dm.this.g.st(dm.this.eb.re());
                }
            }
        };
        this.v = animatorUpdateListener;
        this.f = false;
        this.q = true;
        this.jf = 255;
        this.c = q.AUTOMATIC;
        this.dw = false;
        this.gi = new Matrix();
        this.zw = false;
        this.tp = lottieAnimationView;
        reVar.addUpdateListener(animatorUpdateListener);
    }

    private void by() {
        if (this.z != null) {
            return;
        }
        this.z = new Canvas();
        this.by = new RectF();
        this.j = new Matrix();
        this.yq = new Matrix();
        this.ab = new Rect();
        this.wy = new RectF();
        this.mp = new com.byazt.fr.st();
        this.y = new Rect();
        this.vr = new Rect();
        this.ut = new RectF();
    }

    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private boolean j() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        return (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren();
    }

    private void mp() {
        re reVar = this.k;
        if (reVar == null) {
            return;
        }
        this.dw = this.c.st(Build.VERSION.SDK_INT, reVar.st(), reVar.ix());
    }

    private com.byazt.tiw.st ut() {
        if (getCallback() == null) {
            return null;
        }
        if (this.ek == null) {
            com.byazt.tiw.st stVar = new com.byazt.tiw.st(getCallback(), this.ix);
            this.ek = stVar;
            String str = this.st;
            if (str != null) {
                stVar.st(str);
            }
        }
        return this.ek;
    }

    private com.byazt.tiw.ix vr() {
        com.byazt.tiw.ix ixVar = this.sl;
        if (ixVar != null && !ixVar.st(getContext())) {
            this.sl = null;
        }
        if (this.sl == null) {
            this.sl = new com.byazt.tiw.ix(getCallback(), this.t, this.ax, this.k.iy());
        }
        return this.sl;
    }

    private boolean y() {
        return this.re || this.mi;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float ab() {
        return this.eb.re();
    }

    @MainThread
    public void ax() {
        if (this.g == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.7
                @Override // com.byazt.ya.dm.st
                public void st(re reVar) {
                    dm.this.ax();
                }
            });
            return;
        }
        mp();
        if (y() || i() == 0) {
            if (isVisible()) {
                this.eb.ax();
                this.lg = ix.NONE;
            } else {
                this.lg = ix.RESUME;
            }
        }
        if (y()) {
            return;
        }
        l((int) (iy() < 0.0f ? ek() : e()));
        this.eb.sl();
        if (isVisible()) {
            return;
        }
        this.lg = ix.NONE;
    }

    public g c() {
        return this.l;
    }

    public boolean dm() {
        return this.dw;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        eb.st("Drawable#draw");
        try {
            if (this.dw) {
                st(canvas, this.g);
            } else {
                st(canvas);
            }
        } catch (Throwable th) {
            com.byazt.fn.eb.ix("Lottie crashed in draw!", th);
        }
        this.zw = false;
        eb.ix("Drawable#draw");
    }

    public boolean dw() {
        return this.e == null && this.l == null && this.k.ek().size() > 0;
    }

    public float e() {
        return this.eb.e();
    }

    public String eb() {
        return this.t;
    }

    public float ek() {
        return this.eb.ek();
    }

    public void f() {
        this.eb.removeAllUpdateListeners();
        this.eb.addUpdateListener(this.v);
    }

    public int g() {
        return (int) this.eb.mi();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.jf;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        re reVar = this.k;
        if (reVar == null) {
            return -1;
        }
        return reVar.k().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        re reVar = this.k;
        if (reVar == null) {
            return -1;
        }
        return reVar.k().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public re gi() {
        return this.k;
    }

    public int i() {
        return this.eb.getRepeatCount();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.zw) {
            return;
        }
        this.zw = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return p();
    }

    public float iy() {
        return this.eb.m();
    }

    @SuppressLint({"WrongConstant"})
    public int jf() {
        return this.eb.getRepeatMode();
    }

    public boolean k() {
        return this.q;
    }

    public com.byazt.gj.k l() {
        return this.g;
    }

    public f lg() {
        re reVar = this.k;
        if (reVar != null) {
            return reVar.l();
        }
        return null;
    }

    public boolean m() {
        return this.x;
    }

    public q mi() {
        return this.dw ? q.SOFTWARE : q.HARDWARE;
    }

    public boolean p() {
        com.byazt.fn.re reVar = this.eb;
        if (reVar == null) {
            return false;
        }
        return reVar.isRunning();
    }

    public void q() {
        this.eb.removeAllListeners();
    }

    public void qj() {
        this.m.clear();
        this.eb.cancel();
        if (isVisible()) {
            return;
        }
        this.lg = ix.NONE;
    }

    public boolean re() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.jf = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        com.byazt.fn.eb.ix("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            ix ixVar = this.lg;
            if (ixVar == ix.PLAY) {
                sl();
            } else if (ixVar == ix.RESUME) {
                ax();
            }
        } else if (this.eb.isRunning()) {
            z();
            this.lg = ix.RESUME;
        } else if (!z3) {
            this.lg = ix.NONE;
        }
        return visible;
    }

    @MainThread
    public void sl() {
        if (this.g == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.6
                @Override // com.byazt.ya.dm.st
                public void st(re reVar) {
                    dm.this.sl();
                }
            });
            return;
        }
        mp();
        if (y() || i() == 0) {
            if (isVisible()) {
                this.eb.v();
                this.lg = ix.NONE;
            } else {
                this.lg = ix.PLAY;
            }
        }
        if (y()) {
            return;
        }
        l((int) (iy() < 0.0f ? ek() : e()));
        this.eb.sl();
        if (isVisible()) {
            return;
        }
        this.lg = ix.NONE;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        sl();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        t();
    }

    @MainThread
    public void t() {
        this.m.clear();
        this.eb.sl();
        if (isVisible()) {
            return;
        }
        this.lg = ix.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void v() {
        if (this.eb.isRunning()) {
            this.eb.cancel();
            if (!isVisible()) {
                this.lg = ix.NONE;
            }
        }
        this.k = null;
        com.byazt.gj.k kVar = this.g;
        if (kVar != null) {
            st(kVar);
        }
        this.g = null;
        this.sl = null;
        this.eb.dm();
        invalidateSelf();
    }

    public RectF wy() {
        return this.by;
    }

    public boolean x() {
        if (isVisible()) {
            return this.eb.isRunning();
        }
        ix ixVar = this.lg;
        return ixVar == ix.PLAY || ixVar == ix.RESUME;
    }

    public void z() {
        this.m.clear();
        this.eb.t();
        if (isVisible()) {
            return;
        }
        this.lg = ix.NONE;
    }

    public void dm(boolean z) {
        this.eb.l(z);
    }

    public void eb(boolean z) {
        this.x = z;
    }

    public LottieAnimationView ix() {
        return this.tp;
    }

    public void k(boolean z) {
        if (this.p == z) {
            return;
        }
        this.p = z;
        com.byazt.gj.k kVar = this.g;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void l(boolean z) {
        this.i = z;
        re reVar = this.k;
        if (reVar != null) {
            reVar.ix(z);
        }
    }

    public void mi(boolean z) {
        this.mi = z;
    }

    public void re(boolean z) {
        this.dm = z;
    }

    public void st(jf jfVar) {
        this.uh = jfVar;
    }

    public void eb(int i) {
        this.eb.setRepeatCount(i);
    }

    public void ix(boolean z) {
        this.f = z;
    }

    public void mi(String str) {
        this.st = str;
        com.byazt.tiw.st ut = ut();
        if (ut != null) {
            ut.st(str);
        }
    }

    public lg re(String str) {
        re reVar = this.k;
        if (reVar == null) {
            return null;
        }
        return reVar.iy().get(str);
    }

    public jf st() {
        return this.uh;
    }

    public Bitmap eb(String str) {
        com.byazt.tiw.ix vr = vr();
        if (vr != null) {
            return vr.st(str);
        }
        return null;
    }

    public void ix(final int i) {
        if (this.k == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.10
                @Override // com.byazt.ya.dm.st
                public void st(re reVar) {
                    dm.this.ix(i);
                }
            });
        } else {
            this.eb.ix(i + 0.99f);
        }
    }

    public void st(boolean z, Context context) {
        if (this.iy == z) {
            return;
        }
        this.iy = z;
        if (this.k != null) {
            st(context);
        }
    }

    public void l(final String str) {
        re reVar = this.k;
        if (reVar == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.13
                @Override // com.byazt.ya.dm.st
                public void st(re reVar2) {
                    dm.this.l(str);
                }
            });
            return;
        }
        com.byazt.ni.re l = reVar.l(str);
        if (l != null) {
            ix((int) (l.st + l.ix));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + FileUtil.FILE_EXTENSION_SEPARATOR);
    }

    public void k(final String str) {
        re reVar = this.k;
        if (reVar == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.2
                @Override // com.byazt.ya.dm.st
                public void st(re reVar2) {
                    dm.this.k(str);
                }
            });
            return;
        }
        com.byazt.ni.re l = reVar.l(str);
        if (l != null) {
            int i = (int) l.st;
            st(i, ((int) l.ix) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + FileUtil.FILE_EXTENSION_SEPARATOR);
        }
    }

    public void ix(@FloatRange(from = 0.0d, to = 1.0d) final float f) {
        re reVar = this.k;
        if (reVar == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.11
                @Override // com.byazt.ya.dm.st
                public void st(re reVar2) {
                    dm.this.ix(f);
                }
            });
        } else {
            this.eb.ix(com.byazt.fn.dm.st(reVar.re(), this.k.mi(), f));
        }
    }

    public void st(boolean z) {
        if (z != this.q) {
            this.q = z;
            com.byazt.gj.k kVar = this.g;
            if (kVar != null) {
                kVar.ix(z);
            }
            invalidateSelf();
        }
    }

    public void ix(final String str) {
        re reVar = this.k;
        if (reVar == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.12
                @Override // com.byazt.ya.dm.st
                public void st(re reVar2) {
                    dm.this.ix(str);
                }
            });
            return;
        }
        com.byazt.ni.re l = reVar.l(str);
        if (l != null) {
            st((int) l.st);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + FileUtil.FILE_EXTENSION_SEPARATOR);
    }

    public void l(float f) {
        this.eb.l(f);
    }

    public void l(final int i) {
        if (this.k == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.4
                @Override // com.byazt.ya.dm.st
                public void st(re reVar) {
                    dm.this.l(i);
                }
            });
        } else {
            this.eb.st(i);
        }
    }

    public void k(@FloatRange(from = 0.0d, to = 1.0d) final float f) {
        if (this.k == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.5
                @Override // com.byazt.ya.dm.st
                public void st(re reVar) {
                    dm.this.k(f);
                }
            });
            return;
        }
        eb.st("Drawable#setProgress");
        this.eb.st(this.k.st(f));
        eb.ix("Drawable#setProgress");
    }

    public void st(String str) {
        this.t = str;
    }

    public boolean st(re reVar, Context context) {
        if (this.k == reVar) {
            return false;
        }
        this.zw = true;
        v();
        this.k = reVar;
        st(context);
        this.eb.st(reVar);
        k(this.eb.getAnimatedFraction());
        Iterator it = new ArrayList(this.m).iterator();
        while (it.hasNext()) {
            st stVar = (st) it.next();
            if (stVar != null) {
                stVar.st(reVar);
            }
            it.remove();
        }
        this.m.clear();
        reVar.ix(this.i);
        mp();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void ix(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.eb.removeUpdateListener(animatorUpdateListener);
    }

    public void ix(Animator.AnimatorListener animatorListener) {
        this.eb.removeListener(animatorListener);
    }

    private void ix(int i, int i2) {
        Bitmap bitmap = this.qj;
        if (bitmap != null && bitmap.getWidth() >= i && this.qj.getHeight() >= i2) {
            if (this.qj.getWidth() > i || this.qj.getHeight() > i2) {
                Bitmap createBitmap = Bitmap.createBitmap(this.qj, 0, 0, i, i2);
                this.qj = createBitmap;
                this.z.setBitmap(createBitmap);
                this.zw = true;
                return;
            }
            return;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.qj = createBitmap2;
        this.z.setBitmap(createBitmap2);
        this.zw = true;
    }

    public void k(int i) {
        this.eb.setRepeatMode(i);
    }

    public void st(q qVar) {
        this.c = qVar;
        mp();
    }

    private void st(Context context) {
        re reVar = this.k;
        if (reVar == null) {
            return;
        }
        com.byazt.gj.k kVar = this.g;
        if (kVar != null) {
            st(kVar);
        }
        com.byazt.gj.k kVar2 = new com.byazt.gj.k(this, i.st(reVar), reVar.ax(), reVar, context);
        this.g = kVar2;
        if (this.p) {
            kVar2.st(true);
        }
        this.g.ix(this.q);
    }

    private void st(com.byazt.gj.k kVar) {
        if (kVar != null) {
            kVar.l();
            List<com.byazt.gj.l> ax = kVar.ax();
            if (ax != null) {
                for (com.byazt.gj.l lVar : ax) {
                    if (lVar instanceof com.byazt.gj.k) {
                        st((com.byazt.gj.k) lVar);
                    } else if (lVar != null) {
                        lVar.l();
                    }
                }
            }
        }
    }

    public void st(final int i) {
        if (this.k == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.8
                @Override // com.byazt.ya.dm.st
                public void st(re reVar) {
                    dm.this.st(i);
                }
            });
        } else {
            this.eb.st(i);
        }
    }

    public void st(final float f) {
        re reVar = this.k;
        if (reVar == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.9
                @Override // com.byazt.ya.dm.st
                public void st(re reVar2) {
                    dm.this.st(f);
                }
            });
        } else {
            st((int) com.byazt.fn.dm.st(reVar.re(), this.k.mi(), f));
        }
    }

    public void st(final int i, final int i2) {
        if (this.k == null) {
            this.m.add(new st() { // from class: com.byazt.ya.dm.3
                @Override // com.byazt.ya.dm.st
                public void st(re reVar) {
                    dm.this.st(i, i2);
                }
            });
        } else {
            this.eb.st(i, i2 + 0.99f);
        }
    }

    public void st(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.eb.addUpdateListener(animatorUpdateListener);
    }

    public void st(Animator.AnimatorListener animatorListener) {
        this.eb.addListener(animatorListener);
    }

    public void st(Boolean bool) {
        this.re = bool.booleanValue();
    }

    public void st(k kVar) {
        this.ax = kVar;
        com.byazt.tiw.ix ixVar = this.sl;
        if (ixVar != null) {
            ixVar.st(kVar);
        }
    }

    public void st(l lVar) {
        this.ix = lVar;
        com.byazt.tiw.st stVar = this.ek;
        if (stVar != null) {
            stVar.st(lVar);
        }
    }

    public void st(Map<String, Typeface> map) {
        if (map == this.e) {
            return;
        }
        this.e = map;
        invalidateSelf();
    }

    public void st(g gVar) {
        this.l = gVar;
    }

    public Bitmap st(String str, Bitmap bitmap) {
        com.byazt.tiw.ix vr = vr();
        if (vr == null) {
            com.byazt.fn.eb.ix("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap st2 = vr.st(str, bitmap);
        invalidateSelf();
        return st2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface st(com.byazt.ni.l lVar) {
        Map<String, Typeface> map = this.e;
        if (map != null) {
            String st2 = lVar.st();
            if (map.containsKey(st2)) {
                return map.get(st2);
            }
            String ix2 = lVar.ix();
            if (map.containsKey(ix2)) {
                return map.get(ix2);
            }
            String str = lVar.st() + "-" + lVar.l();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.byazt.tiw.st ut = ut();
        if (ut != null) {
            return ut.st(lVar);
        }
        return null;
    }

    private void st(Canvas canvas) {
        com.byazt.gj.k kVar = this.g;
        re reVar = this.k;
        if (kVar == null || reVar == null) {
            return;
        }
        this.gi.reset();
        if (!getBounds().isEmpty()) {
            this.gi.preScale(r2.width() / reVar.k().width(), r2.height() / reVar.k().height());
            this.gi.preTranslate(r2.left, r2.top);
        }
        kVar.st(canvas, this.gi, this.jf);
    }

    private void st(Canvas canvas, com.byazt.gj.k kVar) {
        if (this.k == null || kVar == null) {
            return;
        }
        by();
        canvas.getMatrix(this.j);
        canvas.getClipBounds(this.ab);
        st(this.ab, this.wy);
        this.j.mapRect(this.wy);
        st(this.wy, this.ab);
        if (this.q) {
            this.by.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            kVar.st(this.by, (Matrix) null, false);
        }
        this.j.mapRect(this.by);
        Rect bounds = getBounds();
        float width = bounds.width() / getIntrinsicWidth();
        float height = bounds.height() / getIntrinsicHeight();
        st(this.by, width, height);
        if (!j()) {
            RectF rectF = this.by;
            Rect rect = this.ab;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int ceil = (int) Math.ceil(this.by.width());
        int ceil2 = (int) Math.ceil(this.by.height());
        if (ceil == 0 || ceil2 == 0) {
            return;
        }
        ix(ceil, ceil2);
        if (this.zw) {
            this.gi.set(this.j);
            this.gi.preScale(width, height);
            Matrix matrix = this.gi;
            RectF rectF2 = this.by;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.qj.eraseColor(0);
            kVar.st(this.z, this.gi, this.jf);
            this.j.invert(this.yq);
            this.yq.mapRect(this.ut, this.by);
            st(this.ut, this.vr);
        }
        this.y.set(0, 0, ceil, ceil2);
        canvas.drawBitmap(this.qj, this.y, this.vr, this.mp);
    }

    private void st(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void st(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void st(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }
}
