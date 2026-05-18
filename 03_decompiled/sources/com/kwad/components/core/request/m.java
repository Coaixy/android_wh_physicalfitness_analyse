package com.kwad.components.core.request;

import android.text.TextUtils;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m extends com.kwad.sdk.core.network.d {
    public m(AdTemplate adTemplate) {
        String bX = com.kwad.sdk.core.response.b.a.bX(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        try {
            String bY = com.kwad.sdk.core.response.b.a.bY(com.kwad.sdk.core.response.b.e.eM(adTemplate));
            String bZ = com.kwad.sdk.core.response.b.a.bZ(com.kwad.sdk.core.response.b.e.eM(adTemplate));
            if (!TextUtils.isEmpty(bZ)) {
                putBody("adExt", bZ);
            }
            if (!TextUtils.isEmpty(bY)) {
                putBody("serverExt", new JSONObject(bY));
            }
            if (!TextUtils.isEmpty(bX) && bX != null) {
                putBody("callbackUrlInfo", new JSONObject(bX).toString());
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
        ImpInfo impInfo = new ImpInfo(adTemplate.mAdScene);
        JSONArray jSONArray = new JSONArray();
        ac.a(jSONArray, impInfo.toJson());
        putBody("impInfo", jSONArray);
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        return com.kwad.sdk.h.EW();
    }
}
