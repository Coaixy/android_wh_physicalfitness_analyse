package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class es implements com.kwad.sdk.core.d<com.kwad.sdk.crash.online.monitor.a.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.crash.online.monitor.a.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.crash.online.monitor.a.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.crash.online.monitor.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.appId = jSONObject.optString("appId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.appId)) {
            bVar.appId = "";
        }
        bVar.bey = jSONObject.optString("pluginListenerName");
        if (obj.toString().equals(bVar.bey)) {
            bVar.bey = "";
        }
        bVar.bez = jSONObject.optString("reportMethodName");
        if (obj.toString().equals(bVar.bez)) {
            bVar.bez = "";
        }
        bVar.beA = jSONObject.optString("otherProxyClassName");
        if (obj.toString().equals(bVar.beA)) {
            bVar.beA = "";
        }
        bVar.beB = jSONObject.optString("otherFieldName");
        if (obj.toString().equals(bVar.beB)) {
            bVar.beB = "";
        }
        bVar.beC = jSONObject.optString("otherLevelFieldName");
        if (obj.toString().equals(bVar.beC)) {
            bVar.beC = "";
        }
        bVar.beD = jSONObject.optString("blockTag");
        if (obj.toString().equals(bVar.beD)) {
            bVar.beD = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.crash.online.monitor.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.appId;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appId", bVar.appId);
        }
        String str2 = bVar.bey;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pluginListenerName", bVar.bey);
        }
        String str3 = bVar.bez;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "reportMethodName", bVar.bez);
        }
        String str4 = bVar.beA;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "otherProxyClassName", bVar.beA);
        }
        String str5 = bVar.beB;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "otherFieldName", bVar.beB);
        }
        String str6 = bVar.beC;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "otherLevelFieldName", bVar.beC);
        }
        String str7 = bVar.beD;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "blockTag", bVar.beD);
        }
        return jSONObject;
    }
}
