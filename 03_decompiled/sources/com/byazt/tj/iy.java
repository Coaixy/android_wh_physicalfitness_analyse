package com.byazt.tj;

import android.graphics.PointF;
import com.byazt.pva.st;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 184, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy implements st.InterfaceC0251st, q {
    public final String ix;
    public com.byazt.kx.ax k;
    public final com.byazt.pva.st<Float, Float> l;
    public final com.byazt.ya.dm st;

    public iy(com.byazt.ya.dm dmVar, com.byazt.gj.l lVar, com.byazt.kx.t tVar) {
        this.st = dmVar;
        this.ix = tVar.st();
        com.byazt.pva.st<Float, Float> st = tVar.ix().st();
        this.l = st;
        lVar.st(st);
        st.st(this);
    }

    public com.byazt.pva.st<Float, Float> ix() {
        return this.l;
    }

    @Override // com.byazt.tj.l
    public void st(List<l> list, List<l> list2) {
    }

    private com.byazt.kx.ax ix(com.byazt.kx.ax axVar) {
        List<com.byazt.ni.st> l = axVar.l();
        boolean ix = axVar.ix();
        int size = l.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.byazt.ni.st stVar = l.get(size);
            com.byazt.ni.st stVar2 = l.get(st(size - 1, l.size()));
            PointF l2 = (size != 0 || ix) ? stVar2.l() : axVar.st();
            i = (((size != 0 || ix) ? stVar2.ix() : l2).equals(l2) && stVar.st().equals(l2) && !(!axVar.ix() && size == 0 && size == l.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.byazt.kx.ax axVar2 = this.k;
        if (axVar2 == null || axVar2.l().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.byazt.ni.st());
            }
            this.k = new com.byazt.kx.ax(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.k.st(ix);
        return this.k;
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        this.st.invalidateSelf();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r7 == (r0.size() - 1)) goto L27;
     */
    @Override // com.byazt.tj.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.kx.ax st(com.byazt.kx.ax r19) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.tj.iy.st(com.byazt.kx.ax):com.byazt.kx.ax");
    }

    private static int ix(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int st(int i, int i2) {
        return i - (ix(i, i2) * i2);
    }
}
