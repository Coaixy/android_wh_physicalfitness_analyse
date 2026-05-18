package com.byazt.tj;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.byazt.pva.st;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

@com.byazt.od.st(st = {0, 1, 184, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements st.InterfaceC0251st, eb, m, t, v {
    public final com.byazt.pva.st<Float, Float> dm;
    public final String eb;
    public final com.byazt.gj.l k;
    public final com.byazt.ya.dm l;
    public final com.byazt.pva.e lg;
    public k m;
    public final com.byazt.pva.st<Float, Float> mi;
    public final boolean re;
    public final Matrix st = new Matrix();
    public final Path ix = new Path();

    public e(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.sl slVar) {
        this.l = dmVar;
        this.k = lVar;
        this.eb = slVar.st();
        this.re = slVar.eb();
        com.byazt.pva.st<Float, Float> st = slVar.ix().st();
        this.mi = st;
        lVar.st(st);
        st.st(this);
        com.byazt.pva.st<Float, Float> st2 = slVar.l().st();
        this.dm = st2;
        lVar.st(st2);
        st2.st(this);
        com.byazt.pva.e m = slVar.k().m();
        this.lg = m;
        m.st(lVar);
        m.st(this);
    }

    @Override // com.byazt.tj.t
    public Path k() {
        Path k = this.m.k();
        this.ix.reset();
        float floatValue = this.mi.mi().floatValue();
        float floatValue2 = this.dm.mi().floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.st.set(this.lg.ix(i + floatValue2));
            this.ix.addPath(k, this.st);
        }
        return this.ix;
    }

    @Override // com.byazt.tj.m
    public void st(ListIterator<l> listIterator) {
        if (this.m != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.m = new k(this.l, this.k, "Repeater", this.re, arrayList, null);
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        this.m.st(list, list2);
    }

    @Override // com.byazt.tj.eb
    public void st(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.mi.mi().floatValue();
        float floatValue2 = this.dm.mi().floatValue();
        float floatValue3 = this.lg.ix().mi().floatValue() / 100.0f;
        float floatValue4 = this.lg.l().mi().floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.st.set(matrix);
            float f = i2;
            this.st.preConcat(this.lg.ix(f + floatValue2));
            this.m.st(canvas, this.st, (int) (i * com.byazt.fn.dm.st(floatValue3, floatValue4, f / floatValue)));
        }
    }

    @Override // com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        this.m.st(rectF, matrix, z);
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        this.l.invalidateSelf();
    }
}
