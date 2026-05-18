package com.kwad.sdk.commercial.c;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a extends com.kwad.sdk.core.response.a.a {
    public int adOperationType;
    public int campaignType;
    public long creativeId;
    public int errorCode;
    public String errorMsg;
    public int industryFirstLevelId;
    public long llsid;
    public int ocpcActionType;
    public long posId;
    public String templateId;
    public String templateVersion;
    public int tkPublishType;
    public int webUriSourceType;

    public a setAdTemplate(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return this;
        }
        this.creativeId = e.eW(adTemplate);
        this.llsid = e.eJ(adTemplate);
        this.posId = e.eF(adTemplate);
        AdInfo eM = e.eM(adTemplate);
        this.campaignType = com.kwad.sdk.core.response.b.a.du(eM);
        this.ocpcActionType = com.kwad.sdk.core.response.b.a.dv(eM);
        this.industryFirstLevelId = com.kwad.sdk.core.response.b.a.dw(eM);
        this.adOperationType = com.kwad.sdk.core.response.b.a.aU(eM);
        this.webUriSourceType = com.kwad.sdk.core.response.b.a.dx(eM);
        AdMatrixInfo.MatrixTemplate bx = com.kwad.sdk.commercial.e.bx(adTemplate);
        if (bx != null) {
            this.templateId = bx.templateId;
            this.templateVersion = String.valueOf(bx.templateVersionCode);
            this.tkPublishType = bx.publishType;
        }
        return this;
    }

    public a setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }

    public a setErrorMsg(String str) {
        this.errorMsg = str;
        return this;
    }

    public a setLlsid(long j) {
        this.llsid = j;
        return this;
    }

    public a setPosId(long j) {
        this.posId = j;
        return this;
    }
}
