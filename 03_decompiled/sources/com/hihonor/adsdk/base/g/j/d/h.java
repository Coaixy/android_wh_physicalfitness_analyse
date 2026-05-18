package com.hihonor.adsdk.base.g.j.d;

import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h extends e1 {
    public h(@NonNull BaseAd baseAd, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(str, aVar);
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadsh, String.valueOf(1));
        this.hnadsd.put("index", String.valueOf(baseAd.getItemPosition()));
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public String hnadsa() {
        return com.hihonor.adsdk.base.g.j.e.b.hnadsy;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsb() {
        return 0;
    }

    @Override // com.hihonor.adsdk.base.g.j.d.e1
    public int hnadsc() {
        return 1;
    }

    public h(@NonNull BaseAd baseAd, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar, String str2, String str3) {
        super(str, aVar);
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadsh, String.valueOf(str2));
        this.hnadsd.put("msg", str3);
        this.hnadsd.put("index", String.valueOf(baseAd.getItemPosition()));
    }

    public h(@NonNull c cVar, String str, @NonNull com.hihonor.adsdk.base.g.j.d.h1.a aVar) {
        super(str, aVar);
        this.hnadsd.put(com.hihonor.adsdk.base.g.j.e.a.hnadsh, cVar.hnadsq());
        this.hnadsd.put("msg", cVar.hnadst());
    }
}
