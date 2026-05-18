package com.kwad.sdk.core.b.a;

import com.yfanads.ads.chanel.ks.utils.KSUtil;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ca implements com.kwad.sdk.core.d<com.kwad.sdk.commercial.c.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.commercial.c.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.commercial.c.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.commercial.c.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.creativeId = jSONObject.optLong("creative_id");
        aVar.llsid = jSONObject.optLong(KSUtil.REQUEST_ID);
        aVar.posId = jSONObject.optLong("pos_Id");
        aVar.templateId = jSONObject.optString("template_id");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.templateId)) {
            aVar.templateId = "";
        }
        aVar.templateVersion = jSONObject.optString("template_version");
        if (obj.toString().equals(aVar.templateVersion)) {
            aVar.templateVersion = "";
        }
        aVar.tkPublishType = jSONObject.optInt("tk_publish_type");
        aVar.errorCode = jSONObject.optInt("error_code");
        aVar.errorMsg = jSONObject.optString(com.hihonor.adsdk.base.g.j.e.a.hnadst);
        if (obj.toString().equals(aVar.errorMsg)) {
            aVar.errorMsg = "";
        }
        aVar.campaignType = jSONObject.optInt("campaign_type");
        aVar.ocpcActionType = jSONObject.optInt("ocpc_action_type");
        aVar.industryFirstLevelId = jSONObject.optInt("industry_first_level_id");
        aVar.adOperationType = jSONObject.optInt("ad_operation_type");
        aVar.webUriSourceType = jSONObject.optInt("web_uri_source_type");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.commercial.c.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = aVar.creativeId;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creative_id", j);
        }
        long j2 = aVar.llsid;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, KSUtil.REQUEST_ID, j2);
        }
        long j3 = aVar.posId;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pos_Id", j3);
        }
        String str = aVar.templateId;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "template_id", aVar.templateId);
        }
        String str2 = aVar.templateVersion;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "template_version", aVar.templateVersion);
        }
        int i = aVar.tkPublishType;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "tk_publish_type", i);
        }
        int i2 = aVar.errorCode;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "error_code", i2);
        }
        String str3 = aVar.errorMsg;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.hihonor.adsdk.base.g.j.e.a.hnadst, aVar.errorMsg);
        }
        int i3 = aVar.campaignType;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "campaign_type", i3);
        }
        int i4 = aVar.ocpcActionType;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ocpc_action_type", i4);
        }
        int i5 = aVar.industryFirstLevelId;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "industry_first_level_id", i5);
        }
        int i6 = aVar.adOperationType;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_operation_type", i6);
        }
        int i7 = aVar.webUriSourceType;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "web_uri_source_type", i7);
        }
        return jSONObject;
    }
}
