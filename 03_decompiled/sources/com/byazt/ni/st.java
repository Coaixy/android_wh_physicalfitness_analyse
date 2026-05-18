package com.byazt.ni;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.RestrictTo;

@com.byazt.od.st(st = {0, 1, 1383, 16})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final PointF ix;
    public final PointF l;
    public final PointF st;

    public st() {
        this.st = new PointF();
        this.ix = new PointF();
        this.l = new PointF();
    }

    public void ix(float f, float f2) {
        this.ix.set(f, f2);
    }

    public void l(float f, float f2) {
        this.l.set(f, f2);
    }

    public void st(float f, float f2) {
        this.st.set(f, f2);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.l.x), Float.valueOf(this.l.y), Float.valueOf(this.st.x), Float.valueOf(this.st.y), Float.valueOf(this.ix.x), Float.valueOf(this.ix.y));
    }

    public PointF ix() {
        return this.ix;
    }

    public PointF l() {
        return this.l;
    }

    public PointF st() {
        return this.st;
    }

    public st(PointF pointF, PointF pointF2, PointF pointF3) {
        this.st = pointF;
        this.ix = pointF2;
        this.l = pointF3;
    }
}
