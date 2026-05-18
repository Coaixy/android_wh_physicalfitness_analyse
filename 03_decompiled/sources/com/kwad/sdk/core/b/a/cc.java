package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cc implements com.kwad.sdk.core.d<com.kwad.components.ad.adbit.d> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.ad.adbit.d dVar, JSONObject jSONObject) {
        a2(dVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.ad.adbit.d dVar, JSONObject jSONObject) {
        return b2(dVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.ad.adbit.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.status = jSONObject.optInt("status");
        dVar.bE = jSONObject.optInt("common_base_request_used");
        dVar.bF = jSONObject.optLong("bid_token_get_duration");
        dVar.bG = jSONObject.optString("bid_version");
        if (JSONObject.NULL.toString().equals(dVar.bG)) {
            dVar.bG = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.ad.adbit.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = dVar.status;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i);
        }
        int i2 = dVar.bE;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "common_base_request_used", i2);
        }
        long j = dVar.bF;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "bid_token_get_duration", j);
        }
        String str = dVar.bG;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "bid_version", dVar.bG);
        }
        return jSONObject;
    }
}
