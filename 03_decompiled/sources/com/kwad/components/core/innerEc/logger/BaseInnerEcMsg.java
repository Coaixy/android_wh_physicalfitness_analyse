package com.kwad.components.core.innerEc.logger;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.io.Serializable;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BaseInnerEcMsg extends com.kwad.sdk.commercial.c.a implements Serializable {
    private static final long serialVersionUID = -3013275432545179290L;
    public int adStyle;
    public int materialType;
    public int status;
    public String userId;

    @Override // com.kwad.sdk.commercial.c.a
    public com.kwad.sdk.commercial.c.a setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        AdInfo eM = e.eM(adTemplate);
        this.adStyle = e.eG(adTemplate);
        this.materialType = com.kwad.sdk.core.response.b.a.bi(eM);
        return this;
    }

    @Override // com.kwad.sdk.core.response.a.a
    public String toString() {
        try {
            return toJson().toString();
        } catch (Exception unused) {
            return super.toString();
        }
    }
}
