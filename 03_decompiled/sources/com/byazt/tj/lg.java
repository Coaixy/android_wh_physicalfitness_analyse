package com.byazt.tj;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;

@com.byazt.od.st(st = {0, 1, 184, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends st {
    public com.byazt.pva.iy ax;
    public final RectF dm;
    public final boolean eb;
    public final String k;
    public final com.byazt.kx.mi lg;
    public final int m;
    public final LongSparseArray<RadialGradient> mi;
    public final LongSparseArray<LinearGradient> re;
    public final com.byazt.pva.st<PointF, PointF> sl;
    public final com.byazt.pva.st<PointF, PointF> t;
    public final com.byazt.pva.st<com.byazt.kx.k, com.byazt.kx.k> v;

    public lg(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.re reVar) {
        super(dmVar, lVar, reVar.dm().st(), reVar.lg().st(), reVar.sl(), reVar.k(), reVar.mi(), reVar.m(), reVar.v());
        this.re = new LongSparseArray<>();
        this.mi = new LongSparseArray<>();
        this.dm = new RectF();
        this.k = reVar.st();
        this.lg = reVar.ix();
        this.eb = reVar.t();
        this.m = (int) (dmVar.gi().eb() / 32.0f);
        com.byazt.pva.st<com.byazt.kx.k, com.byazt.kx.k> st = reVar.l().st();
        this.v = st;
        st.st(this);
        lVar.st(st);
        com.byazt.pva.st<PointF, PointF> st2 = reVar.eb().st();
        this.sl = st2;
        st2.st(this);
        lVar.st(st2);
        com.byazt.pva.st<PointF, PointF> st3 = reVar.re().st();
        this.t = st3;
        st3.st(this);
        lVar.st(st3);
    }

    private LinearGradient ix() {
        long k = k();
        LinearGradient linearGradient = this.re.get(k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF mi = this.sl.mi();
        PointF mi2 = this.t.mi();
        com.byazt.kx.k mi3 = this.v.mi();
        LinearGradient linearGradient2 = new LinearGradient(mi.x, mi.y, mi2.x, mi2.y, st(mi3.ix()), mi3.st(), Shader.TileMode.CLAMP);
        this.re.put(k, linearGradient2);
        return linearGradient2;
    }

    private int k() {
        int round = Math.round(this.sl.dm() * this.m);
        int round2 = Math.round(this.t.dm() * this.m);
        int round3 = Math.round(this.v.dm() * this.m);
        int i = round != 0 ? round * 527 : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    private RadialGradient l() {
        long k = k();
        RadialGradient radialGradient = this.mi.get(k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF mi = this.sl.mi();
        PointF mi2 = this.t.mi();
        com.byazt.kx.k mi3 = this.v.mi();
        int[] st = st(mi3.ix());
        float[] st2 = mi3.st();
        RadialGradient radialGradient2 = new RadialGradient(mi.x, mi.y, (float) Math.hypot(mi2.x - r7, mi2.y - r8), st, st2, Shader.TileMode.CLAMP);
        this.mi.put(k, radialGradient2);
        return radialGradient2;
    }

    @Override // com.byazt.tj.st, com.byazt.tj.eb
    public void st(Canvas canvas, Matrix matrix, int i) {
        if (this.eb) {
            return;
        }
        st(this.dm, matrix, false);
        Shader ix = this.lg == com.byazt.kx.mi.LINEAR ? ix() : l();
        ix.setLocalMatrix(matrix);
        this.ix.setShader(ix);
        super.st(canvas, matrix, i);
    }

    private int[] st(int[] iArr) {
        com.byazt.pva.iy iyVar = this.ax;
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
