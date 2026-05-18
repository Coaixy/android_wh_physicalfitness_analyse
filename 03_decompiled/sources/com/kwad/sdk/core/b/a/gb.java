package com.kwad.sdk.core.b.a;

import com.google.common.net.HttpHeaders;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class gb implements com.kwad.sdk.core.d<com.kwad.sdk.core.webview.b.a.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.webview.b.a.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.webview.b.a.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.webview.b.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bbN = jSONObject.optString("Access-Control-Allow-Origin");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.bbN)) {
            aVar.bbN = "";
        }
        aVar.bbO = jSONObject.optString(HttpHeaders.TIMING_ALLOW_ORIGIN);
        if (obj.toString().equals(aVar.bbO)) {
            aVar.bbO = "";
        }
        aVar.bbP = jSONObject.optString(com.alipay.sdk.packet.e.d);
        if (obj.toString().equals(aVar.bbP)) {
            aVar.bbP = "";
        }
        aVar.bbQ = jSONObject.optString("Date");
        if (obj.toString().equals(aVar.bbQ)) {
            aVar.bbQ = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.webview.b.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.bbN;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "Access-Control-Allow-Origin", aVar.bbN);
        }
        String str2 = aVar.bbO;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, HttpHeaders.TIMING_ALLOW_ORIGIN, aVar.bbO);
        }
        String str3 = aVar.bbP;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.alipay.sdk.packet.e.d, aVar.bbP);
        }
        String str4 = aVar.bbQ;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "Date", aVar.bbQ);
        }
        return jSONObject;
    }
}
