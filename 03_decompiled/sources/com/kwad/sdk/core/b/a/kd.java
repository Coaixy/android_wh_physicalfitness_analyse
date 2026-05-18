package com.kwad.sdk.core.b.a;

import com.huawei.hms.push.AttributionReporter;
import com.kwad.components.core.webview.jshandler.ah;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class kd implements com.kwad.sdk.core.d<ah.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(ah.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(ah.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(ah.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.SDKVersion = jSONObject.optString("SDKVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.SDKVersion)) {
            aVar.SDKVersion = "";
        }
        aVar.SDKVersionCode = jSONObject.optInt("SDKVersionCode");
        aVar.sdkApiVersion = jSONObject.optString("sdkApiVersion");
        if (obj.toString().equals(aVar.sdkApiVersion)) {
            aVar.sdkApiVersion = "";
        }
        aVar.sdkApiVersionCode = jSONObject.optInt("sdkApiVersionCode");
        aVar.sdkType = jSONObject.optInt("sdkType");
        aVar.appVersion = jSONObject.optString(AttributionReporter.APP_VERSION);
        if (obj.toString().equals(aVar.appVersion)) {
            aVar.appVersion = "";
        }
        aVar.appName = jSONObject.optString("appName");
        if (obj.toString().equals(aVar.appName)) {
            aVar.appName = "";
        }
        aVar.appId = jSONObject.optString("appId");
        if (obj.toString().equals(aVar.appId)) {
            aVar.appId = "";
        }
        aVar.apP = jSONObject.optString("networkType");
        if (obj.toString().equals(aVar.apP)) {
            aVar.apP = "";
        }
        aVar.apQ = jSONObject.optString("manufacturer");
        if (obj.toString().equals(aVar.apQ)) {
            aVar.apQ = "";
        }
        aVar.model = jSONObject.optString("model");
        if (obj.toString().equals(aVar.model)) {
            aVar.model = "";
        }
        aVar.MJ = jSONObject.optString("deviceBrand");
        if (obj.toString().equals(aVar.MJ)) {
            aVar.MJ = "";
        }
        aVar.apR = jSONObject.optInt("osType");
        aVar.apS = jSONObject.optString("systemVersion");
        if (obj.toString().equals(aVar.apS)) {
            aVar.apS = "";
        }
        aVar.apT = jSONObject.optInt("osApi");
        aVar.apU = jSONObject.optString("language");
        if (obj.toString().equals(aVar.apU)) {
            aVar.apU = "";
        }
        aVar.TP = jSONObject.optString("locale");
        if (obj.toString().equals(aVar.TP)) {
            aVar.TP = "";
        }
        aVar.RC = jSONObject.optInt("screenWidth");
        aVar.RB = jSONObject.optInt("screenHeight");
        aVar.apV = jSONObject.optInt("statusBarHeight");
        aVar.apW = jSONObject.optInt("titleBarHeight");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(ah.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.SDKVersion;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "SDKVersion", aVar.SDKVersion);
        }
        int i = aVar.SDKVersionCode;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "SDKVersionCode", i);
        }
        String str2 = aVar.sdkApiVersion;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkApiVersion", aVar.sdkApiVersion);
        }
        int i2 = aVar.sdkApiVersionCode;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkApiVersionCode", i2);
        }
        int i3 = aVar.sdkType;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkType", i3);
        }
        String str3 = aVar.appVersion;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, AttributionReporter.APP_VERSION, aVar.appVersion);
        }
        String str4 = aVar.appName;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appName", aVar.appName);
        }
        String str5 = aVar.appId;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appId", aVar.appId);
        }
        String str6 = aVar.apP;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "networkType", aVar.apP);
        }
        String str7 = aVar.apQ;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "manufacturer", aVar.apQ);
        }
        String str8 = aVar.model;
        if (str8 != null && !str8.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "model", aVar.model);
        }
        String str9 = aVar.MJ;
        if (str9 != null && !str9.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceBrand", aVar.MJ);
        }
        int i4 = aVar.apR;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "osType", i4);
        }
        String str10 = aVar.apS;
        if (str10 != null && !str10.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "systemVersion", aVar.apS);
        }
        int i5 = aVar.apT;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "osApi", i5);
        }
        String str11 = aVar.apU;
        if (str11 != null && !str11.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "language", aVar.apU);
        }
        String str12 = aVar.TP;
        if (str12 != null && !str12.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "locale", aVar.TP);
        }
        int i6 = aVar.RC;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenWidth", i6);
        }
        int i7 = aVar.RB;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenHeight", i7);
        }
        int i8 = aVar.apV;
        if (i8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "statusBarHeight", i8);
        }
        int i9 = aVar.apW;
        if (i9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "titleBarHeight", i9);
        }
        return jSONObject;
    }
}
