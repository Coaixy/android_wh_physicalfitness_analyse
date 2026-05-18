package com.byazt.pva;

import android.graphics.PointF;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collections;

@com.byazt.od.st(st = {0, 1, 1302, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax extends st<PointF, PointF> {
    public final st<Float, Float> dm;
    public com.byazt.zja.l<Float> eb;
    public com.byazt.zja.l<Float> k;
    public final st<Float, Float> lg;
    public final PointF mi;
    public final PointF re;

    public ax(st<Float, Float> stVar, st<Float, Float> stVar2) {
        super(Collections.emptyList());
        this.re = new PointF();
        this.mi = new PointF();
        this.dm = stVar;
        this.lg = stVar2;
        st(dm());
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public PointF st(com.byazt.zja.st<PointF> stVar, float f) {
        Float f2;
        com.byazt.zja.st<Float> l;
        com.byazt.zja.st<Float> l2;
        Float f3 = null;
        if (this.k == null || (l2 = this.dm.l()) == null) {
            f2 = null;
        } else {
            float eb = this.dm.eb();
            Float f4 = l2.mi;
            com.byazt.zja.l<Float> lVar = this.k;
            float f5 = l2.re;
            f2 = lVar.st(f5, f4 == null ? f5 : f4.floatValue(), l2.st, l2.ix, f, f, eb);
        }
        if (this.eb != null && (l = this.lg.l()) != null) {
            float eb2 = this.lg.eb();
            Float f6 = l.mi;
            com.byazt.zja.l<Float> lVar2 = this.eb;
            float f7 = l.re;
            f3 = lVar2.st(f7, f6 == null ? f7 : f6.floatValue(), l.st, l.ix, f, f, eb2);
        }
        if (f2 == null) {
            this.mi.set(this.re.x, 0.0f);
        } else {
            this.mi.set(f2.floatValue(), 0.0f);
        }
        if (f3 == null) {
            PointF pointF = this.mi;
            pointF.set(pointF.x, this.re.y);
        } else {
            PointF pointF2 = this.mi;
            pointF2.set(pointF2.x, f3.floatValue());
        }
        return this.mi;
    }

    @Override // com.byazt.pva.st
    /* renamed from: lg, reason: merged with bridge method [inline-methods] */
    public PointF mi() {
        return st(null, 0.0f);
    }

    @Override // com.byazt.pva.st
    public void st(float f) {
        this.dm.st(f);
        this.lg.st(f);
        this.re.set(this.dm.mi().floatValue(), this.lg.mi().floatValue());
        for (int i = 0; i < this.st.size(); i++) {
            this.st.get(i).st();
        }
    }
}
