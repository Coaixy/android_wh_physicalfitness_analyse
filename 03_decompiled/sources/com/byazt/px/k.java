package com.byazt.px;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1199, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements Function<SparseArray<Object>, Object> {
    private final IMediationPreloadRequestInfo st;

    public k(IMediationPreloadRequestInfo iMediationPreloadRequestInfo) {
        this.st = iMediationPreloadRequestInfo;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        switch (com.byazt.n.l.st(sparseArray).ix().intValue(-99999987)) {
            case 271044:
                return Integer.class.cast(Integer.valueOf(this.st.getAdType()));
            case 271045:
                SparseArray<Object> st = com.byazt.hl.ix.st(this.st.getAdSlot());
                return st != null ? st : new SparseArray();
            case 271046:
                return this.st.getPrimeRitList();
            default:
                return com.byazt.n.l.l.apply(sparseArray);
        }
    }
}
