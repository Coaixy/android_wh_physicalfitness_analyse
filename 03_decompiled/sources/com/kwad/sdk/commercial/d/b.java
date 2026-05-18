package com.kwad.sdk.commercial.d;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public String aJH;
    public String aJI;

    public static b In() {
        return new b();
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: cf, reason: merged with bridge method [inline-methods] */
    public final b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }

    public final b du(String str) {
        this.aJH = str;
        return this;
    }

    public final b dv(String str) {
        this.aJI = str;
        return this;
    }
}
