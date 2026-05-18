package com.byazt.tj;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.byazt.pva.st;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements st.InterfaceC0251st, eb, v {
    public final com.byazt.pva.st<PointF, PointF> ax;
    public final Paint dm;
    public com.byazt.pva.st<ColorFilter, ColorFilter> e;
    public final com.byazt.pva.st<PointF, PointF> ek;
    public final com.byazt.ya.dm f;
    public com.byazt.pva.st<Float, Float> g;
    public final String ix;
    public com.byazt.pva.iy iy;
    public com.byazt.pva.l jf;
    public final com.byazt.gj.l k;
    public final boolean l;
    public final RectF lg;
    public final List<t> m;
    public final Path mi;
    public final int q;
    public final com.byazt.pva.st<com.byazt.kx.k, com.byazt.kx.k> sl;
    public float st;
    public final com.byazt.pva.st<Integer, Integer> t;
    public final com.byazt.kx.mi v;
    public final LongSparseArray<LinearGradient> eb = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> re = new LongSparseArray<>();

    public dm(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar, com.byazt.kx.eb ebVar) {
        Path path = new Path();
        this.mi = path;
        this.dm = new com.byazt.fr.st(1);
        this.lg = new RectF();
        this.m = new ArrayList();
        this.st = 0.0f;
        this.k = lVar;
        this.ix = ebVar.st();
        this.l = ebVar.dm();
        this.f = dmVar;
        this.v = ebVar.ix();
        path.setFillType(ebVar.l());
        this.q = (int) (reVar.eb() / 32.0f);
        com.byazt.pva.st<com.byazt.kx.k, com.byazt.kx.k> st = ebVar.k().st();
        this.sl = st;
        st.st(this);
        lVar.st(st);
        com.byazt.pva.st<Integer, Integer> st2 = ebVar.eb().st();
        this.t = st2;
        st2.st(this);
        lVar.st(st2);
        com.byazt.pva.st<PointF, PointF> st3 = ebVar.re().st();
        this.ax = st3;
        st3.st(this);
        lVar.st(st3);
        com.byazt.pva.st<PointF, PointF> st4 = ebVar.mi().st();
        this.ek = st4;
        st4.st(this);
        lVar.st(st4);
        if (lVar.sl() != null) {
            com.byazt.pva.st<Float, Float> st5 = lVar.sl().st().st();
            this.g = st5;
            st5.st(this);
            lVar.st(this.g);
        }
        if (lVar.t() != null) {
            this.jf = new com.byazt.pva.l(this, lVar, lVar.t());
        }
    }

    private LinearGradient ix() {
        long k = k();
        LinearGradient linearGradient = this.eb.get(k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF mi = this.ax.mi();
        PointF mi2 = this.ek.mi();
        com.byazt.kx.k mi3 = this.sl.mi();
        LinearGradient linearGradient2 = new LinearGradient(mi.x, mi.y, mi2.x, mi2.y, st(mi3.ix()), mi3.st(), Shader.TileMode.CLAMP);
        this.eb.put(k, linearGradient2);
        return linearGradient2;
    }

    private int k() {
        int round = Math.round(this.ax.dm() * this.q);
        int round2 = Math.round(this.ek.dm() * this.q);
        int round3 = Math.round(this.sl.dm() * this.q);
        int i = round != 0 ? round * 527 : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    private RadialGradient l() {
        long k = k();
        RadialGradient radialGradient = this.re.get(k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF mi = this.ax.mi();
        PointF mi2 = this.ek.mi();
        com.byazt.kx.k mi3 = this.sl.mi();
        int[] st = st(mi3.ix());
        float[] st2 = mi3.st();
        float f = mi.x;
        float f2 = mi.y;
        float hypot = (float) Math.hypot(mi2.x - f, mi2.y - f2);
        if (hypot <= 0.0f) {
            hypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, hypot, st, st2, Shader.TileMode.CLAMP);
        this.re.put(k, radialGradient2);
        return radialGradient2;
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        this.f.invalidateSelf();
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        for (int i = 0; i < list2.size(); i++) {
            l lVar = list2.get(i);
            if (lVar instanceof t) {
                this.m.add((t) lVar);
            }
        }
    }

    @Override // com.byazt.tj.eb
    public void st(Canvas canvas, Matrix matrix, int i) {
        Shader l;
        if (this.l) {
            return;
        }
        com.byazt.ya.eb.st("GradientFillContent#draw");
        this.mi.reset();
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            this.mi.addPath(this.m.get(i2).k(), matrix);
        }
        this.mi.computeBounds(this.lg, false);
        if (this.v == com.byazt.kx.mi.LINEAR) {
            l = ix();
        } else {
            l = l();
        }
        l.setLocalMatrix(matrix);
        this.dm.setShader(l);
        com.byazt.pva.st<ColorFilter, ColorFilter> stVar = this.e;
        if (stVar != null) {
            this.dm.setColorFilter(stVar.mi());
        }
        com.byazt.pva.st<Float, Float> stVar2 = this.g;
        if (stVar2 != null) {
            float floatValue = stVar2.mi().floatValue();
            if (floatValue == 0.0f) {
                this.dm.setMaskFilter(null);
            } else if (floatValue != this.st) {
                this.dm.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.st = floatValue;
        }
        com.byazt.pva.l lVar = this.jf;
        if (lVar != null) {
            lVar.st(this.dm);
        }
        this.dm.setAlpha(com.byazt.fn.dm.st((int) ((((i / 255.0f) * this.t.mi().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.mi, this.dm);
        com.byazt.ya.eb.ix("GradientFillContent#draw");
    }

    @Override // com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        this.mi.reset();
        for (int i = 0; i < this.m.size(); i++) {
            this.mi.addPath(this.m.get(i).k(), matrix);
        }
        this.mi.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] st(int[] iArr) {
        com.byazt.pva.iy iyVar = this.iy;
        if (iyVar != null) {
            Integer[] numArr = (Integer[]) iyVar.mi();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }
}
