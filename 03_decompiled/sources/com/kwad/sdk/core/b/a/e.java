package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements com.kwad.sdk.core.d<com.kwad.sdk.core.webview.d.b.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.webview.d.b.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.webview.d.b.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.webview.d.b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aqt = jSONObject.optBoolean("clickActionButton");
        aVar.aqv = jSONObject.optInt("area");
        aVar.mO = jSONObject.optInt("itemClickType");
        aVar.bci = jSONObject.optInt("convertPageType", new Integer("-1").intValue());
        com.kwad.sdk.core.webview.d.b.d dVar = new com.kwad.sdk.core.webview.d.b.d();
        aVar.aqw = dVar;
        dVar.parseJson(jSONObject.optJSONObject("logParam"));
        aVar.Qi = jSONObject.optBoolean("needReport", new Boolean("true").booleanValue());
        aVar.creativeId = jSONObject.optLong("creativeId", new Long("-1").longValue());
        aVar.Qw = jSONObject.optString("liveItemId");
        if (JSONObject.NULL.toString().equals(aVar.Qw)) {
            aVar.Qw = "";
        }
        aVar.bcj = jSONObject.optInt("sceneType");
        aVar.adStyle = jSONObject.optInt("adStyle", new Integer("-1").intValue());
        aVar.bck = jSONObject.optBoolean("isCallbackOnly");
        aVar.bcl = jSONObject.optBoolean("disableCallback");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.webview.d.b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = aVar.aqt;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "clickActionButton", z);
        }
        int i = aVar.aqv;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "area", i);
        }
        int i2 = aVar.mO;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "itemClickType", i2);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "convertPageType", aVar.bci);
        com.kwad.sdk.utils.ac.a(jSONObject, "logParam", aVar.aqw);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "needReport", aVar.Qi);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", aVar.creativeId);
        String str = aVar.Qw;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "liveItemId", aVar.Qw);
        }
        int i3 = aVar.bcj;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sceneType", i3);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "adStyle", aVar.adStyle);
        boolean z2 = aVar.bck;
        if (z2) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isCallbackOnly", z2);
        }
        boolean z3 = aVar.bcl;
        if (z3) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "disableCallback", z3);
        }
        return jSONObject;
    }
}
