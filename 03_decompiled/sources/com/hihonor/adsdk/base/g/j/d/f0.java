package com.hihonor.adsdk.base.g.j.d;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f0 extends e1 {
    public f0(String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar, int i, String str2) {
        super(str, aVar);
        this.hnadsd.put("error_code", String.valueOf(i));
        this.hnadsd.put("msg", str2);
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.n;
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
