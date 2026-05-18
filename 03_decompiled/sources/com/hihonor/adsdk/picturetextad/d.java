package com.hihonor.adsdk.picturetextad;

import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.api.feed.PictureTextAdLoadListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
final class d {
    private static final String b = "NativeAdManager";

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.hihonor.adsdk.picturetextad.b> f4983a;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private static final d f4984a = new d();

        private b() {
        }
    }

    public static d a() {
        return b.f4984a;
    }

    private d() {
        this.f4983a = new HashMap();
    }

    public void a(AdSlot adSlot, PictureTextAdLoadListener pictureTextAdLoadListener) {
        List<com.hihonor.adsdk.base.mediation.core.imp.a> hnadsa = com.hihonor.adsdk.base.mediation.core.imp.d.hnadsa().hnadsa(adSlot, 2);
        if (hnadsa == null || hnadsa.isEmpty()) {
            pictureTextAdLoadListener.onFailed(String.valueOf(30005), adSlot.getSlotId() + "no config data");
            return;
        }
        com.hihonor.adsdk.picturetextad.b bVar = new com.hihonor.adsdk.picturetextad.b(pictureTextAdLoadListener);
        ArrayList arrayList = new ArrayList();
        for (com.hihonor.adsdk.base.mediation.core.imp.a aVar : hnadsa) {
            if (aVar != null) {
                aVar.hnadsh(bVar.hnadsf());
                arrayList.add(new com.hihonor.adsdk.picturetextad.a(aVar));
            }
        }
        bVar.hnadsa(adSlot);
        bVar.hnadsc(arrayList);
        bVar.hnadsj();
        this.f4983a.put(adSlot.getSlotId(), bVar);
    }

    public void a(String str) {
        com.hihonor.adsdk.picturetextad.b remove = this.f4983a.remove(str);
        StringBuilder sb = new StringBuilder();
        sb.append("remove adapter, remove is null ");
        sb.append(remove == null);
        com.hihonor.adsdk.common.b.b.hnadsc(b, sb.toString(), new Object[0]);
        if (remove != null) {
            remove.hnadsc();
        }
    }
}
