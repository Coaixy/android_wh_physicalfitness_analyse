package com.kwad.sdk.commercial.i;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public String aJP;
    public String aJQ;
    public int aJX;
    public int requestType;
    public int status;

    public static b Ix() {
        return new b();
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: ch, reason: merged with bridge method [inline-methods] */
    public final b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }

    public final b dJ(String str) {
        this.aJP = str;
        return this;
    }

    public final b dK(String str) {
        this.aJQ = str;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: dL, reason: merged with bridge method [inline-methods] */
    public final b setErrorMsg(String str) {
        super.setErrorMsg(str);
        return this;
    }

    public final b dv(int i) {
        this.status = i;
        return this;
    }

    public final b dw(int i) {
        this.aJX = i;
        return this;
    }

    public final b dx(int i) {
        this.requestType = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: dy, reason: merged with bridge method [inline-methods] */
    public final b setErrorCode(int i) {
        super.setErrorCode(i);
        return this;
    }
}
