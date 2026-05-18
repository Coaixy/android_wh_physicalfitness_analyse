package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ak implements com.kwad.sdk.core.d<com.kwad.sdk.core.adlog.a.c> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.adlog.a.c cVar, JSONObject jSONObject) {
        a2(cVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.adlog.a.c cVar, JSONObject jSONObject) {
        return b2(cVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.adlog.a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.aLi = jSONObject.optBoolean("retrySwitch");
        cVar.aLj = jSONObject.optInt("retryCountConfig", new Integer("1").intValue());
        cVar.aLk = jSONObject.optLong("cacheExpireTime", new Long("600").longValue());
        cVar.aLl = jSONObject.optInt("retryQueueSize", new Integer("10").intValue());
        cVar.aLm = jSONObject.optBoolean("retryCountFeeOnly");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.adlog.a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = cVar.aLi;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "retrySwitch", z);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "retryCountConfig", cVar.aLj);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "cacheExpireTime", cVar.aLk);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "retryQueueSize", cVar.aLl);
        boolean z2 = cVar.aLm;
        if (z2) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "retryCountFeeOnly", z2);
        }
        return jSONObject;
    }
}
