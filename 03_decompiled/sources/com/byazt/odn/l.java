package com.byazt.odn;

import android.util.SparseArray;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 482, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l extends com.byazt.esl.l {
    public com.byazt.mn.ix dm;
    public Function<SparseArray<Object>, Object> lg;

    public l(com.byazt.mn.ix ixVar, Function<SparseArray<Object>, Object> function) {
        this.dm = ixVar;
        this.lg = function;
    }

    @Override // com.byazt.esl.l
    public void e() {
        super.e();
        com.byazt.mn.ix ixVar = this.dm;
        if (ixVar != null) {
            ixVar.v();
        }
    }

    @Override // com.byazt.esl.l
    public boolean eb() {
        return false;
    }

    @Override // com.byazt.esl.l
    public void f() {
        super.f();
        com.byazt.mn.ix ixVar = this.dm;
        if (ixVar != null) {
            ixVar.t();
        }
    }

    @Override // com.byazt.esl.l
    public void ix(Map<String, Object> map) {
        st(true, w(), -1, null);
    }

    @Override // com.byazt.esl.l
    public void iy() {
        super.iy();
        com.byazt.mn.ix ixVar = this.dm;
        if (ixVar != null) {
            ixVar.sl();
        }
    }

    @Override // com.byazt.esl.l
    public Integer re() {
        com.byazt.mn.ix ixVar = this.dm;
        return ixVar != null ? ixVar.m() : super.re();
    }

    @Override // com.byazt.esl.l
    public void st(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        int i = 10001;
        try {
            Object obj = map.get("bidding_lose_reason_NUM");
            int intValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
            if (intValue > 0) {
                i = intValue;
            }
        } catch (Exception unused) {
        }
        st(false, -1.0d, i, null);
    }

    public void st(boolean z, double d, int i, Map<String, Object> map) {
        com.byazt.mn.ix ixVar = this.dm;
        if (ixVar != null) {
            ixVar.st(z, d, i, map);
        }
    }
}
