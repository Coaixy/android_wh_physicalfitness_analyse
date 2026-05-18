package com.kwad.sdk.core.b.a;

import com.kwad.components.core.webview.jshandler.aj;
import com.tencent.open.SocialConstants;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class nn implements com.kwad.sdk.core.d<aj.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(aj.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(aj.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(aj.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.type = jSONObject.optInt("type");
        aVar.appName = jSONObject.optString("appName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.appName)) {
            aVar.appName = "";
        }
        aVar.pkgName = jSONObject.optString("pkgName");
        if (obj.toString().equals(aVar.pkgName)) {
            aVar.pkgName = "";
        }
        aVar.version = jSONObject.optString("version");
        if (obj.toString().equals(aVar.version)) {
            aVar.version = "";
        }
        aVar.versionCode = jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.aX);
        aVar.apZ = jSONObject.optInt("appSize");
        aVar.md5 = jSONObject.optString("md5");
        if (obj.toString().equals(aVar.md5)) {
            aVar.md5 = "";
        }
        aVar.url = jSONObject.optString("url");
        if (obj.toString().equals(aVar.url)) {
            aVar.url = "";
        }
        aVar.aqa = jSONObject.optString("appLink");
        if (obj.toString().equals(aVar.aqa)) {
            aVar.aqa = "";
        }
        aVar.icon = jSONObject.optString("icon");
        if (obj.toString().equals(aVar.icon)) {
            aVar.icon = "";
        }
        aVar.tx = jSONObject.optString(SocialConstants.PARAM_APP_DESC);
        if (obj.toString().equals(aVar.tx)) {
            aVar.tx = "";
        }
        aVar.appId = jSONObject.optString("appId");
        if (obj.toString().equals(aVar.appId)) {
            aVar.appId = "";
        }
        aVar.aqb = jSONObject.optString("marketUri");
        if (obj.toString().equals(aVar.aqb)) {
            aVar.aqb = "";
        }
        aVar.aqc = jSONObject.optBoolean("disableLandingPageDeepLink");
        aVar.aqd = jSONObject.optBoolean("isLandscapeSupported");
        aVar.aqe = jSONObject.optBoolean("isFromLive");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(aj.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.type;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "type", i);
        }
        String str = aVar.appName;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appName", aVar.appName);
        }
        String str2 = aVar.pkgName;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pkgName", aVar.pkgName);
        }
        String str3 = aVar.version;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "version", aVar.version);
        }
        int i2 = aVar.versionCode;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.huawei.openalliance.ad.constant.ba.aX, i2);
        }
        int i3 = aVar.apZ;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appSize", i3);
        }
        String str4 = aVar.md5;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "md5", aVar.md5);
        }
        String str5 = aVar.url;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "url", aVar.url);
        }
        String str6 = aVar.aqa;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appLink", aVar.aqa);
        }
        String str7 = aVar.icon;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "icon", aVar.icon);
        }
        String str8 = aVar.tx;
        if (str8 != null && !str8.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, SocialConstants.PARAM_APP_DESC, aVar.tx);
        }
        String str9 = aVar.appId;
        if (str9 != null && !str9.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appId", aVar.appId);
        }
        String str10 = aVar.aqb;
        if (str10 != null && !str10.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "marketUri", aVar.aqb);
        }
        boolean z = aVar.aqc;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "disableLandingPageDeepLink", z);
        }
        boolean z2 = aVar.aqd;
        if (z2) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isLandscapeSupported", z2);
        }
        boolean z3 = aVar.aqe;
        if (z3) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isFromLive", z3);
        }
        return jSONObject;
    }
}
