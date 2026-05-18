package com.byazt.ya;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.byazt.ya.re;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RawRes;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 50, 570})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class LottieAnimationView extends ImageView {
    public static final m<Throwable> ix = new m<Throwable>() { // from class: com.byazt.ya.LottieAnimationView.1
        @Override // com.byazt.ya.m
        public void st(Throwable th) {
            if (com.byazt.fn.lg.st(th)) {
                com.byazt.fn.eb.st("Unable to load composition.", th);
            } else {
                com.byazt.fn.eb.st("Unable to parse composition:", th);
            }
        }
    };
    public static final String st = "LottieAnimationView";
    public com.byazt.gj.re ab;
    public final Set<Object> ax;
    public String by;
    public int c;
    public String dm;
    public Handler dw;
    public re e;
    public m<Throwable> eb;
    public t<re> ek;
    public final Handler f;
    public com.byazt.gj.l g;
    public long gi;
    public final RectF i;
    public final Handler iy;
    public JSONArray j;
    public final RectF jf;
    public final m<Throwable> k;
    public final m<re> l;

    @RawRes
    public int lg;
    public boolean m;
    public final dm mi;
    public int mp;
    public final com.byazt.xk.st p;
    public com.byazt.o.ix q;
    public volatile int qj;
    public int re;
    public boolean sl;
    public final Set<k> t;
    public ix tp;
    public final Runnable uh;
    public int ut;
    public boolean v;
    public int vr;
    public List<com.byazt.gj.re> wy;
    public com.byazt.xk.ix x;
    public int y;
    public int yq;
    public final Runnable z;
    public st zw;

    @com.byazt.od.st(st = {0, 1, 50, 1519})
    /* renamed from: com.byazt.ya.LottieAnimationView$7, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass7 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            st = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface ix {
        void st(String str, JSONArray jSONArray);
    }

    public enum k {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    @com.byazt.od.st(st = {0, 1, 50, 1462})
    public static class l extends View.BaseSavedState {
        public static final Parcelable.Creator<l> CREATOR = new Parcelable.Creator<l>() { // from class: com.byazt.ya.LottieAnimationView.l.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i) {
                return new l[i];
            }
        };
        public String eb;
        public int ix;
        public boolean k;
        public float l;
        public int mi;
        public int re;
        public String st;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.st);
            parcel.writeFloat(this.l);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeString(this.eb);
            parcel.writeInt(this.re);
            parcel.writeInt(this.mi);
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }

        private l(Parcel parcel) {
            super(parcel);
            this.st = parcel.readString();
            this.l = parcel.readFloat();
            this.k = parcel.readInt() == 1;
            this.eb = parcel.readString();
            this.re = parcel.readInt();
            this.mi = parcel.readInt();
        }
    }

    public interface st {
        void ix(Map<String, Object> map);

        void st(Map<String, Object> map);
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.l = new m<re>() { // from class: com.byazt.ya.LottieAnimationView.8
            @Override // com.byazt.ya.m
            public void st(re reVar) {
                LottieAnimationView.this.setComposition(reVar);
            }
        };
        this.k = new m<Throwable>() { // from class: com.byazt.ya.LottieAnimationView.9
            @Override // com.byazt.ya.m
            public void st(Throwable th) {
                if (LottieAnimationView.this.re != 0) {
                    LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                    lottieAnimationView.setImageResource(lottieAnimationView.re);
                }
                (LottieAnimationView.this.eb == null ? LottieAnimationView.ix : LottieAnimationView.this.eb).st(th);
            }
        };
        this.re = 0;
        this.mi = new dm(this);
        this.m = false;
        this.v = false;
        this.sl = true;
        this.t = new HashSet();
        this.ax = new HashSet();
        this.iy = new Handler(Looper.getMainLooper());
        this.f = new Handler(Looper.getMainLooper());
        this.jf = new RectF();
        this.i = new RectF();
        this.p = new com.byazt.xk.st() { // from class: com.byazt.ya.LottieAnimationView.10
            @Override // com.byazt.xk.st
            public void st() {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.st(lottieAnimationView.g);
            }
        };
        this.c = 0;
        this.gi = 0L;
        this.qj = 0;
        this.z = new Runnable() { // from class: com.byazt.ya.LottieAnimationView.5
            @Override // java.lang.Runnable
            public void run() {
                LottieAnimationView.this.e();
                if (LottieAnimationView.this.qj == 0) {
                    return;
                }
                if (LottieAnimationView.this.isShown()) {
                    if (LottieAnimationView.this.qj == 1) {
                        LottieAnimationView.this.qj = 2;
                        LottieAnimationView.this.f();
                        return;
                    }
                    return;
                }
                if (LottieAnimationView.this.qj == 2) {
                    LottieAnimationView.this.qj = 1;
                    LottieAnimationView.this.q();
                }
            }
        };
        this.uh = new Runnable() { // from class: com.byazt.ya.LottieAnimationView.6
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.hd.ax.st("TMe", "--==--- timer callback, timer: " + LottieAnimationView.this.mp + ", " + LottieAnimationView.this.y);
                if (LottieAnimationView.this.mp > LottieAnimationView.this.y) {
                    LottieAnimationView.i(LottieAnimationView.this);
                    LottieAnimationView.this.g();
                    LottieAnimationView.this.invalidate();
                    LottieAnimationView.this.f();
                    return;
                }
                LottieAnimationView.this.qj = 0;
                LottieAnimationView.this.iy();
                if (LottieAnimationView.this.vr < 0 || LottieAnimationView.this.ut < 0) {
                    com.byazt.hd.ax.st("TMe", "--==--- timer end, frame invalid: " + LottieAnimationView.this.vr + "," + LottieAnimationView.this.ut);
                } else {
                    com.byazt.hd.ax.st("TMe", "--==--- timer end, play anim, startframe: " + LottieAnimationView.this.vr);
                    LottieAnimationView.this.ix();
                    LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                    lottieAnimationView.setFrame(lottieAnimationView.vr);
                    LottieAnimationView.this.st(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ya.LottieAnimationView.6.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (LottieAnimationView.this.getFrame() < LottieAnimationView.this.ut - 1 || LottieAnimationView.this.getFrame() >= LottieAnimationView.this.ut + 2) {
                                return;
                            }
                            com.byazt.hd.ax.st("TMe", "--==--- timer end, play anim, endframe: " + LottieAnimationView.this.ut);
                            LottieAnimationView.this.ix(this);
                            LottieAnimationView.this.mi();
                        }
                    });
                }
                if ((!TextUtils.isEmpty(LottieAnimationView.this.by) || (LottieAnimationView.this.j != null && LottieAnimationView.this.j.length() > 0)) && LottieAnimationView.this.tp != null) {
                    LottieAnimationView.this.tp.st(LottieAnimationView.this.by, LottieAnimationView.this.j);
                }
            }
        };
        lg();
    }

    private re.st getArea() {
        re gi;
        dm dmVar = this.mi;
        if (dmVar == null || (gi = dmVar.gi()) == null) {
            return null;
        }
        return gi.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public re.ix getGlobalConfig() {
        re gi;
        dm dmVar = this.mi;
        if (dmVar == null || (gi = dmVar.gi()) == null) {
            return null;
        }
        return gi.sl();
    }

    private re.l getGlobalEvent() {
        re gi;
        dm dmVar = this.mi;
        if (dmVar == null || (gi = dmVar.gi()) == null) {
            return null;
        }
        return gi.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        re gi;
        dm dmVar = this.mi;
        if (dmVar == null || (gi = dmVar.gi()) == null) {
            return null;
        }
        return gi.lg();
    }

    public static /* synthetic */ int i(LottieAnimationView lottieAnimationView) {
        int i = lottieAnimationView.mp;
        lottieAnimationView.mp = i - 1;
        return i;
    }

    public static /* synthetic */ int re(LottieAnimationView lottieAnimationView) {
        int i = lottieAnimationView.c;
        lottieAnimationView.c = i + 1;
        return i;
    }

    private void setCompositionTask(t<re> tVar) {
        this.t.add(k.SET_ANIMATION);
        jf();
        ax();
        this.ek = tVar.st(this.l).l(this.k);
    }

    public boolean getClipToCompositionBounds() {
        return this.mi.k();
    }

    public re getComposition() {
        return this.e;
    }

    public long getDuration() {
        re reVar = this.e;
        if (reVar != null) {
            return (long) reVar.eb();
        }
        return 0L;
    }

    public int getFrame() {
        return this.mi.g();
    }

    public String getImageAssetsFolder() {
        return this.mi.eb();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.mi.re();
    }

    public float getMaxFrame() {
        return this.mi.e();
    }

    public float getMinFrame() {
        return this.mi.ek();
    }

    public f getPerformanceTracker() {
        return this.mi.lg();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.mi.ab();
    }

    public q getRenderMode() {
        return this.mi.mi();
    }

    public int getRepeatCount() {
        return this.mi.i();
    }

    public int getRepeatMode() {
        return this.mi.jf();
    }

    public float getSpeed() {
        return this.mi.iy();
    }

    public com.byazt.o.ix getVideoStats() {
        return this.q;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof dm) && ((dm) drawable).mi() == q.SOFTWARE) {
            this.mi.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        dm dmVar = this.mi;
        if (drawable2 == dmVar) {
            super.invalidateDrawable(dmVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.v) {
            return;
        }
        this.mi.sl();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
        iy();
        Handler handler = this.dw;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        k();
        l();
        re();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.getSuperState());
        this.dm = lVar.st;
        Set<k> set = this.t;
        k kVar = k.SET_ANIMATION;
        if (!set.contains(kVar) && !TextUtils.isEmpty(this.dm)) {
            setAnimation(this.dm);
        }
        this.lg = lVar.ix;
        if (!this.t.contains(kVar) && (i = this.lg) != 0) {
            setAnimation(i);
        }
        if (!this.t.contains(k.SET_PROGRESS)) {
            st(lVar.l, false);
        }
        if (!this.t.contains(k.PLAY_OPTION) && lVar.k) {
            st();
        }
        if (!this.t.contains(k.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(lVar.eb);
        }
        if (!this.t.contains(k.SET_REPEAT_MODE)) {
            setRepeatMode(lVar.re);
        }
        if (this.t.contains(k.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(lVar.mi);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.st = this.dm;
        lVar.ix = this.lg;
        lVar.l = this.mi.ab();
        lVar.k = this.mi.x();
        lVar.eb = this.mi.eb();
        lVar.re = this.mi.jf();
        lVar.mi = this.mi.i();
        return lVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r4 <= (r5 + r0.dm)) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ya.LottieAnimationView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimation(@RawRes int i) {
        this.lg = i;
        this.dm = null;
        setCompositionTask(st(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        st(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.sl ? mi.st(getContext(), str) : mi.st(getContext(), str, (String) null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.mi.eb(z);
    }

    public void setCacheComposition(boolean z) {
        this.sl = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.mi.st(z);
    }

    public void setComposition(re reVar) {
        boolean z = eb.st;
        this.mi.setCallback(this);
        this.e = reVar;
        this.m = true;
        boolean st2 = this.mi.st(reVar, getContext().getApplicationContext());
        this.m = false;
        if (getDrawable() != this.mi || st2) {
            if (!st2) {
                i();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.ax.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.mi.mi(str);
    }

    public void setEventMonitorProxy(com.byazt.xk.ix ixVar) {
        this.x = ixVar;
    }

    public void setFailureListener(m<Throwable> mVar) {
        this.eb = mVar;
    }

    public void setFallbackResource(int i) {
        this.re = i;
    }

    public void setFontAssetDelegate(com.byazt.ya.l lVar) {
        this.mi.st(lVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.mi.st(map);
    }

    public void setFrame(int i) {
        this.mi.l(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.mi.mi(z);
    }

    public void setImageAssetDelegate(com.byazt.ya.k kVar) {
        this.mi.st(kVar);
    }

    public void setImageAssetsFolder(String str) {
        this.mi.st(str);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        ax();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ax();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ax();
        super.setImageResource(i);
    }

    public void setLottieAnimListener(st stVar) {
        this.zw = stVar;
    }

    public void setLottieClicklistener(ix ixVar) {
        this.tp = ixVar;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.mi.ix(z);
    }

    public void setMaxFrame(int i) {
        this.mi.ix(i);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.mi.ix(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.mi.k(str);
    }

    public void setMinFrame(int i) {
        this.mi.st(i);
    }

    public void setMinProgress(float f) {
        this.mi.st(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.mi.k(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.mi.l(z);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        st(f, true);
    }

    public void setRenderMode(q qVar) {
        this.mi.st(qVar);
    }

    public void setRepeatCount(int i) {
        this.t.add(k.SET_REPEAT_COUNT);
        this.mi.eb(i);
    }

    public void setRepeatMode(int i) {
        this.t.add(k.SET_REPEAT_MODE);
        this.mi.k(i);
    }

    public void setSafeMode(boolean z) {
        this.mi.re(z);
    }

    public void setSpeed(float f) {
        this.mi.l(f);
    }

    public void setTextDelegate(g gVar) {
        this.mi.st(gVar);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.mi.dm(z);
    }

    public void setVideoStats(com.byazt.o.ix ixVar) {
        this.q = ixVar;
    }

    public void setViewDelegate(jf jfVar) {
        this.mi.st(jfVar);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        dm dmVar;
        if (!this.m && drawable == (dmVar = this.mi) && dmVar.p()) {
            mi();
        } else if (!this.m && (drawable instanceof dm)) {
            dm dmVar2 = (dm) drawable;
            if (dmVar2.p()) {
                dmVar2.z();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    private void ax() {
        t<re> tVar = this.ek;
        if (tVar != null) {
            tVar.ix(this.l);
            this.ek.k(this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        iy();
        this.f.postDelayed(this.z, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ek() {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ya.LottieAnimationView.ek():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        q();
        this.iy.postDelayed(this.uh, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        String[] split;
        if (this.wy == null) {
            com.byazt.gj.re reVar = this.ab;
            if (reVar != null) {
                if (this.yq == 1) {
                    reVar.st(ix(this.mp));
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(this.mp);
                reVar.st(sb.toString());
                return;
            }
            return;
        }
        String ix2 = ix(this.mp);
        if (TextUtils.isEmpty(ix2) || (split = ix2.split(":")) == null || split.length != 3) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            com.byazt.gj.re reVar2 = this.wy.get(i);
            if (reVar2 != null) {
                reVar2.st(split[i]);
            }
        }
    }

    private void i() {
        boolean eb = eb();
        setImageDrawable(null);
        setImageDrawable(this.mi);
        if (eb) {
            this.mi.ax();
        }
    }

    private void ix(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float width2 = this.mi.getBounds().width();
        float height2 = this.mi.getBounds().height();
        if (width == 0.0f || height == 0.0f || width2 == 0.0f || height2 == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass7.st[getScaleType().ordinal()];
        if (i == 1) {
            st(matrix, width, height, width2, height2);
        } else if (i == 2) {
            ix(matrix, width, height, width2, height2);
        } else if (i == 3) {
            l(matrix, width, height, width2, height2);
        } else if (i == 4) {
            k(matrix, width, height, width2, height2);
        }
        matrix.mapRect(rectF, rectF2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iy() {
        this.f.removeCallbacksAndMessages(null);
    }

    private void jf() {
        this.e = null;
        this.mi.v();
    }

    private void k(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            } else {
                float f6 = f2 / f4;
                matrix.preScale(f6, f6);
                matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    private void l(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    private void lg() {
        setSaveEnabled(false);
        this.sl = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        st(0.0f, false);
        st(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.mi.st(Boolean.valueOf(com.byazt.fn.lg.st(getContext()) != 0.0f));
        m();
        v();
        t();
    }

    private void m() {
        st(new Animator.AnimatorListener() { // from class: com.byazt.ya.LottieAnimationView.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LottieAnimationView.this.ix(this);
                LottieAnimationView.this.ek();
                LottieAnimationView.this.sl();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.iy.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sl() {
        final re.ix globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.eb <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.re) && globalConfig.mi == null) {
            return;
        }
        int i = globalConfig.eb;
        if (i > getMaxFrame()) {
            i = (int) getMaxFrame();
        }
        final float maxFrame = i / getMaxFrame();
        st(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ya.LottieAnimationView.13
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < maxFrame) {
                    return;
                }
                LottieAnimationView.this.ix(this);
                if (LottieAnimationView.this.tp != null) {
                    ix ixVar = LottieAnimationView.this.tp;
                    re.ix ixVar2 = globalConfig;
                    ixVar.st(ixVar2.re, ixVar2.mi);
                }
            }
        });
    }

    private void t() {
        st(new Animator.AnimatorListener() { // from class: com.byazt.ya.LottieAnimationView.14
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                g c;
                final long elapsedRealtime = SystemClock.elapsedRealtime() - LottieAnimationView.this.gi;
                LottieAnimationView.this.ix(this);
                String playDelayedELExpressTimeS = LottieAnimationView.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (c = LottieAnimationView.this.mi.c()) != null) {
                    try {
                        int parseInt = Integer.parseInt(c.st(playDelayedELExpressTimeS)) * 1000;
                        if (LottieAnimationView.this.gi > 0) {
                            long elapsedRealtime2 = (LottieAnimationView.this.gi + parseInt) - SystemClock.elapsedRealtime();
                            com.byazt.hd.ax.st("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(elapsedRealtime2)));
                            if (elapsedRealtime2 > 0) {
                                LottieAnimationView.this.mi();
                                LottieAnimationView.this.setVisibility(8);
                                if (LottieAnimationView.this.dw == null) {
                                    LottieAnimationView.this.dw = new Handler(Looper.getMainLooper());
                                }
                                LottieAnimationView.this.dw.removeCallbacksAndMessages(null);
                                LottieAnimationView.this.dw.postDelayed(new Runnable() { // from class: com.byazt.ya.LottieAnimationView.14.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        com.byazt.hd.ax.st("TMe", "--==-- lottie real start play");
                                        LottieAnimationView.this.setVisibility(0);
                                        LottieAnimationView.this.st();
                                        LottieAnimationView.this.st(elapsedRealtime);
                                    }
                                }, elapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
                LottieAnimationView.this.st(elapsedRealtime);
            }
        });
    }

    private void v() {
        st(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ya.LottieAnimationView.12
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Map<String, Object> map;
                int i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < 0.98f) {
                    return;
                }
                LottieAnimationView.re(LottieAnimationView.this);
                re.ix globalConfig = LottieAnimationView.this.getGlobalConfig();
                if (globalConfig != null && (i = globalConfig.k) > 0 && i > LottieAnimationView.this.c) {
                    LottieAnimationView.this.ek();
                    LottieAnimationView.this.st();
                    LottieAnimationView.this.setProgress(0.0f);
                    return;
                }
                LottieAnimationView.this.ix(this);
                if (LottieAnimationView.this.zw != null) {
                    if (globalConfig == null || (map = globalConfig.l) == null) {
                        map = null;
                    }
                    LottieAnimationView.this.zw.ix(map);
                }
            }
        });
    }

    public boolean eb() {
        return this.mi.p();
    }

    @MainThread
    public void mi() {
        this.v = false;
        this.mi.z();
    }

    @MainThread
    public void re() {
        this.t.add(k.PLAY_OPTION);
        this.mi.qj();
    }

    public void setMaxFrame(String str) {
        this.mi.l(str);
    }

    public void setMinFrame(String str) {
        this.mi.ix(str);
    }

    private com.byazt.gj.re l(String str) {
        com.byazt.gj.k l2;
        dm dmVar = this.mi;
        if (dmVar == null || (l2 = dmVar.l()) == null) {
            return null;
        }
        return st(l2, str);
    }

    public void setAnimation(String str) {
        this.dm = str;
        this.lg = 0;
        setCompositionTask(ix(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j) {
        Map<String, Object> map;
        re.ix globalConfig = getGlobalConfig();
        if (this.zw != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("duration", Long.valueOf(j));
            if (globalConfig != null && (map = globalConfig.ix) != null && !map.isEmpty()) {
                hashMap.putAll(globalConfig.ix);
            }
            this.zw.st(hashMap);
        }
    }

    public void l() {
        this.mi.f();
    }

    public void k() {
        this.mi.q();
    }

    private void ix(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
            return;
        }
        if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    private lg st(String str) {
        dm dmVar;
        re gi;
        Map<String, lg> iy;
        if (TextUtils.isEmpty(str) || (dmVar = this.mi) == null || (gi = dmVar.gi()) == null || (iy = gi.iy()) == null) {
            return null;
        }
        return iy.get(str);
    }

    private t<re> ix(final String str) {
        if (isInEditMode()) {
            return new t<>(new Callable<sl<re>>() { // from class: com.byazt.ya.LottieAnimationView.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public sl<re> call() throws Exception {
                    return LottieAnimationView.this.sl ? mi.l(LottieAnimationView.this.getContext(), str) : mi.l(LottieAnimationView.this.getContext(), str, null);
                }
            }, true);
        }
        return this.sl ? mi.ix(getContext(), str) : mi.ix(getContext(), str, (String) null);
    }

    private void st(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i = iArr2[0];
            final int i2 = iArr2[1];
            if (i < 0 || i2 < 0) {
                return;
            }
            com.byazt.hd.ax.st("TMe", "--==--- inel enter, play anim, startframe: " + i);
            q();
            st();
            setFrame(i);
            st(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ya.LottieAnimationView.15
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (LottieAnimationView.this.getFrame() < i2 - 1 || LottieAnimationView.this.getFrame() >= i2 + 2) {
                        return;
                    }
                    com.byazt.hd.ax.st("TMe", "--==--- inel enter, play anim end, endframe: " + i2 + ", realFrame: " + LottieAnimationView.this.getFrame());
                    LottieAnimationView.this.ix(this);
                    LottieAnimationView.this.mi();
                }
            });
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private String ix(int i) {
        int i2 = i / 3600;
        int i3 = i % 3600;
        int i4 = i3 / 60;
        int i5 = i3 % 60;
        StringBuilder sb = new StringBuilder();
        if (i2 < 10) {
            sb.append("0");
        }
        sb.append(i2);
        sb.append(":");
        if (i4 < 10) {
            sb.append("0");
        }
        sb.append(i4);
        sb.append(":");
        if (i5 < 10) {
            sb.append("0");
        }
        sb.append(i5);
        return sb.toString();
    }

    private void st(re.st stVar) {
        stVar.eb = com.byazt.fn.lg.st("x", stVar.st, getWidth());
        stVar.re = com.byazt.fn.lg.st("y", stVar.ix, getHeight());
        stVar.mi = com.byazt.fn.lg.st((String) null, stVar.l, getWidth());
        stVar.dm = com.byazt.fn.lg.st((String) null, stVar.k, getHeight());
    }

    private boolean st(lg lgVar) {
        if (lgVar != null) {
            if (!TextUtils.isEmpty(lgVar.mi())) {
                return true;
            }
            if (lgVar.lg() != null && lgVar.lg().length() > 0) {
                return true;
            }
            if ((lgVar.dm() != null && lgVar.dm().length > 0) || !TextUtils.isEmpty(lgVar.e())) {
                return true;
            }
        }
        re.l globalEvent = getGlobalEvent();
        if (globalEvent == null) {
            return false;
        }
        if (!TextUtils.isEmpty(globalEvent.st)) {
            return true;
        }
        JSONArray jSONArray = globalEvent.l;
        if (jSONArray != null && jSONArray.length() > 0) {
            return true;
        }
        int[][] iArr = globalEvent.ix;
        return (iArr != null && iArr.length > 0) || !TextUtils.isEmpty(globalEvent.eb);
    }

    @MainThread
    public void ix() {
        this.t.add(k.PLAY_OPTION);
        this.mi.ax();
    }

    public void ix(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.mi.ix(animatorUpdateListener);
    }

    public void ix(Animator.AnimatorListener animatorListener) {
        this.mi.ix(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.gj.l lVar) {
        int[][] iArr;
        int[][] dm;
        if (lVar == null) {
            return;
        }
        String v = lVar.v();
        if (v != null && v.startsWith("CSJCLOSE")) {
            q();
        }
        lg st2 = st(lVar.mi());
        if (st2 != null && (dm = st2.dm()) != null) {
            st(dm);
        } else {
            if (getGlobalEvent() == null || (iArr = getGlobalEvent().ix) == null) {
                return;
            }
            st(iArr);
        }
    }

    private com.byazt.gj.l st(MotionEvent motionEvent) {
        com.byazt.gj.k l2;
        dm dmVar = this.mi;
        if (dmVar == null || (l2 = dmVar.l()) == null) {
            return null;
        }
        return st(l2, motionEvent);
    }

    private com.byazt.gj.l st(com.byazt.gj.k kVar, MotionEvent motionEvent) {
        com.byazt.gj.l st2;
        for (com.byazt.gj.l lVar : kVar.ax()) {
            if (lVar instanceof com.byazt.gj.k) {
                if (lVar.m() && lVar.dm() > 0.0f) {
                    RectF rectF = new RectF();
                    lVar.st(rectF, lVar.re(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (st2 = st((com.byazt.gj.k) lVar, motionEvent)) != null) {
                        return st2;
                    }
                }
            } else if (lVar.m() && lVar.dm() > 0.0f) {
                RectF rectF2 = new RectF();
                dm dmVar = this.mi;
                if (dmVar != null && dmVar.dm()) {
                    lVar.st(rectF2, lVar.re(), true);
                    RectF wy = this.mi.wy();
                    if (wy != null) {
                        st(rectF2, wy);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    lVar.st(rectF3, lVar.re(), true);
                    ix(rectF2, rectF3);
                }
                if (st(motionEvent, rectF2)) {
                    return lVar;
                }
            }
        }
        return null;
    }

    private boolean st(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= rectF.left && x <= rectF.right && y >= rectF.top && y <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void st(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float width2 = rectF2.width();
        float height2 = rectF2.height();
        if (width == 0.0f || height == 0.0f || width2 == 0.0f || height2 == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass7.st[getScaleType().ordinal()];
        if (i == 1) {
            st(matrix, width, height, width2, height2);
        } else if (i == 2) {
            ix(matrix, width, height, width2, height2);
        } else if (i == 3) {
            l(matrix, width, height, width2, height2);
        } else if (i == 4) {
            k(matrix, width, height, width2, height2);
        }
        matrix.mapRect(rectF);
    }

    private void st(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
        } else {
            float f6 = f / f3;
            matrix.preScale(f6, f6);
            matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
        }
    }

    public void st(boolean z, Context context) {
        this.mi.st(z, context);
    }

    private t<re> st(@RawRes final int i) {
        if (isInEditMode()) {
            return new t<>(new Callable<sl<re>>() { // from class: com.byazt.ya.LottieAnimationView.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public sl<re> call() throws Exception {
                    return LottieAnimationView.this.sl ? mi.ix(LottieAnimationView.this.getContext(), i) : mi.ix(LottieAnimationView.this.getContext(), i, (String) null);
                }
            }, true);
        }
        return this.sl ? mi.st(getContext(), i) : mi.st(getContext(), i, (String) null);
    }

    public void st(String str, String str2) {
        st(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void st(InputStream inputStream, String str) {
        setCompositionTask(mi.st(inputStream, str));
    }

    private com.byazt.gj.re st(com.byazt.gj.k kVar, String str) {
        for (com.byazt.gj.l lVar : kVar.ax()) {
            if (lVar instanceof com.byazt.gj.k) {
                com.byazt.gj.re st2 = st((com.byazt.gj.k) lVar, str);
                if (st2 != null) {
                    return st2;
                }
            } else if (TextUtils.equals(str, lVar.v()) && (lVar instanceof com.byazt.gj.re)) {
                return (com.byazt.gj.re) lVar;
            }
        }
        return null;
    }

    @MainThread
    public void st() {
        if (this.gi == 0) {
            this.gi = SystemClock.elapsedRealtime();
        }
        this.t.add(k.PLAY_OPTION);
        this.mi.sl();
    }

    public void st(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.mi.st(animatorUpdateListener);
    }

    public void st(Animator.AnimatorListener animatorListener) {
        this.mi.st(animatorListener);
    }

    @Deprecated
    public void st(boolean z) {
        this.mi.eb(z ? -1 : 0);
    }

    public Bitmap st(String str, Bitmap bitmap) {
        return this.mi.st(str, bitmap);
    }

    private void st(@FloatRange(from = 0.0d, to = 1.0d) float f, boolean z) {
        if (z) {
            this.t.add(k.SET_PROGRESS);
        }
        this.mi.k(f);
    }
}
