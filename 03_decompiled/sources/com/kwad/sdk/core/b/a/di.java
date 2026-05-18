package com.kwad.sdk.core.b.a;

import com.kwad.components.core.webview.jshandler.an;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class di implements com.kwad.sdk.core.d<an.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(an.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(an.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(an.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aqt = jSONObject.optBoolean("clickActionButton");
        aVar.aqu = jSONObject.optString("adTemplate");
        if (JSONObject.NULL.toString().equals(aVar.aqu)) {
            aVar.aqu = "";
        }
        aVar.aqv = jSONObject.optInt("area");
        com.kwad.sdk.core.webview.d.b.d dVar = new com.kwad.sdk.core.webview.d.b.d();
        aVar.aqw = dVar;
        dVar.parseJson(jSONObject.optJSONObject("logParam"));
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(an.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = aVar.aqt;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "clickActionButton", z);
        }
        String str = aVar.aqu;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adTemplate", aVar.aqu);
        }
        int i = aVar.aqv;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "area", i);
        }
        com.kwad.sdk.utils.ac.a(jSONObject, "logParam", aVar.aqw);
        return jSONObject;
    }
}
