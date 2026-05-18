package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bg implements com.kwad.sdk.core.d<com.kwad.sdk.m.b.a.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.m.b.a.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.m.b.a.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.m.b.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bmx = jSONObject.optInt("aggregation_sdk_type");
        aVar.bmy = jSONObject.optString("aggregation_version");
        if (JSONObject.NULL.toString().equals(aVar.bmy)) {
            aVar.bmy = "";
        }
        aVar.bmz = jSONObject.optInt("crash_times");
        aVar.bmA = jSONObject.optInt("call_ks_union_times");
        aVar.bmB = jSONObject.optLong("ks_launch_delay");
        aVar.bmC = jSONObject.optLong("aggregation_launch_delay");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.m.b.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.bmx;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "aggregation_sdk_type", i);
        }
        String str = aVar.bmy;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "aggregation_version", aVar.bmy);
        }
        int i2 = aVar.bmz;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "crash_times", i2);
        }
        int i3 = aVar.bmA;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "call_ks_union_times", i3);
        }
        long j = aVar.bmB;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ks_launch_delay", j);
        }
        long j2 = aVar.bmC;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "aggregation_launch_delay", j2);
        }
        return jSONObject;
    }
}
