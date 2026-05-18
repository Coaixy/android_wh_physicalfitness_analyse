package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class nl implements com.kwad.sdk.core.d<com.kwad.components.core.offline.moitor.d> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.offline.moitor.d dVar, JSONObject jSONObject) {
        a2(dVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.offline.moitor.d dVar, JSONObject jSONObject) {
        return b2(dVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.offline.moitor.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.acs = jSONObject.optString("load_module");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(dVar.acs)) {
            dVar.acs = "";
        }
        dVar.act = jSONObject.optLong("load_status");
        dVar.acu = jSONObject.optLong("load_duration_ms");
        dVar.acx = jSONObject.optLong("update_duration_ms");
        dVar.acw = jSONObject.optString("load_source");
        if (obj.toString().equals(dVar.acw)) {
            dVar.acw = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.offline.moitor.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = dVar.acs;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_module", dVar.acs);
        }
        long j = dVar.act;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_status", j);
        }
        long j2 = dVar.acu;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_duration_ms", j2);
        }
        long j3 = dVar.acx;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "update_duration_ms", j3);
        }
        String str2 = dVar.acw;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_source", dVar.acw);
        }
        return jSONObject;
    }
}
