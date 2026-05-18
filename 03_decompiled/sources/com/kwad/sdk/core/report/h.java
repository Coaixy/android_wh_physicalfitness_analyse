package com.kwad.sdk.core.report;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h extends com.kwad.sdk.core.response.a.a {
    public int aUB;
    public long creativeId;
    public long llsid;
    public int score;
    public String source = "union";

    public static h cD(AdTemplate adTemplate) {
        h hVar = new h();
        hVar.creativeId = com.kwad.sdk.core.response.b.e.eW(adTemplate);
        hVar.llsid = com.kwad.sdk.core.response.b.e.eJ(adTemplate);
        int fa = com.kwad.sdk.core.response.b.e.fa(adTemplate);
        hVar.score = fa;
        hVar.aUB = fa > 0 ? 1 : 0;
        return hVar;
    }

    public final String MU() {
        return toJson().toString();
    }
}
