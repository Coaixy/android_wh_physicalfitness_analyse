package com.byazt.tj;

import android.graphics.Path;
import android.graphics.PointF;
import com.byazt.kx.q;
import com.byazt.pva.st;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements st.InterfaceC0251st, t, v {
    public boolean dm;
    public final com.byazt.pva.st<?, PointF> eb;
    public final String ix;
    public final com.byazt.pva.st<?, PointF> k;
    public final com.byazt.ya.dm l;
    public final com.byazt.kx.ix re;
    public final Path st = new Path();
    public final ix mi = new ix();

    public re(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.ix ixVar) {
        this.ix = ixVar.st();
        this.l = dmVar;
        com.byazt.pva.st<PointF, PointF> st = ixVar.l().st();
        this.k = st;
        com.byazt.pva.st<PointF, PointF> st2 = ixVar.ix().st();
        this.eb = st2;
        this.re = ixVar;
        lVar.st(st);
        lVar.st(st2);
        st.st(this);
        st2.st(this);
    }

    private void ix() {
        this.dm = false;
        this.l.invalidateSelf();
    }

    @Override // com.byazt.tj.t
    public Path k() {
        if (this.dm) {
            return this.st;
        }
        this.st.reset();
        if (this.re.eb()) {
            this.dm = true;
            return this.st;
        }
        PointF mi = this.k.mi();
        float f = mi.x / 2.0f;
        float f2 = mi.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.st.reset();
        if (this.re.k()) {
            float f5 = -f2;
            this.st.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.st.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.st.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.st.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.st.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.st.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.st.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.st.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.st.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.st.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF mi2 = this.eb.mi();
        this.st.offset(mi2.x, mi2.y);
        this.st.close();
        this.mi.st(this.st);
        this.dm = true;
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
                    this.mi.st(jfVar);
                    jfVar.st(this);
                }
            }
        }
    }
}
