package com.hihonor.adsdk.base.g.k.b;

import com.hihonor.adsdk.base.dp.entity.AdTrack;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends a {
    @Override // com.hihonor.adsdk.base.g.k.b.a
    public int hnadsa() {
        return 0;
    }

    @Override // com.hihonor.adsdk.base.g.k.b.a
    public String hnadsb() {
        return "AdTrackingAdapter";
    }

    @Override // com.hihonor.adsdk.base.g.k.b.a
    public void hnadsd(List<AdTrack> list) {
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsb(), (Object) "Will be have adTrack repay report fail count more than max count.");
    }

    @Override // com.hihonor.adsdk.base.g.k.b.a
    public List<AdTrack> hnadsb(List<AdTrack> list) {
        return list;
    }
}
