package com.hihonor.adsdk.base.g.j.d;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class y extends e1 {
    public y(String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar, String str2, int i, String str3) {
        super(str, aVar);
        this.hnadsd.put("type", str2);
        this.hnadsd.put("error_code", i + "");
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadst, str3);
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.hnadsp;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsb() {
        return 1;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsc() {
        return 0;
    }
}
