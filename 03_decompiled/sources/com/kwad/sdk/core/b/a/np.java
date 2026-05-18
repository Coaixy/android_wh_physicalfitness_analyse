package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class np implements com.kwad.sdk.core.d<com.kwad.sdk.core.request.model.g> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.request.model.g gVar, JSONObject jSONObject) {
        a2(gVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.request.model.g gVar, JSONObject jSONObject) {
        return b2(gVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.request.model.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        gVar.aWK = jSONObject.optString("thirdUserId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(gVar.aWK)) {
            gVar.aWK = "";
        }
        gVar.aWL = jSONObject.optString("thirdUserName");
        if (obj.toString().equals(gVar.aWL)) {
            gVar.aWL = "";
        }
        gVar.thirdAge = jSONObject.optInt("thirdAge");
        gVar.thirdGender = jSONObject.optInt("thirdGender");
        gVar.thirdInterest = jSONObject.optString("thirdInterest");
        if (obj.toString().equals(gVar.thirdInterest)) {
            gVar.thirdInterest = "";
        }
        gVar.aWM = jSONObject.optString("authCode");
        if (obj.toString().equals(gVar.aWM)) {
            gVar.aWM = "";
        }
        gVar.serviceToken = jSONObject.optString("serviceToken");
        if (obj.toString().equals(gVar.serviceToken)) {
            gVar.serviceToken = "";
        }
        gVar.aWN = jSONObject.optString("authAppId");
        if (obj.toString().equals(gVar.aWN)) {
            gVar.aWN = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.request.model.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = gVar.aWK;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "thirdUserId", gVar.aWK);
        }
        String str2 = gVar.aWL;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "thirdUserName", gVar.aWL);
        }
        int i = gVar.thirdAge;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "thirdAge", i);
        }
        int i2 = gVar.thirdGender;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "thirdGender", i2);
        }
        String str3 = gVar.thirdInterest;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "thirdInterest", gVar.thirdInterest);
        }
        String str4 = gVar.aWM;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "authCode", gVar.aWM);
        }
        String str5 = gVar.serviceToken;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "serviceToken", gVar.serviceToken);
        }
        String str6 = gVar.aWN;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "authAppId", gVar.aWN);
        }
        return jSONObject;
    }
}
