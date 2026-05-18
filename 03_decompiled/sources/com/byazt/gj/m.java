package com.byazt.gj;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.byazt.kx.e;
import java.util.Collections;

@com.byazt.od.st(st = {0, 1, 28, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m extends l {
    public final k dm;
    public final com.byazt.tj.k mi;

    public m(com.byazt.ya.dm dmVar, dm dmVar2, k kVar, com.byazt.ya.re reVar) {
        super(dmVar, dmVar2);
        this.dm = kVar;
        com.byazt.tj.k kVar2 = new com.byazt.tj.k(dmVar, this, new e("__container", dmVar2.ax(), false), reVar);
        this.mi = kVar2;
        kVar2.st(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        super.ix(canvas, matrix, i);
        this.mi.st(canvas, matrix, i);
    }

    @Override // com.byazt.gj.l
    public com.byazt.kx.st sl() {
        com.byazt.kx.st sl = super.sl();
        return sl != null ? sl : this.dm.sl();
    }

    @Override // com.byazt.gj.l, com.byazt.tj.eb
    public void st(RectF rectF, Matrix matrix, boolean z) {
        super.st(rectF, matrix, z);
        this.mi.st(rectF, this.st, z);
    }

    @Override // com.byazt.gj.l
    public com.byazt.bgb.m t() {
        com.byazt.bgb.m t = super.t();
        return t != null ? t : this.dm.t();
    }
}
