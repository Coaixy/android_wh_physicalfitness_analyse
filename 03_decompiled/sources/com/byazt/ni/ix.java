package com.byazt.ni;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.component.sdk.annotation.RestrictTo;

@com.byazt.od.st(st = {0, 1, 1383, 13})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {

    @ColorInt
    public int dm;
    public int eb;
    public String ix;
    public st k;
    public float l;

    @ColorInt
    public int lg;
    public float m;
    public float mi;
    public float re;
    public PointF sl;
    public String st;
    public PointF t;
    public boolean v;

    public enum st {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public ix(String str, String str2, float f, st stVar, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        st(str, str2, f, stVar, i, f2, f3, i2, i3, f4, z, pointF, pointF2);
    }

    public int hashCode() {
        int hashCode = (((((int) ((((this.st.hashCode() * 31) + this.ix.hashCode()) * 31) + this.l)) * 31) + this.k.ordinal()) * 31) + this.eb;
        long floatToRawIntBits = Float.floatToRawIntBits(this.re);
        return (((hashCode * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.dm;
    }

    public void st(String str, String str2, float f, st stVar, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.st = str;
        this.ix = str2;
        this.l = f;
        this.k = stVar;
        this.eb = i;
        this.re = f2;
        this.mi = f3;
        this.dm = i2;
        this.lg = i3;
        this.m = f4;
        this.v = z;
        this.sl = pointF;
        this.t = pointF2;
    }

    public ix() {
    }
}
