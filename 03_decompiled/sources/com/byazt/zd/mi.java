package com.byazt.zd;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationShakeViewListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1479, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements Function<SparseArray<Object>, Object> {
    private final MediationShakeViewListener st;

    public mi(MediationShakeViewListener mediationShakeViewListener) {
        this.st = mediationShakeViewListener;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st != null && com.byazt.n.l.st(sparseArray).ix().intValue(-99999987) == 270012) {
            this.st.onDismissed();
        }
        return null;
    }
}
