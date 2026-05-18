package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jk implements com.kwad.sdk.core.d<com.kwad.components.core.offline.moitor.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.offline.moitor.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.offline.moitor.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.offline.moitor.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.acs = jSONObject.optString("load_module");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.acs)) {
            bVar.acs = "";
        }
        bVar.act = jSONObject.optLong("load_status");
        bVar.acu = jSONObject.optLong("load_duration_ms");
        bVar.acv = jSONObject.optLong("thread_core_size", new Long("0").longValue());
        bVar.acw = jSONObject.optString("load_source");
        if (obj.toString().equals(bVar.acw)) {
            bVar.acw = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.offline.moitor.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.acs;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_module", bVar.acs);
        }
        long j = bVar.act;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_status", j);
        }
        long j2 = bVar.acu;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_duration_ms", j2);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "thread_core_size", bVar.acv);
        String str2 = bVar.acw;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "load_source", bVar.acw);
        }
        return jSONObject;
    }
}
