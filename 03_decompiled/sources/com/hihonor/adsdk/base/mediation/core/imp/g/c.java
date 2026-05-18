package com.hihonor.adsdk.base.mediation.core.imp.g;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.splash.SplashAdLoadListener;
import com.hihonor.adsdk.base.mediation.core.imp.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String hnadsb = "SplashAdManager";
    private Map<String, com.hihonor.adsdk.base.mediation.core.imp.g.b> hnadsa;

    public static final class b {
        private static final c hnadsa = new c();

        private b() {
        }
    }

    public static c hnadsa() {
        return b.hnadsa;
    }

    private c() {
        this.hnadsa = new HashMap();
    }

    public void hnadsa(AdSlot adSlot, SplashAdLoadListener splashAdLoadListener) {
        List<com.hihonor.adsdk.base.mediation.core.imp.a> hnadsa = d.hnadsa().hnadsa(adSlot, 3);
        if (hnadsa == null || hnadsa.size() <= 0) {
            splashAdLoadListener.onFailed(String.valueOf(30005), adSlot.getSlotId() + "no config data");
            return;
        }
        ArrayList arrayList = new ArrayList();
        com.hihonor.adsdk.base.mediation.core.imp.g.b bVar = new com.hihonor.adsdk.base.mediation.core.imp.g.b(splashAdLoadListener);
        for (com.hihonor.adsdk.base.mediation.core.imp.a aVar : hnadsa) {
            aVar.hnadsh(bVar.hnadsf());
            arrayList.add(new com.hihonor.adsdk.base.mediation.core.imp.g.a(aVar));
        }
        bVar.hnadsa(adSlot);
        bVar.hnadsc(arrayList);
        bVar.hnadsj();
        this.hnadsa.put(adSlot.getSlotId(), bVar);
    }

    public void hnadsa(String str) {
        com.hihonor.adsdk.base.mediation.core.imp.g.b remove = this.hnadsa.remove(str);
        StringBuilder sb = new StringBuilder();
        sb.append("remove adapter, remove is null ");
        sb.append(remove == null);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, sb.toString(), new Object[0]);
        if (remove != null) {
            remove.hnadsc();
        }
    }
}
