package com.byazt.pva;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.byazt.pva.st;

@com.byazt.od.st(st = {0, 1, 1302, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {
    public st<?, Float> ax;
    public st<com.byazt.zja.k, com.byazt.zja.k> dm;
    public final float[] eb;
    public final Matrix ix;
    public final Matrix k;
    public final Matrix l;
    public st<Float, Float> lg;
    public st<Integer, Integer> m;
    public st<?, PointF> mi;
    public st<PointF, PointF> re;
    public k sl;
    public final Matrix st = new Matrix();
    public st<?, Float> t;
    public k v;

    public e(com.byazt.fu.sl slVar) {
        this.re = slVar.st() == null ? null : slVar.st().st();
        this.mi = slVar.ix() == null ? null : slVar.ix().st();
        this.dm = slVar.l() == null ? null : slVar.l().st();
        this.lg = slVar.k() == null ? null : slVar.k().st();
        k kVar = slVar.dm() == null ? null : (k) slVar.dm().st();
        this.v = kVar;
        if (kVar != null) {
            this.ix = new Matrix();
            this.l = new Matrix();
            this.k = new Matrix();
            this.eb = new float[9];
        } else {
            this.ix = null;
            this.l = null;
            this.k = null;
            this.eb = null;
        }
        this.sl = slVar.lg() == null ? null : (k) slVar.lg().st();
        if (slVar.eb() != null) {
            this.m = slVar.eb().st();
        }
        if (slVar.re() != null) {
            this.t = slVar.re().st();
        } else {
            this.t = null;
        }
        if (slVar.mi() != null) {
            this.ax = slVar.mi().st();
        } else {
            this.ax = null;
        }
    }

    private void eb() {
        for (int i = 0; i < 9; i++) {
            this.eb[i] = 0.0f;
        }
    }

    public st<?, Float> ix() {
        return this.t;
    }

    public Matrix k() {
        PointF mi;
        PointF mi2;
        this.st.reset();
        st<?, PointF> stVar = this.mi;
        if (stVar != null && (mi2 = stVar.mi()) != null) {
            float f = mi2.x;
            if (f != 0.0f || mi2.y != 0.0f) {
                this.st.preTranslate(f, mi2.y);
            }
        }
        st<Float, Float> stVar2 = this.lg;
        if (stVar2 != null) {
            float floatValue = stVar2 instanceof iy ? stVar2.mi().floatValue() : ((k) stVar2).lg();
            if (floatValue != 0.0f) {
                this.st.preRotate(floatValue);
            }
        }
        if (this.v != null) {
            float cos = this.sl == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.lg()) + 90.0f));
            float sin = this.sl == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.lg()) + 90.0f));
            float tan = (float) Math.tan(Math.toRadians(r0.lg()));
            eb();
            float[] fArr = this.eb;
            fArr[0] = cos;
            fArr[1] = sin;
            float f2 = -sin;
            fArr[3] = f2;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.ix.setValues(fArr);
            eb();
            float[] fArr2 = this.eb;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.l.setValues(fArr2);
            eb();
            float[] fArr3 = this.eb;
            fArr3[0] = cos;
            fArr3[1] = f2;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.k.setValues(fArr3);
            this.l.preConcat(this.ix);
            this.k.preConcat(this.l);
            this.st.preConcat(this.k);
        }
        st<com.byazt.zja.k, com.byazt.zja.k> stVar3 = this.dm;
        if (stVar3 != null) {
            com.byazt.zja.k mi3 = stVar3.mi();
            if (mi3.st() != 1.0f || mi3.ix() != 1.0f) {
                this.st.preScale(mi3.st(), mi3.ix());
            }
        }
        st<PointF, PointF> stVar4 = this.re;
        if (stVar4 != null && (((mi = stVar4.mi()) != null && mi.x != 0.0f) || mi.y != 0.0f)) {
            this.st.preTranslate(-mi.x, -mi.y);
        }
        return this.st;
    }

    public st<?, Float> l() {
        return this.ax;
    }

    public void st(com.byazt.gj.l lVar) {
        lVar.st(this.m);
        lVar.st(this.t);
        lVar.st(this.ax);
        lVar.st(this.re);
        lVar.st(this.mi);
        lVar.st(this.dm);
        lVar.st(this.lg);
        lVar.st(this.v);
        lVar.st(this.sl);
    }

    public Matrix ix(float f) {
        st<?, PointF> stVar = this.mi;
        PointF mi = stVar == null ? null : stVar.mi();
        st<com.byazt.zja.k, com.byazt.zja.k> stVar2 = this.dm;
        com.byazt.zja.k mi2 = stVar2 == null ? null : stVar2.mi();
        this.st.reset();
        if (mi != null) {
            this.st.preTranslate(mi.x * f, mi.y * f);
        }
        if (mi2 != null) {
            double d = f;
            this.st.preScale((float) Math.pow(mi2.st(), d), (float) Math.pow(mi2.ix(), d));
        }
        st<Float, Float> stVar3 = this.lg;
        if (stVar3 != null) {
            float floatValue = stVar3.mi().floatValue();
            st<PointF, PointF> stVar4 = this.re;
            PointF mi3 = stVar4 != null ? stVar4.mi() : null;
            this.st.preRotate(floatValue * f, mi3 == null ? 0.0f : mi3.x, mi3 != null ? mi3.y : 0.0f);
        }
        return this.st;
    }

    public void st(st.InterfaceC0251st interfaceC0251st) {
        st<Integer, Integer> stVar = this.m;
        if (stVar != null) {
            stVar.st(interfaceC0251st);
        }
        st<?, Float> stVar2 = this.t;
        if (stVar2 != null) {
            stVar2.st(interfaceC0251st);
        }
        st<?, Float> stVar3 = this.ax;
        if (stVar3 != null) {
            stVar3.st(interfaceC0251st);
        }
        st<PointF, PointF> stVar4 = this.re;
        if (stVar4 != null) {
            stVar4.st(interfaceC0251st);
        }
        st<?, PointF> stVar5 = this.mi;
        if (stVar5 != null) {
            stVar5.st(interfaceC0251st);
        }
        st<com.byazt.zja.k, com.byazt.zja.k> stVar6 = this.dm;
        if (stVar6 != null) {
            stVar6.st(interfaceC0251st);
        }
        st<Float, Float> stVar7 = this.lg;
        if (stVar7 != null) {
            stVar7.st(interfaceC0251st);
        }
        k kVar = this.v;
        if (kVar != null) {
            kVar.st(interfaceC0251st);
        }
        k kVar2 = this.sl;
        if (kVar2 != null) {
            kVar2.st(interfaceC0251st);
        }
    }

    public void st(float f) {
        st<Integer, Integer> stVar = this.m;
        if (stVar != null) {
            stVar.st(f);
        }
        st<?, Float> stVar2 = this.t;
        if (stVar2 != null) {
            stVar2.st(f);
        }
        st<?, Float> stVar3 = this.ax;
        if (stVar3 != null) {
            stVar3.st(f);
        }
        st<PointF, PointF> stVar4 = this.re;
        if (stVar4 != null) {
            stVar4.st(f);
        }
        st<?, PointF> stVar5 = this.mi;
        if (stVar5 != null) {
            stVar5.st(f);
        }
        st<com.byazt.zja.k, com.byazt.zja.k> stVar6 = this.dm;
        if (stVar6 != null) {
            stVar6.st(f);
        }
        st<Float, Float> stVar7 = this.lg;
        if (stVar7 != null) {
            stVar7.st(f);
        }
        k kVar = this.v;
        if (kVar != null) {
            kVar.st(f);
        }
        k kVar2 = this.sl;
        if (kVar2 != null) {
            kVar2.st(f);
        }
    }

    public st<?, Integer> st() {
        return this.m;
    }
}
