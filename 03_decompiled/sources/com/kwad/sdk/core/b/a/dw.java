package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class dw implements com.kwad.sdk.core.d<com.kwad.components.core.pfmonitor.model.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.pfmonitor.model.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.pfmonitor.model.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.pfmonitor.model.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.ahI = jSONObject.optString("pathName");
        if (JSONObject.NULL.toString().equals(aVar.ahI)) {
            aVar.ahI = "";
        }
        aVar.ahJ = jSONObject.optInt("pathType");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.pfmonitor.model.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.ahI;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pathName", aVar.ahI);
        }
        int i = aVar.ahJ;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pathType", i);
        }
        return jSONObject;
    }
}
