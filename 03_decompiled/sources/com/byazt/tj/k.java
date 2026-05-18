package com.byazt.tj;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.byazt.pva.st;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements st.InterfaceC0251st, eb, t {
    public final List<l> dm;
    public final RectF eb;
    public final RectF ix;
    public final Path k;
    public final Matrix l;
    public final com.byazt.ya.dm lg;
    public List<t> m;
    public final boolean mi;
    public final String re;
    public final Paint st;
    public com.byazt.pva.e v;

    public k(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.e eVar, com.byazt.ya.re reVar) {
        this(dmVar, lVar, eVar.st(), eVar.l(), st(dmVar, reVar, lVar, eVar.ix()), st(eVar.ix()));
    }

    private boolean eb() {
        int i = 0;
        for (int i2 = 0; i2 < this.dm.size(); i2++) {
            if ((this.dm.get(i2) instanceof eb) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    private static List<l> st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar, List<com.byazt.kx.l> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            l st = list.get(i).st(dmVar, reVar, lVar);
            if (st != null) {
                arrayList.add(st);
            }
        }
        return arrayList;
    }

    public List<t> ix() {
        if (this.m == null) {
            this.m = new ArrayList();
            for (int i = 0; i < this.dm.size(); i++) {
                l lVar = this.dm.get(i);
                if (lVar instanceof t) {
                    this.m.add((t) lVar);
                }
            }
        }
        return this.m;
    }

    @Override // com.byazt.tj.t
    public Path k() {
        this.l.reset();
        com.byazt.pva.e eVar = this.v;
        if (eVar != null) {
            this.l.set(eVar.k());
        }
        this.k.reset();
        if (this.mi) {
            return this.k;
        }
        for (int size = this.dm.size() - 1; size >= 0; size--) {
            l lVar = this.dm.get(size);
            if (lVar instanceof t) {
                this.k.addPath(((t) lVar).k(), this.l);
            }
        }
        return this.k;
    }

    public Matrix l() {
        com.byazt.pva.e eVar = this.v;
        if (eVar != null) {
            return eVar.k();
        }
        this.l.reset();
        return this.l;
    }

    public k(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, String str, boolean z, List<l> list, com.byazt.fu.sl slVar) {
        this.st = new com.byazt.fr.st();
        this.ix = new RectF();
        this.l = new Matrix();
        this.k = new Path();
        this.eb = new RectF();
        this.re = str;
        this.lg = dmVar;
        this.mi = z;
        this.dm = list;
        if (slVar != null) {
            com.byazt.pva.e m = slVar.m();
            this.v = m;
            m.st(lVar);
            this.v.st(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            l lVar2 = list.get(size);
            if (lVar2 instanceof m) {
                arrayList.add((m) lVar2);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((m) arrayList.get(size2)).st(list.listIterator(list.size()));
        }
    }

    public static com.byazt.fu.sl st(List<com.byazt.kx.l> list) {
        for (int i = 0; i < list.size(); i++) {
            com.byazt.kx.l lVar = list.get(i);
            if (lVar instanceof com.byazt.fu.sl) {
                return (com.byazt.fu.sl) lVar;
            }
        }
        return null;
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        this.lg.invalidateSelf();
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.dm.size());
        arrayList.addAll(list);
        for (int size = this.dm.size() - 1; size >= 0; size--) {
            l lVar = this.dm.get(size);
            lVar.st(arrayList, this.dm.subList(0, size));
            arrayList.add(lVar);
        }
    }

    @Override // com.byazt.tj.eb
    public void st(Canvas canvas, Matrix matrix, int i) {
        if (this.mi) {
            return;
        }
        this.l.set(matrix);
        com.byazt.pva.e eVar = this.v;
        if (eVar != null) {
            this.l.preConcat(eVar.k());
            i = (int) (((((this.v.st() == null ? 100 : this.v.st().mi().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.lg.m() && eb() && i != 255;
        if (z) {
            this.ix.set(0.0f, 0.0f, 0.0f, 0.0f);
            st(this.ix, this.l, true);
            this.st.setAlpha(i);
            com.byazt.fn.lg.st(canvas, this.ix, this.st);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.dm.size() - 1; size >= 0; size--) {
            l lVar = this.dm.get(size);
            if (lVar instanceof eb) {
                ((eb) lVar).st(canvas, this.l, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        this.l.set(matrix);
        com.byazt.pva.e eVar = this.v;
        if (eVar != null) {
            this.l.preConcat(eVar.k());
        }
        this.eb.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.dm.size() - 1; size >= 0; size--) {
            l lVar = this.dm.get(size);
            if (lVar instanceof eb) {
                ((eb) lVar).st(this.eb, this.l, z);
                rectF.union(this.eb);
            }
        }
    }
}
