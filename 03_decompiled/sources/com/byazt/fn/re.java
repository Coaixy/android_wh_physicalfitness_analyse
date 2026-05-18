package com.byazt.fn;

import android.view.Choreographer;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;

@com.byazt.od.st(st = {0, 1, 503, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends st implements Choreographer.FrameCallback {
    public com.byazt.ya.re m;
    public float ix = 1.0f;
    public boolean l = false;
    public long k = 0;
    public float eb = 0.0f;
    public float re = 0.0f;
    public int mi = 0;
    public float dm = -2.1474836E9f;
    public float lg = 2.1474836E9f;
    public boolean st = false;
    public boolean v = false;

    private boolean g() {
        return m() < 0.0f;
    }

    private void jf() {
        if (this.m == null) {
            return;
        }
        float f = this.re;
        if (f < this.dm || f > this.lg) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.dm), Float.valueOf(this.lg), Float.valueOf(this.re)));
        }
    }

    private float q() {
        com.byazt.ya.re reVar = this.m;
        if (reVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / reVar.t()) / Math.abs(this.ix);
    }

    @MainThread
    public void ax() {
        this.st = true;
        iy();
        this.k = 0L;
        if (g() && mi() == ek()) {
            st(e());
        } else if (!g() && mi() == e()) {
            st(ek());
        }
        eb();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        ix();
        f();
    }

    public void dm() {
        this.m = null;
        this.dm = -2.1474836E9f;
        this.lg = 2.1474836E9f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        iy();
        if (this.m == null || !isRunning()) {
            return;
        }
        com.byazt.ya.eb.st("LottieValueAnimator#doFrame");
        float q = (this.k != 0 ? j - r1 : 0L) / q();
        float f = this.eb;
        if (g()) {
            q = -q;
        }
        float f2 = f + q;
        boolean z = !dm.l(f2, ek(), e());
        float f3 = this.eb;
        float ix = dm.ix(f2, ek(), e());
        this.eb = ix;
        if (this.v) {
            ix = (float) Math.floor(ix);
        }
        this.re = ix;
        this.k = j;
        if (!this.v || this.eb != f3) {
            l();
        }
        if (z) {
            if (getRepeatCount() == -1 || this.mi < getRepeatCount()) {
                st();
                this.mi++;
                if (getRepeatMode() == 2) {
                    this.l = !this.l;
                    lg();
                } else {
                    float e = g() ? e() : ek();
                    this.eb = e;
                    this.re = e;
                }
                this.k = j;
            } else {
                float ek = this.ix < 0.0f ? ek() : e();
                this.eb = ek;
                this.re = ek;
                f();
                ix(g());
            }
        }
        jf();
        com.byazt.ya.eb.ix("LottieValueAnimator#doFrame");
    }

    public float e() {
        com.byazt.ya.re reVar = this.m;
        if (reVar == null) {
            return 0.0f;
        }
        float f = this.lg;
        return f == 2.1474836E9f ? reVar.mi() : f;
    }

    public float ek() {
        com.byazt.ya.re reVar = this.m;
        if (reVar == null) {
            return 0.0f;
        }
        float f = this.dm;
        return f == -2.1474836E9f ? reVar.re() : f;
    }

    @MainThread
    public void f() {
        k(true);
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float ek;
        float e;
        float ek2;
        if (this.m == null) {
            return 0.0f;
        }
        if (g()) {
            ek = e() - this.re;
            e = e();
            ek2 = ek();
        } else {
            ek = this.re - ek();
            e = e();
            ek2 = ek();
        }
        return ek / (e - ek2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(re());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.byazt.ya.re reVar = this.m;
        if (reVar == null) {
            return 0L;
        }
        return (long) reVar.eb();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.st;
    }

    public void ix(float f) {
        st(this.dm, f);
    }

    public void iy() {
        if (isRunning()) {
            k(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void k(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.st = false;
        }
    }

    public void l(boolean z) {
        this.v = z;
    }

    public void lg() {
        l(-m());
    }

    public float m() {
        return this.ix;
    }

    public float mi() {
        return this.re;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float re() {
        com.byazt.ya.re reVar = this.m;
        if (reVar == null) {
            return 0.0f;
        }
        return (this.re - reVar.re()) / (this.m.mi() - this.m.re());
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.l) {
            return;
        }
        this.l = false;
        lg();
    }

    @MainThread
    public void sl() {
        f();
        ix(g());
    }

    public void st(com.byazt.ya.re reVar) {
        boolean z = this.m == null;
        this.m = reVar;
        if (z) {
            st(Math.max(this.dm, reVar.re()), Math.min(this.lg, reVar.mi()));
        } else {
            st((int) reVar.re(), (int) reVar.mi());
        }
        float f = this.re;
        this.re = 0.0f;
        this.eb = 0.0f;
        st((int) f);
        l();
    }

    @MainThread
    public void t() {
        f();
        k();
    }

    @MainThread
    public void v() {
        this.st = true;
        st(g());
        st((int) (g() ? e() : ek()));
        this.k = 0L;
        this.mi = 0;
        iy();
    }

    @Override // com.byazt.fn.st
    public void ix() {
        super.ix();
        ix(g());
    }

    public void l(float f) {
        this.ix = f;
    }

    public void st(float f) {
        if (this.eb == f) {
            return;
        }
        float ix = dm.ix(f, ek(), e());
        this.eb = ix;
        if (this.v) {
            ix = (float) Math.floor(ix);
        }
        this.re = ix;
        this.k = 0L;
        l();
    }

    public void st(int i) {
        st(i, (int) this.lg);
    }

    public void st(float f, float f2) {
        if (f <= f2) {
            com.byazt.ya.re reVar = this.m;
            float re = reVar == null ? -3.4028235E38f : reVar.re();
            com.byazt.ya.re reVar2 = this.m;
            float mi = reVar2 == null ? Float.MAX_VALUE : reVar2.mi();
            float ix = dm.ix(f, re, mi);
            float ix2 = dm.ix(f2, re, mi);
            if (ix == this.dm && ix2 == this.lg) {
                return;
            }
            this.dm = ix;
            this.lg = ix2;
            st((int) dm.ix(this.re, ix, ix2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }
}
