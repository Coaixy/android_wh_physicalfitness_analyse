package com.hihonor.adsdk.base.g.j.d.j1;

import androidx.annotation.NonNull;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class i extends a {
    public i(com.hihonor.adsdk.base.bean.b bVar, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar, List<String> list, @NonNull List<String> list2) {
        super(bVar, str, aVar);
        this.hnadsd.put("ad_id", com.hihonor.adsdk.base.j.g.hnadsa(list));
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadsp, com.hihonor.adsdk.base.j.g.hnadsa(list2));
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.hnadse;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsb() {
        return 0;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsc() {
        return 1;
    }

    public i(com.hihonor.adsdk.base.g.j.d.c cVar, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(str, aVar);
        LinkedHashMap<String, String> linkedHashMap = this.hnadsd;
        String str2 = "";
        if (cVar != null) {
            str2 = cVar.hnadsw() + "";
        }
        linkedHashMap.put(com.hihonor.adsdk.base.g.j.e.a.hnadsd, str2);
    }
}
