package com.kwad.sdk.core.b.a;

import com.tencent.connect.common.Constants;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class dv implements com.kwad.sdk.core.d<com.kwad.sdk.core.request.model.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.request.model.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.request.model.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.request.model.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.aQl = jSONObject.optString("imei");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.aQl)) {
            bVar.aQl = "";
        }
        bVar.aWd = jSONObject.optString("imei1");
        if (obj.toString().equals(bVar.aWd)) {
            bVar.aWd = "";
        }
        bVar.aWe = jSONObject.optString("imei2");
        if (obj.toString().equals(bVar.aWe)) {
            bVar.aWe = "";
        }
        bVar.aWf = jSONObject.optString("meid");
        if (obj.toString().equals(bVar.aWf)) {
            bVar.aWf = "";
        }
        bVar.aQm = jSONObject.optString(com.hihonor.adsdk.base.g.j.e.a.hnadsw);
        if (obj.toString().equals(bVar.aQm)) {
            bVar.aQm = "";
        }
        bVar.aWg = jSONObject.optString("appMkt");
        if (obj.toString().equals(bVar.aWg)) {
            bVar.aWg = "";
        }
        bVar.aWh = jSONObject.optString("appMktParam");
        if (obj.toString().equals(bVar.aWh)) {
            bVar.aWh = "";
        }
        bVar.ML = jSONObject.optString("romName");
        if (obj.toString().equals(bVar.ML)) {
            bVar.ML = "";
        }
        bVar.apR = jSONObject.optInt("osType");
        bVar.apT = jSONObject.optInt("osApi");
        bVar.MK = jSONObject.optString(CacheDataUtils.DEVICE_KEY_OS_VERSION);
        if (obj.toString().equals(bVar.MK)) {
            bVar.MK = "";
        }
        bVar.apU = jSONObject.optString("language");
        if (obj.toString().equals(bVar.apU)) {
            bVar.apU = "";
        }
        bVar.RC = jSONObject.optInt("screenWidth");
        bVar.RB = jSONObject.optInt("screenHeight");
        bVar.aWi = jSONObject.optInt("deviceWidth");
        bVar.aWj = jSONObject.optInt("deviceHeight");
        bVar.aWk = jSONObject.optString(CacheDataUtils.DEVICE_KEY_ANDROID_ID);
        if (obj.toString().equals(bVar.aWk)) {
            bVar.aWk = "";
        }
        bVar.MM = jSONObject.optString("deviceId");
        if (obj.toString().equals(bVar.MM)) {
            bVar.MM = "";
        }
        bVar.aWl = jSONObject.optString("deviceVendor");
        if (obj.toString().equals(bVar.aWl)) {
            bVar.aWl = "";
        }
        bVar.aow = jSONObject.optInt(Constants.PARAM_PLATFORM);
        bVar.MI = jSONObject.optString("deviceModel");
        if (obj.toString().equals(bVar.MI)) {
            bVar.MI = "";
        }
        bVar.MJ = jSONObject.optString("deviceBrand");
        if (obj.toString().equals(bVar.MJ)) {
            bVar.MJ = "";
        }
        bVar.aWm = jSONObject.optString("deviceSig");
        if (obj.toString().equals(bVar.aWm)) {
            bVar.aWm = "";
        }
        bVar.aWn = jSONObject.optString("eGid");
        if (obj.toString().equals(bVar.aWn)) {
            bVar.aWn = "";
        }
        bVar.aWo = jSONObject.optJSONArray("appPackageName");
        bVar.aWp = jSONObject.optString("uaidToken");
        if (obj.toString().equals(bVar.aWp)) {
            bVar.aWp = "";
        }
        bVar.uaid = jSONObject.optString("uaid");
        if (obj.toString().equals(bVar.uaid)) {
            bVar.uaid = "";
        }
        bVar.aWq = jSONObject.optString("arch");
        if (obj.toString().equals(bVar.aWq)) {
            bVar.aWq = "";
        }
        bVar.aWr = jSONObject.optInt("screenDirection");
        bVar.aWs = jSONObject.optString("kwaiVersionName");
        if (obj.toString().equals(bVar.aWs)) {
            bVar.aWs = "";
        }
        bVar.aWt = jSONObject.optString("kwaiNebulaVersionName");
        if (obj.toString().equals(bVar.aWt)) {
            bVar.aWt = "";
        }
        bVar.aWu = jSONObject.optString("wechatVersionName");
        if (obj.toString().equals(bVar.aWu)) {
            bVar.aWu = "";
        }
        bVar.aWv = jSONObject.optLong("sourceFlag");
        bVar.aWw = jSONObject.optString("systemBootTime");
        if (obj.toString().equals(bVar.aWw)) {
            bVar.aWw = "";
        }
        bVar.aWx = jSONObject.optString("systemUpdateTime");
        if (obj.toString().equals(bVar.aWx)) {
            bVar.aWx = "";
        }
        bVar.aWy = jSONObject.optInt("probeBatch");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.request.model.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.aQl;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "imei", bVar.aQl);
        }
        String str2 = bVar.aWd;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "imei1", bVar.aWd);
        }
        String str3 = bVar.aWe;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "imei2", bVar.aWe);
        }
        String str4 = bVar.aWf;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "meid", bVar.aWf);
        }
        String str5 = bVar.aQm;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.hihonor.adsdk.base.g.j.e.a.hnadsw, bVar.aQm);
        }
        String str6 = bVar.aWg;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appMkt", bVar.aWg);
        }
        String str7 = bVar.aWh;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appMktParam", bVar.aWh);
        }
        String str8 = bVar.ML;
        if (str8 != null && !str8.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "romName", bVar.ML);
        }
        int i = bVar.apR;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "osType", i);
        }
        int i2 = bVar.apT;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "osApi", i2);
        }
        String str9 = bVar.MK;
        if (str9 != null && !str9.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, CacheDataUtils.DEVICE_KEY_OS_VERSION, bVar.MK);
        }
        String str10 = bVar.apU;
        if (str10 != null && !str10.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "language", bVar.apU);
        }
        int i3 = bVar.RC;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenWidth", i3);
        }
        int i4 = bVar.RB;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenHeight", i4);
        }
        int i5 = bVar.aWi;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceWidth", i5);
        }
        int i6 = bVar.aWj;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceHeight", i6);
        }
        String str11 = bVar.aWk;
        if (str11 != null && !str11.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, CacheDataUtils.DEVICE_KEY_ANDROID_ID, bVar.aWk);
        }
        String str12 = bVar.MM;
        if (str12 != null && !str12.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceId", bVar.MM);
        }
        String str13 = bVar.aWl;
        if (str13 != null && !str13.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceVendor", bVar.aWl);
        }
        int i7 = bVar.aow;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, Constants.PARAM_PLATFORM, i7);
        }
        String str14 = bVar.MI;
        if (str14 != null && !str14.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceModel", bVar.MI);
        }
        String str15 = bVar.MJ;
        if (str15 != null && !str15.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceBrand", bVar.MJ);
        }
        String str16 = bVar.aWm;
        if (str16 != null && !str16.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deviceSig", bVar.aWm);
        }
        String str17 = bVar.aWn;
        if (str17 != null && !str17.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "eGid", bVar.aWn);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "appPackageName", bVar.aWo);
        String str18 = bVar.aWp;
        if (str18 != null && !str18.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "uaidToken", bVar.aWp);
        }
        String str19 = bVar.uaid;
        if (str19 != null && !str19.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "uaid", bVar.uaid);
        }
        String str20 = bVar.aWq;
        if (str20 != null && !str20.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "arch", bVar.aWq);
        }
        int i8 = bVar.aWr;
        if (i8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenDirection", i8);
        }
        String str21 = bVar.aWs;
        if (str21 != null && !str21.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "kwaiVersionName", bVar.aWs);
        }
        String str22 = bVar.aWt;
        if (str22 != null && !str22.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "kwaiNebulaVersionName", bVar.aWt);
        }
        String str23 = bVar.aWu;
        if (str23 != null && !str23.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "wechatVersionName", bVar.aWu);
        }
        long j = bVar.aWv;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sourceFlag", j);
        }
        String str24 = bVar.aWw;
        if (str24 != null && !str24.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "systemBootTime", bVar.aWw);
        }
        String str25 = bVar.aWx;
        if (str25 != null && !str25.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "systemUpdateTime", bVar.aWx);
        }
        int i9 = bVar.aWy;
        if (i9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "probeBatch", i9);
        }
        return jSONObject;
    }
}
