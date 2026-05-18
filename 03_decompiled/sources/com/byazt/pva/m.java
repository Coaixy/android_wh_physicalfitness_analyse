package com.byazt.pva;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends mi<PointF> {
    public final float[] eb;
    public final PointF k;
    public lg mi;
    public final PathMeasure re;

    public m(List<? extends com.byazt.zja.st<PointF>> list) {
        super(list);
        this.k = new PointF();
        this.eb = new float[2];
        this.re = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public PointF st(com.byazt.zja.st<PointF> stVar, float f) {
        PointF pointF;
        lg lgVar = (lg) stVar;
        Path ix = lgVar.ix();
        if (ix == null) {
            return stVar.st;
        }
        com.byazt.zja.l<A> lVar = this.l;
        if (lVar != 0 && (pointF = (PointF) lVar.st(lgVar.re, lgVar.mi.floatValue(), lgVar.st, lgVar.ix, k(), f, dm())) != null) {
            return pointF;
        }
        if (this.mi != lgVar) {
            this.re.setPath(ix, false);
            this.mi = lgVar;
        }
        PathMeasure pathMeasure = this.re;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.eb, null);
        PointF pointF2 = this.k;
        float[] fArr = this.eb;
        pointF2.set(fArr[0], fArr[1]);
        return this.k;
    }
}
