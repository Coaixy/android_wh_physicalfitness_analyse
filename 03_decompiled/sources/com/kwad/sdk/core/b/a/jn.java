package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jn implements com.kwad.sdk.core.d<com.kwad.components.core.webview.a.c> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.a.c cVar, JSONObject jSONObject) {
        a2(cVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.a.c cVar, JSONObject jSONObject) {
        return b2(cVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.aoH = jSONObject.optString("originalID");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(cVar.aoH)) {
            cVar.aoH = "";
        }
        cVar.aoI = jSONObject.optString("path");
        if (obj.toString().equals(cVar.aoI)) {
            cVar.aoI = "";
        }
        cVar.aoJ = jSONObject.optInt("adCacheId");
        cVar.ON = jSONObject.optString("creativeId");
        if (obj.toString().equals(cVar.ON)) {
            cVar.ON = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = cVar.aoH;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "originalID", cVar.aoH);
        }
        String str2 = cVar.aoI;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "path", cVar.aoI);
        }
        int i = cVar.aoJ;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adCacheId", i);
        }
        String str3 = cVar.ON;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", cVar.ON);
        }
        return jSONObject;
    }
}
