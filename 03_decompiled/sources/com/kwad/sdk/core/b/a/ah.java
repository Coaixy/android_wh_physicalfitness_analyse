package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ah implements com.kwad.sdk.core.d<com.kwad.sdk.core.adlog.b.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.adlog.b.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.adlog.b.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.adlog.b.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.status = jSONObject.optInt("status");
        bVar.aJX = jSONObject.optInt("ad_action_type");
        bVar.retryCount = jSONObject.optInt("retry_count");
        bVar.aLc = jSONObject.optInt("retry_error_code");
        bVar.aLd = jSONObject.optString("retry_error_msg");
        if (JSONObject.NULL.toString().equals(bVar.aLd)) {
            bVar.aLd = "";
        }
        bVar.aLn = jSONObject.optInt("cache_total_num");
        bVar.aLo = jSONObject.optInt("cache_num");
        bVar.aLp = jSONObject.optLong("cacheTimeMs");
        bVar.aLm = jSONObject.optBoolean("retry_only");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.adlog.b.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = bVar.status;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i);
        }
        int i2 = bVar.aJX;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_action_type", i2);
        }
        int i3 = bVar.retryCount;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "retry_count", i3);
        }
        int i4 = bVar.aLc;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "retry_error_code", i4);
        }
        String str = bVar.aLd;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "retry_error_msg", bVar.aLd);
        }
        int i5 = bVar.aLn;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "cache_total_num", i5);
        }
        int i6 = bVar.aLo;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "cache_num", i6);
        }
        long j = bVar.aLp;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "cacheTimeMs", j);
        }
        boolean z = bVar.aLm;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "retry_only", z);
        }
        return jSONObject;
    }
}
