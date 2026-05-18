package com.kwad.sdk.commercial.h;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.commercial.c.a {
    public String aJH;
    public String aJP;
    public String aJQ;
    public String aJR;

    public static a It() {
        return new a();
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: cg, reason: merged with bridge method [inline-methods] */
    public final a setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }

    public final a dB(String str) {
        this.aJR = str;
        return this;
    }

    public final a dC(String str) {
        this.aJH = str;
        return this;
    }

    public final a dD(String str) {
        this.aJP = str;
        return this;
    }

    public final a dE(String str) {
        this.aJQ = str;
        return this;
    }
}
