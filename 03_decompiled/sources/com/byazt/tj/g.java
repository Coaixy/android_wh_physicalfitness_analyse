package com.byazt.tj;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

@com.byazt.od.st(st = {0, 1, 184, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g extends st {
    public com.byazt.pva.st<ColorFilter, ColorFilter> dm;
    public final String eb;
    public final com.byazt.gj.l k;
    public final com.byazt.pva.st<Integer, Integer> mi;
    public final boolean re;

    public g(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.f fVar) {
        super(dmVar, lVar, fVar.mi().st(), fVar.dm().st(), fVar.lg(), fVar.l(), fVar.k(), fVar.eb(), fVar.re());
        this.k = lVar;
        this.eb = fVar.st();
        this.re = fVar.m();
        com.byazt.pva.st<Integer, Integer> st = fVar.ix().st();
        this.mi = st;
        st.st(this);
        lVar.st(st);
    }

    @Override // com.byazt.tj.st, com.byazt.tj.eb
    public void st(Canvas canvas, Matrix matrix, int i) {
        if (this.re) {
            return;
        }
        this.ix.setColor(((com.byazt.pva.ix) this.mi).lg());
        com.byazt.pva.st<ColorFilter, ColorFilter> stVar = this.dm;
        if (stVar != null) {
            this.ix.setColorFilter(stVar.mi());
        }
        super.st(canvas, matrix, i);
    }
}
