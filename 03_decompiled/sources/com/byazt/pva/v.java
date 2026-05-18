package com.byazt.pva;

import android.graphics.PointF;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v extends mi<PointF> {
    public final PointF k;

    public v(List<com.byazt.zja.st<PointF>> list) {
        super(list);
        this.k = new PointF();
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public PointF st(com.byazt.zja.st<PointF> stVar, float f) {
        return st(stVar, f, f, f);
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public PointF st(com.byazt.zja.st<PointF> stVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = stVar.st;
        if (pointF3 == null || (pointF = stVar.ix) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        com.byazt.zja.l<A> lVar = this.l;
        if (lVar != 0 && (pointF2 = (PointF) lVar.st(stVar.re, stVar.mi.floatValue(), pointF4, pointF5, f, k(), dm())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.k;
        float f4 = pointF4.x;
        float f5 = f4 + (f2 * (pointF5.x - f4));
        float f6 = pointF4.y;
        pointF6.set(f5, f6 + (f3 * (pointF5.y - f6)));
        return this.k;
    }
}
