package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ku implements com.kwad.sdk.core.d<com.kwad.components.ad.reward.retryReward.c> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.ad.reward.retryReward.c cVar, JSONObject jSONObject) {
        a2(cVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.ad.reward.retryReward.c cVar, JSONObject jSONObject) {
        return b2(cVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.ad.reward.retryReward.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.status = jSONObject.optInt("status");
        cVar.Ba = jSONObject.optString("convert_url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(cVar.Ba)) {
            cVar.Ba = "";
        }
        cVar.convertType = jSONObject.optInt("convert_type");
        cVar.Bb = jSONObject.optString("ad_desc");
        if (obj.toString().equals(cVar.Bb)) {
            cVar.Bb = "";
        }
        cVar.productName = jSONObject.optString("product_name");
        if (obj.toString().equals(cVar.productName)) {
            cVar.productName = "";
        }
        cVar.tw = jSONObject.optString("icon_url");
        if (obj.toString().equals(cVar.tw)) {
            cVar.tw = "";
        }
        cVar.errorCode = jSONObject.optInt("error_code");
        cVar.errorMsg = jSONObject.optString(com.hihonor.adsdk.base.g.j.e.a.hnadst);
        if (obj.toString().equals(cVar.errorMsg)) {
            cVar.errorMsg = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.ad.reward.retryReward.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = cVar.status;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i);
        }
        String str = cVar.Ba;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "convert_url", cVar.Ba);
        }
        int i2 = cVar.convertType;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "convert_type", i2);
        }
        String str2 = cVar.Bb;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_desc", cVar.Bb);
        }
        String str3 = cVar.productName;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "product_name", cVar.productName);
        }
        String str4 = cVar.tw;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "icon_url", cVar.tw);
        }
        int i3 = cVar.errorCode;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "error_code", i3);
        }
        String str5 = cVar.errorMsg;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.hihonor.adsdk.base.g.j.e.a.hnadst, cVar.errorMsg);
        }
        return jSONObject;
    }
}
