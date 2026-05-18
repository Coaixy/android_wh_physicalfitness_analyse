package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class nd implements com.kwad.sdk.core.d<com.kwad.sdk.core.threads.d> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.threads.d dVar, JSONObject jSONObject) {
        a2(dVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.threads.d dVar, JSONObject jSONObject) {
        return b2(dVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.threads.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.aXL = jSONObject.optInt("rate_reciprocal");
        dVar.aXR = jSONObject.optInt("threshold");
        dVar.interval = jSONObject.optLong(com.umeng.analytics.pro.bm.aY);
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.threads.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = dVar.aXL;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "rate_reciprocal", i);
        }
        int i2 = dVar.aXR;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "threshold", i2);
        }
        long j = dVar.interval;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.umeng.analytics.pro.bm.aY, j);
        }
        return jSONObject;
    }
}
