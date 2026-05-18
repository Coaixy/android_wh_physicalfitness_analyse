package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class kf implements com.kwad.sdk.core.d<com.kwad.sdk.core.response.model.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.posId = jSONObject.optLong("posId");
        aVar.aWR = jSONObject.optInt("adPhotoCountForMedia");
        aVar.aWS = jSONObject.optBoolean("enablePreload");
        aVar.aWT = jSONObject.optLong("increaseAdLoadTime", new Long("10000").longValue());
        aVar.aWU = jSONObject.optInt("adLoadStrategy");
        aVar.aWV = jSONObject.optInt("drawAdForcedWatchTimes", new Integer("3").intValue());
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.response.model.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = aVar.posId;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "posId", j);
        }
        int i = aVar.aWR;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adPhotoCountForMedia", i);
        }
        boolean z = aVar.aWS;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "enablePreload", z);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "increaseAdLoadTime", aVar.aWT);
        int i2 = aVar.aWU;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adLoadStrategy", i2);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "drawAdForcedWatchTimes", aVar.aWV);
        return jSONObject;
    }
}
