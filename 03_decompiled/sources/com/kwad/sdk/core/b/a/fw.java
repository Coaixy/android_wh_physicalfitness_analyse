package com.kwad.sdk.core.b.a;

import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.push.AttributionReporter;
import com.kwad.sdk.core.webview.d.a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class fw implements com.kwad.sdk.core.d<a.C0798a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0798a c0798a, JSONObject jSONObject) {
        a2(c0798a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0798a c0798a, JSONObject jSONObject) {
        return b2(c0798a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0798a c0798a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0798a.SDKVersion = jSONObject.optString("SDKVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c0798a.SDKVersion)) {
            c0798a.SDKVersion = "";
        }
        c0798a.SDKVersionCode = jSONObject.optInt("SDKVersionCode");
        c0798a.aVz = jSONObject.optString("tkVersion");
        if (obj.toString().equals(c0798a.aVz)) {
            c0798a.aVz = "";
        }
        c0798a.sdkApiVersion = jSONObject.optString("sdkApiVersion");
        if (obj.toString().equals(c0798a.sdkApiVersion)) {
            c0798a.sdkApiVersion = "";
        }
        c0798a.sdkApiVersionCode = jSONObject.optInt("sdkApiVersionCode");
        c0798a.sdkType = jSONObject.optInt("sdkType");
        c0798a.appVersion = jSONObject.optString(AttributionReporter.APP_VERSION);
        if (obj.toString().equals(c0798a.appVersion)) {
            c0798a.appVersion = "";
        }
        c0798a.appName = jSONObject.optString("appName");
        if (obj.toString().equals(c0798a.appName)) {
            c0798a.appName = "";
        }
        c0798a.appId = jSONObject.optString("appId");
        if (obj.toString().equals(c0798a.appId)) {
            c0798a.appId = "";
        }
        c0798a.bcc = jSONObject.optString("globalId");
        if (obj.toString().equals(c0798a.bcc)) {
            c0798a.bcc = "";
        }
        c0798a.aWn = jSONObject.optString("eGid");
        if (obj.toString().equals(c0798a.aWn)) {
            c0798a.aWn = "";
        }
        c0798a.aWm = jSONObject.optString("deviceSig");
        if (obj.toString().equals(c0798a.aWm)) {
            c0798a.aWm = "";
        }
        c0798a.apP = jSONObject.optString("networkType");
        if (obj.toString().equals(c0798a.apP)) {
            c0798a.apP = "";
        }
        c0798a.apQ = jSONObject.optString("manufacturer");
        if (obj.toString().equals(c0798a.apQ)) {
            c0798a.apQ = "";
        }
        c0798a.model = jSONObject.optString("model");
        if (obj.toString().equals(c0798a.model)) {
            c0798a.model = "";
        }
        c0798a.MJ = jSONObject.optString("deviceBrand");
        if (obj.toString().equals(c0798a.MJ)) {
            c0798a.MJ = "";
        }
        c0798a.apR = jSONObject.optInt("osType");
        c0798a.apS = jSONObject.optString("systemVersion");
        if (obj.toString().equals(c0798a.apS)) {
            c0798a.apS = "";
        }
        c0798a.apT = jSONObject.optInt("osApi");
        c0798a.apU = jSONObject.optString("language");
        if (obj.toString().equals(c0798a.apU)) {
            c0798a.apU = "";
        }
        c0798a.TP = jSONObject.optString("locale");
        if (obj.toString().equals(c0798a.TP)) {
            c0798a.TP = "";
        }
        c0798a.bcd = jSONObject.optString(Constant.MAP_KEY_UUID);
        if (obj.toString().equals(c0798a.bcd)) {
            c0798a.bcd = "";
        }
        c0798a.bce = jSONObject.optBoolean("isDynamic");
        c0798a.RC = jSONObject.optInt("screenWidth");
        c0798a.RB = jSONObject.optInt("screenHeight");
        c0798a.aQl = jSONObject.optString("imei");
        if (obj.toString().equals(c0798a.aQl)) {
            c0798a.aQl = "";
        }
        c0798a.aQm = jSONObject.optString(com.hihonor.adsdk.base.g.j.e.a.hnadsw);
        if (obj.toString().equals(c0798a.aQm)) {
            c0798a.aQm = "";
        }
        c0798a.aWk = jSONObject.optString(CacheDataUtils.DEVICE_KEY_ANDROID_ID);
        if (obj.toString().equals(c0798a.aWk)) {
            c0798a.aWk = "";
        }
        c0798a.aWA = jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_MAC);
        if (obj.toString().equals(c0798a.aWA)) {
            c0798a.aWA = "";
        }
        c0798a.apV = jSONObject.optInt("statusBarHeight");
        c0798a.apW = jSONObject.optInt("titleBarHeight");
        c0798a.bcf = jSONObject.optString("bridgeVersion");
        if (obj.toString().equals(c0798a.bcf)) {
            c0798a.bcf = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0798a c0798a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c0798a.SDKVersion;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "SDKVersion", c0798a.SDKVersion);
        }
        int i = c0798a.SDKVersionCode;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "SDKVersionCode", i);
        }
        String str2 = c0798a.aVz;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "tkVersion", c0798a.aVz);
        }
        String str3 = c0798a.sdkApiVersion;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkApiVersion", c0798a.sdkApiVersion);
        }
        int i2 = c0798a.sdkApiVersionCode;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkApiVersionCode", i2);
        }
        int i3 = c0798a.sdkType;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkType", i3);
        }
        String str4 = c0798a.appVersion;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, AttributionReporter.APP_VERSION, c0798a.appVersion);
        }
        String str5 = c0798a.appName;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appName", c0798a.appName);
        }
        String str6 = c0798a.appId;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appId", c0798a.appId);
        }
        String str7 = c0798a.bcc;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "globalId", c0798a.bcc);
        }
        String str8 = c0798a.aWn;
        if (str8 != null && !str8.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "eGid", c0798a.aWn);
        }
        String str9 = c0798a.aWm;
        if (str9 != null && !str9.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceSig", c0798a.aWm);
        }
        String str10 = c0798a.apP;
        if (str10 != null && !str10.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "networkType", c0798a.apP);
        }
        String str11 = c0798a.apQ;
        if (str11 != null && !str11.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "manufacturer", c0798a.apQ);
        }
        String str12 = c0798a.model;
        if (str12 != null && !str12.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "model", c0798a.model);
        }
        String str13 = c0798a.MJ;
        if (str13 != null && !str13.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceBrand", c0798a.MJ);
        }
        int i4 = c0798a.apR;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "osType", i4);
        }
        String str14 = c0798a.apS;
        if (str14 != null && !str14.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "systemVersion", c0798a.apS);
        }
        int i5 = c0798a.apT;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "osApi", i5);
        }
        String str15 = c0798a.apU;
        if (str15 != null && !str15.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "language", c0798a.apU);
        }
        String str16 = c0798a.TP;
        if (str16 != null && !str16.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "locale", c0798a.TP);
        }
        String str17 = c0798a.bcd;
        if (str17 != null && !str17.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, Constant.MAP_KEY_UUID, c0798a.bcd);
        }
        boolean z = c0798a.bce;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isDynamic", z);
        }
        int i6 = c0798a.RC;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenWidth", i6);
        }
        int i7 = c0798a.RB;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenHeight", i7);
        }
        String str18 = c0798a.aQl;
        if (str18 != null && !str18.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "imei", c0798a.aQl);
        }
        String str19 = c0798a.aQm;
        if (str19 != null && !str19.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.hihonor.adsdk.base.g.j.e.a.hnadsw, c0798a.aQm);
        }
        String str20 = c0798a.aWk;
        if (str20 != null && !str20.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, CacheDataUtils.DEVICE_KEY_ANDROID_ID, c0798a.aWk);
        }
        String str21 = c0798a.aWA;
        if (str21 != null && !str21.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, SocializeProtocolConstants.PROTOCOL_KEY_MAC, c0798a.aWA);
        }
        int i8 = c0798a.apV;
        if (i8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "statusBarHeight", i8);
        }
        int i9 = c0798a.apW;
        if (i9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "titleBarHeight", i9);
        }
        String str22 = c0798a.bcf;
        if (str22 != null && !str22.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "bridgeVersion", c0798a.bcf);
        }
        return jSONObject;
    }
}
