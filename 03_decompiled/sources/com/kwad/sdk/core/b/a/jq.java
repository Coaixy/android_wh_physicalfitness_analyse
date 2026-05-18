package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jq implements com.kwad.sdk.core.d<com.kwad.sdk.core.config.d> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.config.d dVar, JSONObject jSONObject) {
        a2(dVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.config.d dVar, JSONObject jSONObject) {
        return b2(dVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.config.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.aQd = jSONObject.optInt("enableDialog", new Integer("0").intValue());
        dVar.aQe = jSONObject.optInt("delayTime", new Integer("800").intValue());
        dVar.aQf = jSONObject.optInt("showTimesPerDay", new Integer("3").intValue());
        dVar.aQg = jSONObject.optInt("maxShowTimes", new Integer("100000").intValue());
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.config.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "enableDialog", dVar.aQd);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "delayTime", dVar.aQe);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "showTimesPerDay", dVar.aQf);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "maxShowTimes", dVar.aQg);
        return jSONObject;
    }
}
