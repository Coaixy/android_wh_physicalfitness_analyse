package com.kwad.components.core.o;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends l<com.kwad.components.core.request.a, AdResultData> {
    private ImpInfo aaO;

    public a(ImpInfo impInfo) {
        this.aaO = impInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.l
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void afterParseData(AdResultData adResultData) {
        super.afterParseData(adResultData);
        p(adResultData);
    }

    private static void p(AdResultData adResultData) {
        for (AdTemplate adTemplate : adResultData.getProceedTemplateList()) {
            AdInfo eM = e.eM(adTemplate);
            if (com.kwad.sdk.core.response.b.a.bh(eM)) {
                if (com.kwad.sdk.core.response.b.a.be(eM).size() == 0) {
                    com.kwad.components.core.p.a.vK().i(adTemplate, 21005);
                }
            } else if (com.kwad.sdk.core.response.b.a.bm(eM) && TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.M(eM))) {
                com.kwad.components.core.p.a.vK().i(adTemplate, 21006);
            }
        }
    }

    @Override // com.kwad.sdk.core.network.l
    @NonNull
    /* renamed from: ah */
    public AdResultData parseData(String str) {
        JSONObject jSONObject = new JSONObject(str);
        AdResultData adResultData = new AdResultData(this.aaO.adScene);
        adResultData.parseJson(jSONObject);
        return adResultData;
    }

    @Override // com.kwad.sdk.core.network.a
    public ExecutorService getExecutor() {
        return GlobalThreadPools.NU();
    }

    @Override // com.kwad.sdk.core.network.a
    @NonNull
    /* renamed from: oQ */
    public com.kwad.components.core.request.a createRequest() {
        return new com.kwad.components.core.request.a(this.aaO);
    }
}
