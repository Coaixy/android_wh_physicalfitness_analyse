package com.kwad.sdk.core.adlog.b;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends com.kwad.sdk.commercial.c.a {
    public String aJQ;
    public int aJX;
    public int aLq;
    public int retryCount;
    public int status;

    public static d Ja() {
        return new d();
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: cA, reason: merged with bridge method [inline-methods] */
    public final d setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }

    public final d dG(int i) {
        this.status = i;
        return this;
    }

    public final d dH(int i) {
        this.aJX = i;
        return this;
    }

    public final d dI(int i) {
        this.aLq = 1;
        return this;
    }

    public final d dJ(int i) {
        this.retryCount = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: dK, reason: merged with bridge method [inline-methods] */
    public final d setErrorCode(int i) {
        super.setErrorCode(i);
        return this;
    }

    public final d dX(String str) {
        this.aJQ = str;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: dY, reason: merged with bridge method [inline-methods] */
    public final d setErrorMsg(String str) {
        super.setErrorMsg(str);
        return this;
    }
}
