package com.hihonor.adsdk.base.mediation.core.imp.f;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.reward.RewardAdLoadListener;
import com.hihonor.adsdk.base.mediation.core.imp.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsb = "RewardAdManager";
    private Map<String, c> hnadsa;

    public static final class b {
        private static final a hnadsa = new a();

        private b() {
        }
    }

    public static a hnadsa() {
        return b.hnadsa;
    }

    private a() {
        this.hnadsa = new HashMap();
    }

    public void hnadsa(AdSlot adSlot, RewardAdLoadListener rewardAdLoadListener) {
        List<com.hihonor.adsdk.base.mediation.core.imp.a> hnadsa = d.hnadsa().hnadsa(adSlot, 4);
        if (hnadsa == null || hnadsa.size() <= 0) {
            rewardAdLoadListener.onFailed(String.valueOf(30005), adSlot.getSlotId() + "no config data");
            return;
        }
        c cVar = new c(rewardAdLoadListener);
        ArrayList arrayList = new ArrayList();
        for (com.hihonor.adsdk.base.mediation.core.imp.a aVar : hnadsa) {
            aVar.hnadsh(cVar.hnadsf());
            arrayList.add(new com.hihonor.adsdk.base.mediation.core.imp.f.b(aVar));
        }
        cVar.hnadsa(adSlot);
        cVar.hnadsc(arrayList);
        cVar.hnadsj();
        this.hnadsa.put(adSlot.getSlotId(), cVar);
    }

    public void hnadsa(String str) {
        c remove = this.hnadsa.remove(str);
        StringBuilder sb = new StringBuilder();
        sb.append("remove adapter, remove is null ");
        sb.append(remove == null);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, sb.toString(), new Object[0]);
        if (remove != null) {
            remove.hnadsc();
        }
    }
}
