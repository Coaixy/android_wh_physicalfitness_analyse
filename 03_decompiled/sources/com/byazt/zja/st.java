package com.byazt.zja;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.byazt.ya.re;
import com.bytedance.component.sdk.annotation.FloatRange;

@com.byazt.od.st(st = {0, 1, 1517, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st<T> {
    public int ax;
    public PointF dm;
    public float e;
    public final Interpolator eb;
    public float ek;
    public T ix;
    public final Interpolator k;
    public final Interpolator l;
    public PointF lg;
    public final re m;
    public Float mi;
    public final float re;
    public float sl;
    public final T st;
    public int t;
    public float v;

    public st(re reVar, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.v = -3987645.8f;
        this.sl = -3987645.8f;
        this.t = 784923401;
        this.ax = 784923401;
        this.ek = Float.MIN_VALUE;
        this.e = Float.MIN_VALUE;
        this.dm = null;
        this.lg = null;
        this.m = reVar;
        this.st = t;
        this.ix = t2;
        this.l = interpolator;
        this.k = null;
        this.eb = null;
        this.re = f;
        this.mi = f2;
    }

    public int dm() {
        if (this.t == 784923401) {
            this.t = ((Integer) this.st).intValue();
        }
        return this.t;
    }

    public boolean eb() {
        return this.l == null && this.k == null && this.eb == null;
    }

    public float k() {
        if (this.m == null) {
            return 1.0f;
        }
        if (this.e == Float.MIN_VALUE) {
            if (this.mi == null) {
                this.e = 1.0f;
            } else {
                this.e = l() + ((this.mi.floatValue() - this.re) / this.m.f());
            }
        }
        return this.e;
    }

    public float l() {
        re reVar = this.m;
        if (reVar == null) {
            return 0.0f;
        }
        if (this.ek == Float.MIN_VALUE) {
            this.ek = (this.re - reVar.re()) / this.m.f();
        }
        return this.ek;
    }

    public int lg() {
        if (this.ax == 784923401) {
            this.ax = ((Integer) this.ix).intValue();
        }
        return this.ax;
    }

    public float mi() {
        if (this.sl == -3987645.8f) {
            this.sl = ((Float) this.ix).floatValue();
        }
        return this.sl;
    }

    public float re() {
        if (this.v == -3987645.8f) {
            this.v = ((Float) this.st).floatValue();
        }
        return this.v;
    }

    public st<T> st(T t, T t2) {
        return new st<>(t, t2);
    }

    public String toString() {
        return "Keyframe{startValue=" + this.st + ", endValue=" + this.ix + ", startFrame=" + this.re + ", endFrame=" + this.mi + ", interpolator=" + this.l + '}';
    }

    public boolean st(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        return f >= l() && f < k();
    }

    public st(re reVar, T t, T t2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.v = -3987645.8f;
        this.sl = -3987645.8f;
        this.t = 784923401;
        this.ax = 784923401;
        this.ek = Float.MIN_VALUE;
        this.e = Float.MIN_VALUE;
        this.dm = null;
        this.lg = null;
        this.m = reVar;
        this.st = t;
        this.ix = t2;
        this.l = null;
        this.k = interpolator;
        this.eb = interpolator2;
        this.re = f;
        this.mi = f2;
    }

    public st(re reVar, T t, T t2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.v = -3987645.8f;
        this.sl = -3987645.8f;
        this.t = 784923401;
        this.ax = 784923401;
        this.ek = Float.MIN_VALUE;
        this.e = Float.MIN_VALUE;
        this.dm = null;
        this.lg = null;
        this.m = reVar;
        this.st = t;
        this.ix = t2;
        this.l = interpolator;
        this.k = interpolator2;
        this.eb = interpolator3;
        this.re = f;
        this.mi = f2;
    }

    public st(T t) {
        this.v = -3987645.8f;
        this.sl = -3987645.8f;
        this.t = 784923401;
        this.ax = 784923401;
        this.ek = Float.MIN_VALUE;
        this.e = Float.MIN_VALUE;
        this.dm = null;
        this.lg = null;
        this.m = null;
        this.st = t;
        this.ix = t;
        this.l = null;
        this.k = null;
        this.eb = null;
        this.re = Float.MIN_VALUE;
        this.mi = Float.valueOf(Float.MAX_VALUE);
    }

    private st(T t, T t2) {
        this.v = -3987645.8f;
        this.sl = -3987645.8f;
        this.t = 784923401;
        this.ax = 784923401;
        this.ek = Float.MIN_VALUE;
        this.e = Float.MIN_VALUE;
        this.dm = null;
        this.lg = null;
        this.m = null;
        this.st = t;
        this.ix = t2;
        this.l = null;
        this.k = null;
        this.eb = null;
        this.re = Float.MIN_VALUE;
        this.mi = Float.valueOf(Float.MAX_VALUE);
    }
}
