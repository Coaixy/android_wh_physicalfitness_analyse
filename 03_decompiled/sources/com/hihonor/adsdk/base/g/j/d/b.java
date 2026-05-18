package com.hihonor.adsdk.base.g.j.d;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends e1 {
    public b(int i, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(str, aVar);
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadsm, String.valueOf(i));
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.I;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsb() {
        return 0;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsc() {
        return 1;
    }

    public b hnadsa(int i) {
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.X0, String.valueOf(i));
        return this;
    }

    public b hnadsb(int i) {
        this.hnadsd.put("type", String.valueOf(i));
        return this;
    }

    public b hnadsa(String str) {
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.C, str);
        return this;
    }
}
