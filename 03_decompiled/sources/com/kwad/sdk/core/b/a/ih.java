package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ih implements com.kwad.sdk.core.d<com.kwad.sdk.commercial.h.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.commercial.h.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.commercial.h.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.commercial.h.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aJP = jSONObject.optString("origin_url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.aJP)) {
            aVar.aJP = "";
        }
        aVar.aJQ = jSONObject.optString("final_url");
        if (obj.toString().equals(aVar.aJQ)) {
            aVar.aJQ = "";
        }
        aVar.aJH = jSONObject.optString("error_name");
        if (obj.toString().equals(aVar.aJH)) {
            aVar.aJH = "";
        }
        aVar.aJR = jSONObject.optString("macro_type");
        if (obj.toString().equals(aVar.aJR)) {
            aVar.aJR = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.commercial.h.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.aJP;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "origin_url", aVar.aJP);
        }
        String str2 = aVar.aJQ;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "final_url", aVar.aJQ);
        }
        String str3 = aVar.aJH;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "error_name", aVar.aJH);
        }
        String str4 = aVar.aJR;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "macro_type", aVar.aJR);
        }
        return jSONObject;
    }
}
