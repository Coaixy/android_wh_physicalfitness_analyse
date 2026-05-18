package com.byazt.kx;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 97, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    public PointF ix;
    public boolean l;
    public final List<com.byazt.ni.st> st;

    public ax(PointF pointF, boolean z, List<com.byazt.ni.st> list) {
        this.ix = pointF;
        this.l = z;
        this.st = new ArrayList(list);
    }

    public boolean ix() {
        return this.l;
    }

    public List<com.byazt.ni.st> l() {
        return this.st;
    }

    public void st(float f, float f2) {
        if (this.ix == null) {
            this.ix = new PointF();
        }
        this.ix.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.st.size() + "closed=" + this.l + '}';
    }

    public PointF st() {
        return this.ix;
    }

    public ax() {
        this.st = new ArrayList();
    }

    public void st(boolean z) {
        this.l = z;
    }

    public void st(ax axVar, ax axVar2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.ix == null) {
            this.ix = new PointF();
        }
        this.l = axVar.ix() || axVar2.ix();
        if (axVar.l().size() != axVar2.l().size()) {
            com.byazt.fn.eb.ix("Curves must have the same number of control points. Shape 1: " + axVar.l().size() + "\tShape 2: " + axVar2.l().size());
        }
        int min = Math.min(axVar.l().size(), axVar2.l().size());
        if (this.st.size() < min) {
            for (int size = this.st.size(); size < min; size++) {
                this.st.add(new com.byazt.ni.st());
            }
        } else if (this.st.size() > min) {
            for (int size2 = this.st.size() - 1; size2 >= min; size2--) {
                List<com.byazt.ni.st> list = this.st;
                list.remove(list.size() - 1);
            }
        }
        PointF st = axVar.st();
        PointF st2 = axVar2.st();
        st(com.byazt.fn.dm.st(st.x, st2.x, f), com.byazt.fn.dm.st(st.y, st2.y, f));
        for (int size3 = this.st.size() - 1; size3 >= 0; size3--) {
            com.byazt.ni.st stVar = axVar.l().get(size3);
            com.byazt.ni.st stVar2 = axVar2.l().get(size3);
            PointF st3 = stVar.st();
            PointF ix = stVar.ix();
            PointF l = stVar.l();
            PointF st4 = stVar2.st();
            PointF ix2 = stVar2.ix();
            PointF l2 = stVar2.l();
            this.st.get(size3).st(com.byazt.fn.dm.st(st3.x, st4.x, f), com.byazt.fn.dm.st(st3.y, st4.y, f));
            this.st.get(size3).ix(com.byazt.fn.dm.st(ix.x, ix2.x, f), com.byazt.fn.dm.st(ix.y, ix2.y, f));
            this.st.get(size3).l(com.byazt.fn.dm.st(l.x, l2.x, f), com.byazt.fn.dm.st(l.y, l2.y, f));
        }
    }
}
