package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class en implements com.kwad.sdk.core.d<com.kwad.sdk.crash.model.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.crash.model.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.crash.model.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.crash.model.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.bdF = jSONObject.optInt("funcSwitch");
        bVar.bdG = jSONObject.optString("minSdkVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.bdG)) {
            bVar.bdG = "";
        }
        bVar.bdH = jSONObject.optString("maxSdkVersionExclude");
        if (obj.toString().equals(bVar.bdH)) {
            bVar.bdH = "";
        }
        bVar.sdkType = jSONObject.optInt("sdkType");
        bVar.bdI = jSONObject.optString("md5V7");
        if (obj.toString().equals(bVar.bdI)) {
            bVar.bdI = "";
        }
        bVar.bdJ = jSONObject.optString("md5V8");
        if (obj.toString().equals(bVar.bdJ)) {
            bVar.bdJ = "";
        }
        bVar.version = jSONObject.optString("version");
        if (obj.toString().equals(bVar.version)) {
            bVar.version = "";
        }
        bVar.bdK = jSONObject.optString("v7Url");
        if (obj.toString().equals(bVar.bdK)) {
            bVar.bdK = "";
        }
        bVar.bdL = jSONObject.optString("v8Url");
        if (obj.toString().equals(bVar.bdL)) {
            bVar.bdL = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.crash.model.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = bVar.bdF;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "funcSwitch", i);
        }
        String str = bVar.bdG;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "minSdkVersion", bVar.bdG);
        }
        String str2 = bVar.bdH;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "maxSdkVersionExclude", bVar.bdH);
        }
        int i2 = bVar.sdkType;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkType", i2);
        }
        String str3 = bVar.bdI;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "md5V7", bVar.bdI);
        }
        String str4 = bVar.bdJ;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "md5V8", bVar.bdJ);
        }
        String str5 = bVar.version;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "version", bVar.version);
        }
        String str6 = bVar.bdK;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "v7Url", bVar.bdK);
        }
        String str7 = bVar.bdL;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "v8Url", bVar.bdL);
        }
        return jSONObject;
    }
}
