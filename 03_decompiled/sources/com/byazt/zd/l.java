package com.byazt.zd;

import android.util.SparseArray;
import com.byazt.tck.ek;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationNativeToBannerListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1479, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Function<SparseArray<Object>, Object> {
    private final IMediationNativeToBannerListener st;

    public l(IMediationNativeToBannerListener iMediationNativeToBannerListener) {
        this.st = iMediationNativeToBannerListener;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
        if (ix.intValue(-99999987) != 266013) {
            return null;
        }
        return this.st.getMediationBannerViewFromNativeAd(new com.byazt.cf.st(ek.st(ix.objectValue(0, Object.class))));
    }
}
