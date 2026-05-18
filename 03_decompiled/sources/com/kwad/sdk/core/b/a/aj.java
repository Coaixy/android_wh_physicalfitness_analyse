package com.kwad.sdk.core.b.a;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.igexin.assist.sdk.AssistPushConsts;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class aj implements com.kwad.sdk.core.d<com.kwad.sdk.core.adlog.c.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.adlog.c.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.adlog.c.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.adlog.c.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        AdTemplate adTemplate = new AdTemplate();
        aVar.adTemplate = adTemplate;
        adTemplate.parseJson(jSONObject.optJSONObject("adTemplate"));
        aVar.aLr = jSONObject.optJSONObject("extData");
        aVar.aJX = jSONObject.optInt("adActionType");
        aVar.aLs = jSONObject.optInt("photoPlaySecond");
        aVar.aLt = jSONObject.optInt("awardReceiveStage");
        aVar.mO = jSONObject.optInt("itemClickType");
        aVar.aLu = jSONObject.optInt("itemCloseType");
        aVar.aLv = jSONObject.optInt("elementType");
        aVar.aLw = jSONObject.optString("adRenderArea");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.aLw)) {
            aVar.aLw = "";
        }
        aVar.aLx = jSONObject.optLong("highestLossPrice");
        aVar.aLy = jSONObject.optInt("impFailReason");
        aVar.aLz = jSONObject.optLong("winEcpm");
        aVar.adnType = jSONObject.optInt("adnType");
        aVar.adnName = jSONObject.optString(MediationConstant.KEY_ADN_NAME);
        if (obj.toString().equals(aVar.adnName)) {
            aVar.adnName = "";
        }
        aVar.aLA = jSONObject.optString("adnAdvertiser");
        if (obj.toString().equals(aVar.aLA)) {
            aVar.aLA = "";
        }
        aVar.aLB = jSONObject.optString("adnTitle");
        if (obj.toString().equals(aVar.aLB)) {
            aVar.aLB = "";
        }
        aVar.aLC = jSONObject.optString("adnRequestId");
        if (obj.toString().equals(aVar.aLC)) {
            aVar.aLC = "";
        }
        aVar.aLD = jSONObject.optInt("adnShowType");
        aVar.aLE = jSONObject.optInt("adnClickType");
        aVar.adnMaterialType = jSONObject.optInt("adnMaterialType");
        aVar.adnMaterialUrl = jSONObject.optString("adnMaterialUrl");
        if (obj.toString().equals(aVar.adnMaterialUrl)) {
            aVar.adnMaterialUrl = "";
        }
        aVar.aLF = jSONObject.optInt("retainCodeType");
        aVar.Qm = jSONObject.optInt("photoSizeStyle");
        aVar.Qk = jSONObject.optString(AssistPushConsts.MSG_TYPE_PAYLOAD);
        if (obj.toString().equals(aVar.Qk)) {
            aVar.Qk = "";
        }
        aVar.aLG = jSONObject.optInt("deeplinkType");
        aVar.aLH = jSONObject.optString("deeplinkAppName");
        if (obj.toString().equals(aVar.aLH)) {
            aVar.aLH = "";
        }
        aVar.aLI = jSONObject.optInt("deeplinkFailedReason");
        aVar.downloadSource = jSONObject.optInt(com.huawei.hms.ads.gf.I);
        aVar.aLJ = jSONObject.optInt("isPackageChanged");
        aVar.aLK = jSONObject.optString("installedFrom");
        if (obj.toString().equals(aVar.aLK)) {
            aVar.aLK = "";
        }
        aVar.aLL = jSONObject.optString("downloadFailedReason");
        if (obj.toString().equals(aVar.aLL)) {
            aVar.aLL = "";
        }
        aVar.aLM = jSONObject.optInt("isChangedEndcard");
        aVar.aLN = jSONObject.optInt("adAggPageSource");
        aVar.aLO = jSONObject.optString("serverPackageName");
        if (obj.toString().equals(aVar.aLO)) {
            aVar.aLO = "";
        }
        aVar.aLP = jSONObject.optString("installedPackageName");
        if (obj.toString().equals(aVar.aLP)) {
            aVar.aLP = "";
        }
        aVar.aLQ = jSONObject.optInt("closeButtonImpressionTime");
        aVar.aLR = jSONObject.optInt("closeButtonClickTime");
        aVar.aLS = jSONObject.optLong("landingPageLoadedDuration");
        aVar.QP = jSONObject.optLong("leaveTime");
        aVar.aLT = jSONObject.optLong("adItemClickBackDuration");
        aVar.aLU = jSONObject.optInt("appStorePageType");
        aVar.aLV = jSONObject.optInt("installStatus");
        aVar.downloadStatus = jSONObject.optInt("downloadStatus");
        aVar.aLW = jSONObject.optInt("downloadCardType");
        a.C0779a c0779a = new a.C0779a();
        aVar.Ql = c0779a;
        c0779a.parseJson(jSONObject.optJSONObject("clientExtData"));
        aVar.acN = jSONObject.optInt("landingPageType");
        aVar.zw = jSONObject.optLong("playedDuration");
        aVar.aLX = jSONObject.optInt("playedRate");
        aVar.aLY = jSONObject.optInt("adOrder");
        aVar.Qj = jSONObject.optInt("adInterstitialSource");
        aVar.mR = jSONObject.optDouble("splashShakeAcceleration");
        aVar.aLZ = jSONObject.optString("splashInteractionRotateAngle");
        if (obj.toString().equals(aVar.aLZ)) {
            aVar.aLZ = "";
        }
        aVar.aMa = jSONObject.optInt("downloadInstallType");
        aVar.aMb = jSONObject.optInt("businessSceneType");
        aVar.adxResult = jSONObject.optInt("adxResult");
        aVar.aMc = jSONObject.optInt("fingerSwipeType");
        aVar.aMd = jSONObject.optInt("fingerSwipeDistance");
        aVar.aMe = jSONObject.optInt("finger_swipe_angle");
        aVar.Qn = jSONObject.optInt("triggerType");
        aVar.aMf = jSONObject.optInt("cardCloseType");
        aVar.aMg = jSONObject.optString("clientPkFailAdInfo");
        if (obj.toString().equals(aVar.aMg)) {
            aVar.aMg = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.adlog.c.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.a(jSONObject, "adTemplate", aVar.adTemplate);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "extData", aVar.aLr);
        int i = aVar.aJX;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adActionType", i);
        }
        int i2 = aVar.aLs;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "photoPlaySecond", i2);
        }
        int i3 = aVar.aLt;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "awardReceiveStage", i3);
        }
        int i4 = aVar.mO;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "itemClickType", i4);
        }
        int i5 = aVar.aLu;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "itemCloseType", i5);
        }
        int i6 = aVar.aLv;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "elementType", i6);
        }
        String str = aVar.aLw;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adRenderArea", aVar.aLw);
        }
        long j = aVar.aLx;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "highestLossPrice", j);
        }
        int i7 = aVar.aLy;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "impFailReason", i7);
        }
        long j2 = aVar.aLz;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "winEcpm", j2);
        }
        int i8 = aVar.adnType;
        if (i8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnType", i8);
        }
        String str2 = aVar.adnName;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, MediationConstant.KEY_ADN_NAME, aVar.adnName);
        }
        String str3 = aVar.aLA;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnAdvertiser", aVar.aLA);
        }
        String str4 = aVar.aLB;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnTitle", aVar.aLB);
        }
        String str5 = aVar.aLC;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnRequestId", aVar.aLC);
        }
        int i9 = aVar.aLD;
        if (i9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnShowType", i9);
        }
        int i10 = aVar.aLE;
        if (i10 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnClickType", i10);
        }
        int i11 = aVar.adnMaterialType;
        if (i11 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnMaterialType", i11);
        }
        String str6 = aVar.adnMaterialUrl;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adnMaterialUrl", aVar.adnMaterialUrl);
        }
        int i12 = aVar.aLF;
        if (i12 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "retainCodeType", i12);
        }
        int i13 = aVar.Qm;
        if (i13 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "photoSizeStyle", i13);
        }
        String str7 = aVar.Qk;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, AssistPushConsts.MSG_TYPE_PAYLOAD, aVar.Qk);
        }
        int i14 = aVar.aLG;
        if (i14 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deeplinkType", i14);
        }
        String str8 = aVar.aLH;
        if (str8 != null && !str8.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deeplinkAppName", aVar.aLH);
        }
        int i15 = aVar.aLI;
        if (i15 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deeplinkFailedReason", i15);
        }
        int i16 = aVar.downloadSource;
        if (i16 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.huawei.hms.ads.gf.I, i16);
        }
        int i17 = aVar.aLJ;
        if (i17 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isPackageChanged", i17);
        }
        String str9 = aVar.aLK;
        if (str9 != null && !str9.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "installedFrom", aVar.aLK);
        }
        String str10 = aVar.aLL;
        if (str10 != null && !str10.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "downloadFailedReason", aVar.aLL);
        }
        int i18 = aVar.aLM;
        if (i18 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isChangedEndcard", i18);
        }
        int i19 = aVar.aLN;
        if (i19 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adAggPageSource", i19);
        }
        String str11 = aVar.aLO;
        if (str11 != null && !str11.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "serverPackageName", aVar.aLO);
        }
        String str12 = aVar.aLP;
        if (str12 != null && !str12.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "installedPackageName", aVar.aLP);
        }
        int i20 = aVar.aLQ;
        if (i20 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "closeButtonImpressionTime", i20);
        }
        int i21 = aVar.aLR;
        if (i21 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "closeButtonClickTime", i21);
        }
        long j3 = aVar.aLS;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "landingPageLoadedDuration", j3);
        }
        long j4 = aVar.QP;
        if (j4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "leaveTime", j4);
        }
        long j5 = aVar.aLT;
        if (j5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adItemClickBackDuration", j5);
        }
        int i22 = aVar.aLU;
        if (i22 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appStorePageType", i22);
        }
        int i23 = aVar.aLV;
        if (i23 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "installStatus", i23);
        }
        int i24 = aVar.downloadStatus;
        if (i24 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "downloadStatus", i24);
        }
        int i25 = aVar.aLW;
        if (i25 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "downloadCardType", i25);
        }
        com.kwad.sdk.utils.ac.a(jSONObject, "clientExtData", aVar.Ql);
        int i26 = aVar.acN;
        if (i26 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "landingPageType", i26);
        }
        long j6 = aVar.zw;
        if (j6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playedDuration", j6);
        }
        int i27 = aVar.aLX;
        if (i27 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playedRate", i27);
        }
        int i28 = aVar.aLY;
        if (i28 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adOrder", i28);
        }
        int i29 = aVar.Qj;
        if (i29 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adInterstitialSource", i29);
        }
        double d = aVar.mR;
        if (d != 0.0d) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "splashShakeAcceleration", d);
        }
        String str13 = aVar.aLZ;
        if (str13 != null && !str13.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "splashInteractionRotateAngle", aVar.aLZ);
        }
        int i30 = aVar.aMa;
        if (i30 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "downloadInstallType", i30);
        }
        int i31 = aVar.aMb;
        if (i31 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "businessSceneType", i31);
        }
        int i32 = aVar.adxResult;
        if (i32 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adxResult", i32);
        }
        int i33 = aVar.aMc;
        if (i33 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "fingerSwipeType", i33);
        }
        int i34 = aVar.aMd;
        if (i34 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "fingerSwipeDistance", i34);
        }
        int i35 = aVar.aMe;
        if (i35 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "finger_swipe_angle", i35);
        }
        int i36 = aVar.Qn;
        if (i36 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "triggerType", i36);
        }
        int i37 = aVar.aMf;
        if (i37 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "cardCloseType", i37);
        }
        String str14 = aVar.aMg;
        if (str14 != null && !str14.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "clientPkFailAdInfo", aVar.aMg);
        }
        return jSONObject;
    }
}
