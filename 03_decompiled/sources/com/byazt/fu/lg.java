package com.byazt.fu;

import android.graphics.PointF;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 2349, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg implements t<PointF, PointF> {
    public final ix ix;
    public final ix st;

    public lg(ix ixVar, ix ixVar2) {
        this.st = ixVar;
        this.ix = ixVar2;
    }

    @Override // com.byazt.fu.t
    public boolean ix() {
        return this.st.ix() && this.ix.ix();
    }

    @Override // com.byazt.fu.t
    public List<com.byazt.zja.st<PointF>> l() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.byazt.fu.t
    public com.byazt.pva.st<PointF, PointF> st() {
        return new com.byazt.pva.ax(this.st.st(), this.ix.st());
    }
}
