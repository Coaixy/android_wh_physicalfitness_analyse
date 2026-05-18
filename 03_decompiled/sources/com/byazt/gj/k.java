package com.byazt.gj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.byazt.gj.dm;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 28, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends l {
    public final List<l> dm;
    public final RectF lg;
    public final RectF m;
    public com.byazt.pva.st<Float, Float> mi;
    public boolean sl;
    public final Paint v;

    @com.byazt.od.st(st = {0, 1, 28, 102})
    /* renamed from: com.byazt.gj.k$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[dm.ix.values().length];
            st = iArr;
            try {
                iArr[dm.ix.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[dm.ix.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public k(com.byazt.ya.dm dmVar, dm dmVar2, List<dm> list, com.byazt.ya.re reVar, Context context) {
        super(dmVar, dmVar2);
        int i;
        l lVar;
        dm.ix sl;
        int i2;
        this.dm = new ArrayList();
        this.lg = new RectF();
        this.m = new RectF();
        this.v = new Paint();
        this.sl = true;
        com.byazt.fu.ix jf = dmVar2.jf();
        if (jf != null) {
            com.byazt.pva.st<Float, Float> st = jf.st();
            this.mi = st;
            st(st);
            this.mi.st(this);
        } else {
            this.mi = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(reVar.ax().size());
        int size = list.size() - 1;
        l lVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            dm dmVar3 = list.get(size);
            l st2 = l.st(this, dmVar3, dmVar, reVar, context);
            if (st2 != null) {
                longSparseArray.put(st2.k().eb(), st2);
                if (lVar2 != null) {
                    lVar2.st(st2);
                    lVar2 = null;
                } else {
                    this.dm.add(0, st2);
                    if (dmVar3 != null && (sl = dmVar3.sl()) != null && ((i2 = AnonymousClass1.st[sl.ordinal()]) == 1 || i2 == 2)) {
                        lVar2 = st2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            l lVar3 = (l) longSparseArray.get(longSparseArray.keyAt(i));
            if (lVar3 != null && (lVar = (l) longSparseArray.get(lVar3.k().t())) != null) {
                lVar3.ix(lVar);
            }
        }
    }

    public List<l> ax() {
        return this.dm;
    }

    public void ix(boolean z) {
        this.sl = z;
    }

    @Override // com.byazt.gj.l
    public void st(boolean z) {
        super.st(z);
        Iterator<l> it = this.dm.iterator();
        while (it.hasNext()) {
            it.next().st(z);
        }
    }

    @Override // com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        super.ix(canvas, matrix, i);
        com.byazt.ya.eb.st("CompositionLayer#draw");
        this.m.set(0.0f, 0.0f, this.l.dm(), this.l.lg());
        matrix.mapRect(this.m);
        boolean z = this.ix.m() && this.dm.size() > 1 && i != 255;
        if (z) {
            this.v.setAlpha(i);
            com.byazt.fn.lg.st(canvas, this.m, this.v);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.dm.size() - 1; size >= 0; size--) {
            if (((this.sl || !"__container".equals(this.l.re())) && !this.m.isEmpty()) ? canvas.clipRect(this.m) : true) {
                this.dm.get(size).st(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.byazt.ya.eb.ix("CompositionLayer#draw");
    }

    @Override // com.byazt.gj.l, com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        super.st(rectF, matrix, z);
        for (int size = this.dm.size() - 1; size >= 0; size--) {
            this.lg.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.dm.get(size).st(this.lg, this.st, true);
            rectF.union(this.lg);
        }
    }

    @Override // com.byazt.gj.l
    public void st(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        super.st(f);
        if (this.mi != null) {
            f = ((this.mi.mi().floatValue() * this.l.st().t()) - this.l.st().re()) / (this.ix.gi().f() + 0.01f);
        }
        if (this.mi == null) {
            f -= this.l.l();
        }
        if (this.l.ix() != 0.0f && !"__container".equals(this.l.re())) {
            f /= this.l.ix();
        }
        for (int size = this.dm.size() - 1; size >= 0; size--) {
            this.dm.get(size).st(f);
        }
    }
}
