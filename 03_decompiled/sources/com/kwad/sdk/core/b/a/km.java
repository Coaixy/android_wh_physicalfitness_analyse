package com.kwad.sdk.core.b.a;

import com.byazt.pw.BaseConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.igexin.assist.sdk.AssistPushConsts;
import com.kwad.sdk.core.report.n;
import com.kwad.sdk.core.scene.URLPackage;
import com.opos.mobad.activity.VideoActivity;
import com.yfanads.ads.chanel.ks.utils.KSUtil;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class km implements com.kwad.sdk.core.d<com.kwad.sdk.core.report.n> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.report.n nVar, JSONObject jSONObject) {
        a2(nVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.report.n nVar, JSONObject jSONObject) {
        return b2(nVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.report.n nVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        nVar.timestamp = jSONObject.optLong("timestamp");
        nVar.sessionId = jSONObject.optString("sessionId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(nVar.sessionId)) {
            nVar.sessionId = "";
        }
        nVar.Od = jSONObject.optLong("seq");
        nVar.aUE = jSONObject.optLong("listId");
        nVar.actionType = jSONObject.optLong(VideoActivity.EXTRA_KEY_ACTION_TYPE);
        nVar.Qk = jSONObject.optString(AssistPushConsts.MSG_TYPE_PAYLOAD);
        if (obj.toString().equals(nVar.Qk)) {
            nVar.Qk = "";
        }
        nVar.llsid = jSONObject.optLong(KSUtil.REQUEST_ID);
        nVar.aUF = jSONObject.optJSONObject(BaseConstants.EVENT_LABEL_EXTRA);
        nVar.aUG = jSONObject.optJSONObject("impAdExtra");
        nVar.posId = jSONObject.optLong("posId");
        nVar.contentType = jSONObject.optInt("contentType");
        nVar.realShowType = jSONObject.optInt("realShowType");
        nVar.photoId = jSONObject.optLong("photoId");
        nVar.position = jSONObject.optLong("position");
        nVar.aUH = jSONObject.optLong("serverPosition");
        nVar.aUI = jSONObject.optLong("photoDuration");
        nVar.aUJ = jSONObject.optLong("effectivePlayDuration");
        nVar.aoQ = jSONObject.optLong("playDuration");
        nVar.blockDuration = jSONObject.optLong("blockDuration");
        nVar.aUK = jSONObject.optLong("intervalDuration");
        nVar.aUL = jSONObject.optLong("allIntervalDuration");
        nVar.aUM = jSONObject.optLong("flowSdk");
        nVar.aUN = jSONObject.optLong("blockTimes");
        nVar.contentSourceType = jSONObject.optInt("contentSourceType", new Integer("0").intValue());
        nVar.aLN = jSONObject.optInt("adAggPageSource");
        nVar.entryPageSource = jSONObject.optString("entryPageSource");
        if (obj.toString().equals(nVar.entryPageSource)) {
            nVar.entryPageSource = "";
        }
        URLPackage uRLPackage = new URLPackage();
        nVar.urlPackage = uRLPackage;
        uRLPackage.parseJson(jSONObject.optJSONObject("urlPackage"));
        URLPackage uRLPackage2 = new URLPackage();
        nVar.aUO = uRLPackage2;
        uRLPackage2.parseJson(jSONObject.optJSONObject("referURLPackage"));
        nVar.authorId = jSONObject.optLong(URLPackage.KEY_AUTHOR_ID);
        nVar.aUP = jSONObject.optString("photoSize");
        if (obj.toString().equals(nVar.aUP)) {
            nVar.aUP = "";
        }
        nVar.aUQ = jSONObject.optJSONArray("appInstalled");
        nVar.aUR = jSONObject.optJSONArray("appUninstalled");
        n.a aVar = new n.a();
        nVar.aUS = aVar;
        aVar.parseJson(jSONObject.optJSONObject("clientExt"));
        nVar.aUT = jSONObject.optInt("playerType");
        nVar.aUU = jSONObject.optInt("uiType");
        nVar.aUV = jSONObject.optInt("isLeftSlipStatus", new Integer("0").intValue());
        nVar.aqm = jSONObject.optInt("refreshType");
        nVar.aUW = jSONObject.optInt("photoResponseType", new Integer("0").intValue());
        nVar.aUX = jSONObject.optString("failUrl");
        if (obj.toString().equals(nVar.aUX)) {
            nVar.aUX = "";
        }
        nVar.errorMsg = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
        if (obj.toString().equals(nVar.errorMsg)) {
            nVar.errorMsg = "";
        }
        nVar.errorCode = jSONObject.optInt("errorCode", new Integer("0").intValue());
        nVar.creativeId = jSONObject.optLong("creativeId");
        nVar.aVa = jSONObject.optString("cacheFailedReason");
        if (obj.toString().equals(nVar.aVa)) {
            nVar.aVa = "";
        }
        nVar.aVb = jSONObject.optJSONObject("appExt");
        nVar.aVc = jSONObject.optJSONArray("appRunningInfoList");
        nVar.downloadDuration = jSONObject.optLong("downloadDuration");
        nVar.pageType = jSONObject.optInt("pageType", new Integer("0").intValue());
        nVar.aVd = jSONObject.optInt("speedLimitStatus");
        nVar.aVe = jSONObject.optInt("speedLimitThreshold");
        nVar.aVf = jSONObject.optInt("currentRealDownloadSpeed");
        nVar.aVh = jSONObject.optJSONArray("sdkPlatform");
        nVar.aVi = jSONObject.optBoolean("isKsUnion");
        nVar.aVj = jSONObject.optString("trackMethodName");
        if (obj.toString().equals(nVar.aVj)) {
            nVar.aVj = "";
        }
        nVar.aVk = jSONObject.optInt("viewModeType", new Integer("0").intValue());
        nVar.clickTime = jSONObject.optLong("clickTime");
        nVar.aVm = jSONObject.optLong("frameRenderTime");
        nVar.aVn = jSONObject.optInt("playerEnterAction");
        nVar.aVo = jSONObject.optString("requestUrl");
        if (obj.toString().equals(nVar.aVo)) {
            nVar.aVo = "";
        }
        nVar.aVp = jSONObject.optLong("requestTotalTime");
        nVar.aVq = jSONObject.optLong("requestResponseTime");
        nVar.aVr = jSONObject.optLong("requestParseDataTime");
        nVar.aVs = jSONObject.optLong("requestCallbackTime");
        nVar.aVt = jSONObject.optString("requestFailReason");
        if (obj.toString().equals(nVar.aVt)) {
            nVar.aVt = "";
        }
        nVar.aiK = jSONObject.optString("pageName");
        if (obj.toString().equals(nVar.aiK)) {
            nVar.aiK = "";
        }
        nVar.aiS = jSONObject.optLong("pageCreateTime");
        nVar.aiT = jSONObject.optLong("pageResumeTime");
        nVar.aVu = jSONObject.optInt("trackUrlType");
        nVar.aVv = jSONObject.optJSONArray("trackUrlList");
        nVar.aiR = jSONObject.optLong("pageLaunchTime");
        nVar.aVy = jSONObject.optJSONArray("appAuthorityInfoList");
        nVar.aVz = jSONObject.optString("tkVersion");
        if (obj.toString().equals(nVar.aVz)) {
            nVar.aVz = "";
        }
        nVar.aVA = jSONObject.optString("jsVersion");
        if (obj.toString().equals(nVar.aVA)) {
            nVar.aVA = "";
        }
        nVar.aVB = jSONObject.optString("jsFileName");
        if (obj.toString().equals(nVar.aVB)) {
            nVar.aVB = "";
        }
        nVar.aVC = jSONObject.optString("jsErrorMsg");
        if (obj.toString().equals(nVar.aVC)) {
            nVar.aVC = "";
        }
        nVar.aVD = jSONObject.optString("jsConfig");
        if (obj.toString().equals(nVar.aVD)) {
            nVar.aVD = "";
        }
        nVar.aVE = jSONObject.optInt("adBizType");
        nVar.aVF = jSONObject.optString("customKey");
        if (obj.toString().equals(nVar.aVF)) {
            nVar.aVF = "";
        }
        nVar.aVG = jSONObject.optString("customValue");
        if (obj.toString().equals(nVar.aVG)) {
            nVar.aVG = "";
        }
        nVar.trace = jSONObject.optString("trace");
        if (obj.toString().equals(nVar.trace)) {
            nVar.trace = "";
        }
        nVar.aVH = jSONObject.optInt("filterCode");
        nVar.aVI = jSONObject.optInt("sdkVersionCode");
        nVar.sdkVersion = jSONObject.optString("sdkVersion");
        if (obj.toString().equals(nVar.sdkVersion)) {
            nVar.sdkVersion = "";
        }
        nVar.aVJ = jSONObject.optString("adSdkVersion");
        if (obj.toString().equals(nVar.aVJ)) {
            nVar.aVJ = "";
        }
        nVar.sdkApiVersion = jSONObject.optString("sdkApiVersion");
        if (obj.toString().equals(nVar.sdkApiVersion)) {
            nVar.sdkApiVersion = "";
        }
        nVar.sdkType = jSONObject.optInt("sdkType");
        nVar.aVK = jSONObject.optLong("appUseDuration");
        nVar.aVL = jSONObject.optLong("appStartType");
        nVar.aRb = jSONObject.optLong("sequenceNumber");
        nVar.Oa = jSONObject.optString("appColdStart");
        if (obj.toString().equals(nVar.Oa)) {
            nVar.Oa = "";
        }
        nVar.Ob = jSONObject.optString("appStart");
        if (obj.toString().equals(nVar.Ob)) {
            nVar.Ob = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.report.n nVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = nVar.timestamp;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "timestamp", j);
        }
        String str = nVar.sessionId;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sessionId", nVar.sessionId);
        }
        long j2 = nVar.Od;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "seq", j2);
        }
        long j3 = nVar.aUE;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "listId", j3);
        }
        long j4 = nVar.actionType;
        if (j4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, VideoActivity.EXTRA_KEY_ACTION_TYPE, j4);
        }
        String str2 = nVar.Qk;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, AssistPushConsts.MSG_TYPE_PAYLOAD, nVar.Qk);
        }
        long j5 = nVar.llsid;
        if (j5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, KSUtil.REQUEST_ID, j5);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, BaseConstants.EVENT_LABEL_EXTRA, nVar.aUF);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "impAdExtra", nVar.aUG);
        long j6 = nVar.posId;
        if (j6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "posId", j6);
        }
        int i = nVar.contentType;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "contentType", i);
        }
        int i2 = nVar.realShowType;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "realShowType", i2);
        }
        long j7 = nVar.photoId;
        if (j7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "photoId", j7);
        }
        long j8 = nVar.position;
        if (j8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "position", j8);
        }
        long j9 = nVar.aUH;
        if (j9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "serverPosition", j9);
        }
        long j10 = nVar.aUI;
        if (j10 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "photoDuration", j10);
        }
        long j11 = nVar.aUJ;
        if (j11 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "effectivePlayDuration", j11);
        }
        long j12 = nVar.aoQ;
        if (j12 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playDuration", j12);
        }
        long j13 = nVar.blockDuration;
        if (j13 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "blockDuration", j13);
        }
        long j14 = nVar.aUK;
        if (j14 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "intervalDuration", j14);
        }
        long j15 = nVar.aUL;
        if (j15 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "allIntervalDuration", j15);
        }
        long j16 = nVar.aUM;
        if (j16 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "flowSdk", j16);
        }
        long j17 = nVar.aUN;
        if (j17 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "blockTimes", j17);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "contentSourceType", nVar.contentSourceType);
        int i3 = nVar.aLN;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adAggPageSource", i3);
        }
        String str3 = nVar.entryPageSource;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "entryPageSource", nVar.entryPageSource);
        }
        com.kwad.sdk.utils.ac.a(jSONObject, "urlPackage", nVar.urlPackage);
        com.kwad.sdk.utils.ac.a(jSONObject, "referURLPackage", nVar.aUO);
        long j18 = nVar.authorId;
        if (j18 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, URLPackage.KEY_AUTHOR_ID, j18);
        }
        String str4 = nVar.aUP;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "photoSize", nVar.aUP);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "appInstalled", nVar.aUQ);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "appUninstalled", nVar.aUR);
        com.kwad.sdk.utils.ac.a(jSONObject, "clientExt", nVar.aUS);
        int i4 = nVar.aUT;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playerType", i4);
        }
        int i5 = nVar.aUU;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "uiType", i5);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "isLeftSlipStatus", nVar.aUV);
        int i6 = nVar.aqm;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "refreshType", i6);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "photoResponseType", nVar.aUW);
        String str5 = nVar.aUX;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "failUrl", nVar.aUX);
        }
        String str6 = nVar.errorMsg;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, MediationConstant.KEY_ERROR_MSG, nVar.errorMsg);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "errorCode", nVar.errorCode);
        long j19 = nVar.creativeId;
        if (j19 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", j19);
        }
        String str7 = nVar.aVa;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "cacheFailedReason", nVar.aVa);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "appExt", nVar.aVb);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "appRunningInfoList", nVar.aVc);
        long j20 = nVar.downloadDuration;
        if (j20 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "downloadDuration", j20);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "pageType", nVar.pageType);
        int i7 = nVar.aVd;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "speedLimitStatus", i7);
        }
        int i8 = nVar.aVe;
        if (i8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "speedLimitThreshold", i8);
        }
        int i9 = nVar.aVf;
        if (i9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "currentRealDownloadSpeed", i9);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkPlatform", nVar.aVh);
        boolean z = nVar.aVi;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isKsUnion", z);
        }
        String str8 = nVar.aVj;
        if (str8 != null && !str8.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "trackMethodName", nVar.aVj);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "viewModeType", nVar.aVk);
        long j21 = nVar.clickTime;
        if (j21 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "clickTime", j21);
        }
        long j22 = nVar.aVm;
        if (j22 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "frameRenderTime", j22);
        }
        int i10 = nVar.aVn;
        if (i10 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playerEnterAction", i10);
        }
        String str9 = nVar.aVo;
        if (str9 != null && !str9.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "requestUrl", nVar.aVo);
        }
        long j23 = nVar.aVp;
        if (j23 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "requestTotalTime", j23);
        }
        long j24 = nVar.aVq;
        if (j24 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "requestResponseTime", j24);
        }
        long j25 = nVar.aVr;
        if (j25 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "requestParseDataTime", j25);
        }
        long j26 = nVar.aVs;
        if (j26 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "requestCallbackTime", j26);
        }
        String str10 = nVar.aVt;
        if (str10 != null && !str10.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "requestFailReason", nVar.aVt);
        }
        String str11 = nVar.aiK;
        if (str11 != null && !str11.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pageName", nVar.aiK);
        }
        long j27 = nVar.aiS;
        if (j27 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pageCreateTime", j27);
        }
        long j28 = nVar.aiT;
        if (j28 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pageResumeTime", j28);
        }
        int i11 = nVar.aVu;
        if (i11 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "trackUrlType", i11);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "trackUrlList", nVar.aVv);
        long j29 = nVar.aiR;
        if (j29 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pageLaunchTime", j29);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "appAuthorityInfoList", nVar.aVy);
        String str12 = nVar.aVz;
        if (str12 != null && !str12.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "tkVersion", nVar.aVz);
        }
        String str13 = nVar.aVA;
        if (str13 != null && !str13.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "jsVersion", nVar.aVA);
        }
        String str14 = nVar.aVB;
        if (str14 != null && !str14.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "jsFileName", nVar.aVB);
        }
        String str15 = nVar.aVC;
        if (str15 != null && !str15.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "jsErrorMsg", nVar.aVC);
        }
        String str16 = nVar.aVD;
        if (str16 != null && !str16.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "jsConfig", nVar.aVD);
        }
        int i12 = nVar.aVE;
        if (i12 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adBizType", i12);
        }
        String str17 = nVar.aVF;
        if (str17 != null && !str17.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "customKey", nVar.aVF);
        }
        String str18 = nVar.aVG;
        if (str18 != null && !str18.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "customValue", nVar.aVG);
        }
        String str19 = nVar.trace;
        if (str19 != null && !str19.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "trace", nVar.trace);
        }
        int i13 = nVar.aVH;
        if (i13 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "filterCode", i13);
        }
        int i14 = nVar.aVI;
        if (i14 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkVersionCode", i14);
        }
        String str20 = nVar.sdkVersion;
        if (str20 != null && !str20.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkVersion", nVar.sdkVersion);
        }
        String str21 = nVar.aVJ;
        if (str21 != null && !str21.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adSdkVersion", nVar.aVJ);
        }
        String str22 = nVar.sdkApiVersion;
        if (str22 != null && !str22.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkApiVersion", nVar.sdkApiVersion);
        }
        int i15 = nVar.sdkType;
        if (i15 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkType", i15);
        }
        long j30 = nVar.aVK;
        if (j30 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appUseDuration", j30);
        }
        long j31 = nVar.aVL;
        if (j31 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appStartType", j31);
        }
        long j32 = nVar.aRb;
        if (j32 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sequenceNumber", j32);
        }
        String str23 = nVar.Oa;
        if (str23 != null && !str23.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appColdStart", nVar.Oa);
        }
        String str24 = nVar.Ob;
        if (str24 != null && !str24.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appStart", nVar.Ob);
        }
        return jSONObject;
    }
}
