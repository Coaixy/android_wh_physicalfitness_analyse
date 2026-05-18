package com.byazt.tj;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.byazt.kx.q;
import com.byazt.pva.st;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements st.InterfaceC0251st, eb, v {
    public final com.byazt.pva.st<?, Float> ax;
    public final com.byazt.ya.dm dm;
    public com.byazt.pva.st<Float, Float> e;
    public com.byazt.pva.st<ColorFilter, ColorFilter> ek;
    public final Paint ix;
    public com.byazt.pva.l iy;
    public float l;
    public final float[] m;
    public final com.byazt.pva.st<?, Integer> sl;
    public final com.byazt.gj.l st;
    public final List<com.byazt.pva.st<?, Float>> t;
    public final com.byazt.pva.st<?, Float> v;
    public final PathMeasure k = new PathMeasure();
    public final Path eb = new Path();
    public final Path re = new Path();
    public final RectF mi = new RectF();
    public final List<C0281st> lg = new ArrayList();

    @com.byazt.od.st(st = {0, 1, 184, 230})
    /* renamed from: com.byazt.tj.st$st, reason: collision with other inner class name */
    public static final class C0281st {
        public final jf ix;
        public final List<t> st;

        private C0281st(jf jfVar) {
            this.st = new ArrayList();
            this.ix = jfVar;
        }
    }

    public st(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, Paint.Cap cap, Paint.Join join, float f, com.byazt.fu.k kVar, com.byazt.fu.ix ixVar, List<com.byazt.fu.ix> list, com.byazt.fu.ix ixVar2) {
        com.byazt.fr.st stVar = new com.byazt.fr.st(1);
        this.ix = stVar;
        this.l = 0.0f;
        this.dm = dmVar;
        this.st = lVar;
        stVar.setStyle(Paint.Style.STROKE);
        stVar.setStrokeCap(cap);
        stVar.setStrokeJoin(join);
        stVar.setStrokeMiter(f);
        this.sl = kVar.st();
        this.v = ixVar.st();
        if (ixVar2 == null) {
            this.ax = null;
        } else {
            this.ax = ixVar2.st();
        }
        this.t = new ArrayList(list.size());
        this.m = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.t.add(list.get(i).st());
        }
        lVar.st(this.sl);
        lVar.st(this.v);
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            lVar.st(this.t.get(i2));
        }
        com.byazt.pva.st<?, Float> stVar2 = this.ax;
        if (stVar2 != null) {
            lVar.st(stVar2);
        }
        this.sl.st(this);
        this.v.st(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.t.get(i3).st(this);
        }
        com.byazt.pva.st<?, Float> stVar3 = this.ax;
        if (stVar3 != null) {
            stVar3.st(this);
        }
        if (lVar.sl() != null) {
            com.byazt.pva.st<Float, Float> st = lVar.sl().st().st();
            this.e = st;
            st.st(this);
            lVar.st(this.e);
        }
        if (lVar.t() != null) {
            this.iy = new com.byazt.pva.l(this, lVar, lVar.t());
        }
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        this.dm.invalidateSelf();
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        jf jfVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            l lVar = list.get(size);
            if (lVar instanceof jf) {
                jf jfVar2 = (jf) lVar;
                if (jfVar2.getType() == q.st.INDIVIDUALLY) {
                    jfVar = jfVar2;
                }
            }
        }
        if (jfVar != null) {
            jfVar.st(this);
        }
        C0281st c0281st = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            l lVar2 = list2.get(size2);
            if (lVar2 instanceof jf) {
                jf jfVar3 = (jf) lVar2;
                if (jfVar3.getType() == q.st.INDIVIDUALLY) {
                    if (c0281st != null) {
                        this.lg.add(c0281st);
                    }
                    c0281st = new C0281st(jfVar3);
                    jfVar3.st(this);
                }
            }
            if (lVar2 instanceof t) {
                if (c0281st == null) {
                    c0281st = new C0281st(jfVar);
                }
                c0281st.st.add((t) lVar2);
            }
        }
        if (c0281st != null) {
            this.lg.add(c0281st);
        }
    }

    public void st(Canvas canvas, Matrix matrix, int i) {
        com.byazt.ya.eb.st("StrokeContent#draw");
        if (com.byazt.fn.lg.ix(matrix)) {
            com.byazt.ya.eb.ix("StrokeContent#draw");
            return;
        }
        this.ix.setAlpha(com.byazt.fn.dm.st((int) ((((i / 255.0f) * ((com.byazt.pva.re) this.sl).lg()) / 100.0f) * 255.0f), 0, 255));
        this.ix.setStrokeWidth(((com.byazt.pva.k) this.v).lg() * com.byazt.fn.lg.st(matrix));
        if (this.ix.getStrokeWidth() <= 0.0f) {
            com.byazt.ya.eb.ix("StrokeContent#draw");
            return;
        }
        st(matrix);
        com.byazt.pva.st<ColorFilter, ColorFilter> stVar = this.ek;
        if (stVar != null) {
            this.ix.setColorFilter(stVar.mi());
        }
        com.byazt.pva.st<Float, Float> stVar2 = this.e;
        if (stVar2 != null) {
            float floatValue = stVar2.mi().floatValue();
            if (floatValue == 0.0f) {
                this.ix.setMaskFilter(null);
            } else if (floatValue != this.l) {
                this.ix.setMaskFilter(this.st.ix(floatValue));
            }
            this.l = floatValue;
        }
        com.byazt.pva.l lVar = this.iy;
        if (lVar != null) {
            lVar.st(this.ix);
        }
        for (int i2 = 0; i2 < this.lg.size(); i2++) {
            C0281st c0281st = this.lg.get(i2);
            if (c0281st.ix != null) {
                st(canvas, c0281st, matrix);
            } else {
                com.byazt.ya.eb.st("StrokeContent#buildPath");
                this.eb.reset();
                for (int size = c0281st.st.size() - 1; size >= 0; size--) {
                    this.eb.addPath(((t) c0281st.st.get(size)).k(), matrix);
                }
                com.byazt.ya.eb.ix("StrokeContent#buildPath");
                com.byazt.ya.eb.st("StrokeContent#drawPath");
                canvas.drawPath(this.eb, this.ix);
                com.byazt.ya.eb.ix("StrokeContent#drawPath");
            }
        }
        com.byazt.ya.eb.ix("StrokeContent#draw");
    }

    private void st(Canvas canvas, C0281st c0281st, Matrix matrix) {
        float f;
        float f2;
        com.byazt.ya.eb.st("StrokeContent#applyTrimPath");
        if (c0281st.ix == null) {
            com.byazt.ya.eb.ix("StrokeContent#applyTrimPath");
            return;
        }
        this.eb.reset();
        for (int size = c0281st.st.size() - 1; size >= 0; size--) {
            this.eb.addPath(((t) c0281st.st.get(size)).k(), matrix);
        }
        float floatValue = c0281st.ix.ix().mi().floatValue() / 100.0f;
        float floatValue2 = c0281st.ix.l().mi().floatValue() / 100.0f;
        float floatValue3 = c0281st.ix.k().mi().floatValue() / 360.0f;
        if (floatValue < 0.01f && floatValue2 > 0.99f) {
            canvas.drawPath(this.eb, this.ix);
            com.byazt.ya.eb.ix("StrokeContent#applyTrimPath");
            return;
        }
        this.k.setPath(this.eb, false);
        float length = this.k.getLength();
        while (this.k.nextContour()) {
            length += this.k.getLength();
        }
        float f3 = floatValue3 * length;
        float f4 = (floatValue * length) + f3;
        float min = Math.min((floatValue2 * length) + f3, (f4 + length) - 1.0f);
        float f5 = 0.0f;
        for (int size2 = c0281st.st.size() - 1; size2 >= 0; size2--) {
            this.re.set(((t) c0281st.st.get(size2)).k());
            this.re.transform(matrix);
            this.k.setPath(this.re, false);
            float length2 = this.k.getLength();
            if (min > length) {
                float f6 = min - length;
                if (f6 < f5 + length2 && f5 < f6) {
                    f = f4 > length ? (f4 - length) / length2 : 0.0f;
                    f2 = Math.min(f6 / length2, 1.0f);
                    com.byazt.fn.lg.st(this.re, f, f2, 0.0f);
                    canvas.drawPath(this.re, this.ix);
                    f5 += length2;
                }
            }
            float f7 = f5 + length2;
            if (f7 >= f4 && f5 <= min) {
                if (f7 <= min && f4 < f5) {
                    canvas.drawPath(this.re, this.ix);
                } else {
                    f = f4 < f5 ? 0.0f : (f4 - f5) / length2;
                    f2 = min > f7 ? 1.0f : (min - f5) / length2;
                    com.byazt.fn.lg.st(this.re, f, f2, 0.0f);
                    canvas.drawPath(this.re, this.ix);
                }
            }
            f5 += length2;
        }
        com.byazt.ya.eb.ix("StrokeContent#applyTrimPath");
    }

    @Override // com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        com.byazt.ya.eb.st("StrokeContent#getBounds");
        this.eb.reset();
        for (int i = 0; i < this.lg.size(); i++) {
            C0281st c0281st = this.lg.get(i);
            for (int i2 = 0; i2 < c0281st.st.size(); i2++) {
                this.eb.addPath(((t) c0281st.st.get(i2)).k(), matrix);
            }
        }
        this.eb.computeBounds(this.mi, false);
        float lg = ((com.byazt.pva.k) this.v).lg();
        RectF rectF2 = this.mi;
        float f = lg / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.mi);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.byazt.ya.eb.ix("StrokeContent#getBounds");
    }

    private void st(Matrix matrix) {
        com.byazt.ya.eb.st("StrokeContent#applyDashPattern");
        if (this.t.isEmpty()) {
            com.byazt.ya.eb.ix("StrokeContent#applyDashPattern");
            return;
        }
        float st = com.byazt.fn.lg.st(matrix);
        for (int i = 0; i < this.t.size(); i++) {
            this.m[i] = this.t.get(i).mi().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.m;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.m;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.m;
            fArr3[i] = fArr3[i] * st;
        }
        com.byazt.pva.st<?, Float> stVar = this.ax;
        this.ix.setPathEffect(new DashPathEffect(this.m, stVar == null ? 0.0f : st * stVar.mi().floatValue()));
        com.byazt.ya.eb.ix("StrokeContent#applyDashPattern");
    }
}
