package com.byazt.tj;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.byazt.pva.st;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements st.InterfaceC0251st, eb, v {
    public final com.byazt.pva.st<Integer, Integer> dm;
    public final String eb;
    public final Path ix;
    public final com.byazt.gj.l k;
    public final Paint l;
    public final com.byazt.pva.st<Integer, Integer> lg;
    public com.byazt.pva.st<ColorFilter, ColorFilter> m;
    public final List<t> mi;
    public final boolean re;
    public com.byazt.pva.st<Float, Float> sl;
    public float st;
    public com.byazt.pva.l t;
    public final com.byazt.ya.dm v;

    public mi(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.ek ekVar) {
        Path path = new Path();
        this.ix = path;
        this.l = new com.byazt.fr.st(1);
        this.mi = new ArrayList();
        this.k = lVar;
        this.eb = ekVar.st();
        this.re = ekVar.eb();
        this.v = dmVar;
        if (lVar.sl() != null) {
            com.byazt.pva.st<Float, Float> st = lVar.sl().st().st();
            this.sl = st;
            st.st(this);
            lVar.st(this.sl);
        }
        if (lVar.t() != null) {
            this.t = new com.byazt.pva.l(this, lVar, lVar.t());
        }
        if (ekVar.ix() == null || ekVar.l() == null) {
            this.dm = null;
            this.lg = null;
            return;
        }
        path.setFillType(ekVar.k());
        com.byazt.pva.st<Integer, Integer> st2 = ekVar.ix().st();
        this.dm = st2;
        st2.st(this);
        lVar.st(st2);
        com.byazt.pva.st<Integer, Integer> st3 = ekVar.l().st();
        this.lg = st3;
        st3.st(this);
        lVar.st(st3);
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        this.v.invalidateSelf();
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        for (int i = 0; i < list2.size(); i++) {
            l lVar = list2.get(i);
            if (lVar instanceof t) {
                this.mi.add((t) lVar);
            }
        }
    }

    @Override // com.byazt.tj.eb
    public void st(Canvas canvas, Matrix matrix, int i) {
        if (this.re) {
            return;
        }
        com.byazt.ya.eb.st("FillContent#draw");
        this.l.setColor((com.byazt.fn.dm.st((int) ((((i / 255.0f) * this.lg.mi().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.byazt.pva.ix) this.dm).lg() & ViewCompat.MEASURED_SIZE_MASK));
        com.byazt.pva.st<ColorFilter, ColorFilter> stVar = this.m;
        if (stVar != null) {
            this.l.setColorFilter(stVar.mi());
        }
        com.byazt.pva.st<Float, Float> stVar2 = this.sl;
        if (stVar2 != null) {
            float floatValue = stVar2.mi().floatValue();
            if (floatValue == 0.0f) {
                this.l.setMaskFilter(null);
            } else if (floatValue != this.st) {
                this.l.setMaskFilter(this.k.ix(floatValue));
            }
            this.st = floatValue;
        }
        com.byazt.pva.l lVar = this.t;
        if (lVar != null) {
            lVar.st(this.l);
        }
        this.ix.reset();
        for (int i2 = 0; i2 < this.mi.size(); i2++) {
            this.ix.addPath(this.mi.get(i2).k(), matrix);
        }
        canvas.drawPath(this.ix, this.l);
        com.byazt.ya.eb.ix("FillContent#draw");
    }

    @Override // com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        this.ix.reset();
        for (int i = 0; i < this.mi.size(); i++) {
            this.ix.addPath(this.mi.get(i).k(), matrix);
        }
        this.ix.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
