package com.hihonor.adsdk.interstitial;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.interstitial.InterstitialAdLoadListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String b = "InterstitialAdManager";

    /* renamed from: a, reason: collision with root package name */
    private Map<String, d> f4964a = new HashMap();

    /* renamed from: com.hihonor.adsdk.interstitial.a$a, reason: collision with other inner class name */
    public static final class C0492a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4965a = new a();

        private C0492a() {
        }
    }

    public static a a() {
        return C0492a.f4965a;
    }

    public void a(AdSlot adSlot, InterstitialAdLoadListener interstitialAdLoadListener) {
        List<com.hihonor.adsdk.base.mediation.core.imp.a> hnadsa = com.hihonor.adsdk.base.mediation.core.imp.d.hnadsa().hnadsa(adSlot, 5);
        if (hnadsa == null || hnadsa.isEmpty()) {
            interstitialAdLoadListener.onFailed(String.valueOf(30005), adSlot.getSlotId() + "no config data");
            return;
        }
        d dVar = new d(interstitialAdLoadListener);
        ArrayList arrayList = new ArrayList();
        for (com.hihonor.adsdk.base.mediation.core.imp.a aVar : hnadsa) {
            if (aVar != null) {
                aVar.hnadsh(dVar.hnadsf());
                arrayList.add(new c(aVar));
            }
        }
        dVar.hnadsa(adSlot);
        dVar.hnadsc(arrayList);
        dVar.hnadsj();
        this.f4964a.put(adSlot.getSlotId(), dVar);
    }

    public void a(String str) {
        d remove = this.f4964a.remove(str);
        StringBuilder sb = new StringBuilder();
        sb.append("remove adapter, remove is null ");
        sb.append(remove == null);
        com.hihonor.adsdk.common.b.b.hnadsc(b, sb.toString(), new Object[0]);
        if (remove != null) {
            remove.hnadsc();
        }
    }
}
