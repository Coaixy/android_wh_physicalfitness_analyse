package com.hihonor.adsdk.base.g.j.d;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d extends e1 {
    public d(String str, String str2, String str3, String str4, int i, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(str4, aVar);
        this.hnadsd.put("error_code", str);
        this.hnadsd.put("type", str2);
        this.hnadsd.put("msg", str3);
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadsd, String.valueOf(i));
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.p;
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
