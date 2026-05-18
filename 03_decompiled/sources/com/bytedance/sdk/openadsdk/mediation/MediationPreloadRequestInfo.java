package com.bytedance.sdk.openadsdk.mediation;

import com.byazt.od.st;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.List;

@st(st = {0, 86, 87, 88, 89, 1367})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationPreloadRequestInfo implements IMediationPreloadRequestInfo {
    private AdSlot ix;
    private List<String> l;
    private int st;

    public MediationPreloadRequestInfo(int i, AdSlot adSlot, List<String> list) {
        this.st = i;
        this.ix = adSlot;
        this.l = list;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo
    public AdSlot getAdSlot() {
        return this.ix;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo
    public int getAdType() {
        return this.st;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo
    public List<String> getPrimeRitList() {
        return this.l;
    }
}
