package com.hihonor.adsdk.base.g.j.d.j1;

import androidx.annotation.NonNull;
import java.util.LinkedHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h extends a {
    public h(com.hihonor.adsdk.base.bean.b bVar, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(bVar, str, aVar);
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.hnadsa;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsb() {
        return 0;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsc() {
        return 1;
    }

    public h(com.hihonor.adsdk.base.g.j.d.c cVar, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(str, aVar);
        LinkedHashMap<String, String> linkedHashMap = this.hnadsd;
        String str2 = "";
        if (cVar != null) {
            str2 = cVar.hnadsw() + "";
        }
        linkedHashMap.put(com.hihonor.adsdk.base.g.j.e.a.hnadsd, str2);
    }
}
