package com.byazt.tj;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.byazt.kx.q;
import com.byazt.pva.st;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek implements st.InterfaceC0251st, t, v {
    public final com.byazt.pva.st<?, Float> dm;
    public final com.byazt.ya.dm eb;
    public final boolean k;
    public final String l;
    public final com.byazt.pva.st<?, PointF> mi;
    public final com.byazt.pva.st<?, PointF> re;
    public boolean v;
    public final Path st = new Path();
    public final RectF ix = new RectF();
    public final ix lg = new ix();
    public com.byazt.pva.st<Float, Float> m = null;

    public ek(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.v vVar) {
        this.l = vVar.st();
        this.k = vVar.eb();
        this.eb = dmVar;
        com.byazt.pva.st<PointF, PointF> st = vVar.k().st();
        this.re = st;
        com.byazt.pva.st<PointF, PointF> st2 = vVar.l().st();
        this.mi = st2;
        com.byazt.pva.st<Float, Float> st3 = vVar.ix().st();
        this.dm = st3;
        lVar.st(st);
        lVar.st(st2);
        lVar.st(st3);
        st.st(this);
        st2.st(this);
        st3.st(this);
    }

    private void ix() {
        this.v = false;
        this.eb.invalidateSelf();
    }

    @Override // com.byazt.tj.t
    public Path k() {
        com.byazt.pva.st<Float, Float> stVar;
        if (this.v) {
            return this.st;
        }
        this.st.reset();
        if (this.k) {
            this.v = true;
            return this.st;
        }
        PointF mi = this.mi.mi();
        float f = mi.x / 2.0f;
        float f2 = mi.y / 2.0f;
        com.byazt.pva.st<?, Float> stVar2 = this.dm;
        float lg = stVar2 == null ? 0.0f : ((com.byazt.pva.k) stVar2).lg();
        if (lg == 0.0f && (stVar = this.m) != null) {
            lg = Math.min(stVar.mi().floatValue(), Math.min(f, f2));
        }
        float min = Math.min(f, f2);
        if (lg > min) {
            lg = min;
        }
        PointF mi2 = this.re.mi();
        this.st.moveTo(mi2.x + f, (mi2.y - f2) + lg);
        this.st.lineTo(mi2.x + f, (mi2.y + f2) - lg);
        if (lg > 0.0f) {
            RectF rectF = this.ix;
            float f3 = mi2.x;
            float f4 = lg * 2.0f;
            float f5 = mi2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.st.arcTo(this.ix, 0.0f, 90.0f, false);
        }
        this.st.lineTo((mi2.x - f) + lg, mi2.y + f2);
        if (lg > 0.0f) {
            RectF rectF2 = this.ix;
            float f6 = mi2.x;
            float f7 = mi2.y;
            float f8 = lg * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.st.arcTo(this.ix, 90.0f, 90.0f, false);
        }
        this.st.lineTo(mi2.x - f, (mi2.y - f2) + lg);
        if (lg > 0.0f) {
            RectF rectF3 = this.ix;
            float f9 = mi2.x;
            float f10 = mi2.y;
            float f11 = lg * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.st.arcTo(this.ix, 180.0f, 90.0f, false);
        }
        this.st.lineTo((mi2.x + f) - lg, mi2.y - f2);
        if (lg > 0.0f) {
            RectF rectF4 = this.ix;
            float f12 = mi2.x;
            float f13 = lg * 2.0f;
            float f14 = mi2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.st.arcTo(this.ix, 270.0f, 90.0f, false);
        }
        this.st.close();
        this.lg.st(this.st);
        this.v = true;
        return this.st;
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        ix();
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
        for (int i = 0; i < list.size(); i++) {
            l lVar = list.get(i);
            if (lVar instanceof jf) {
                jf jfVar = (jf) lVar;
                if (jfVar.getType() == q.st.SIMULTANEOUSLY) {
                    this.lg.st(jfVar);
                    jfVar.st(this);
                }
            }
            if (lVar instanceof iy) {
                this.m = ((iy) lVar).ix();
            }
        }
    }
}
