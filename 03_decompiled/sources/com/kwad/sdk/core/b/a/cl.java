package com.kwad.sdk.core.b.a;

import com.kwad.sdk.core.adlog.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cl implements com.kwad.sdk.core.d<a.C0779a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0779a c0779a, JSONObject jSONObject) {
        a2(c0779a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0779a c0779a, JSONObject jSONObject) {
        return b2(c0779a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0779a c0779a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0779a.aKu = jSONObject.optInt("ad_retry_type");
        c0779a.templateId = jSONObject.optString("template_id");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c0779a.templateId)) {
            c0779a.templateId = "";
        }
        c0779a.aKv = jSONObject.optString("template_sub_id");
        if (obj.toString().equals(c0779a.aKv)) {
            c0779a.aKv = "";
        }
        c0779a.aKw = jSONObject.optString("default_type");
        if (obj.toString().equals(c0779a.aKw)) {
            c0779a.aKw = "";
        }
        c0779a.aKy = jSONObject.optString("template_show_type");
        if (obj.toString().equals(c0779a.aKy)) {
            c0779a.aKy = "";
        }
        c0779a.aKz = jSONObject.optInt("network_download_status", new Integer("3").intValue());
        c0779a.aKA = jSONObject.optInt("award_task_name");
        c0779a.aKB = jSONObject.optInt("jumps_liveroom_type");
        c0779a.aKC = jSONObject.optInt("universe_feature_freg");
        c0779a.aKD = jSONObject.optInt("replace_url_succ");
        c0779a.aKE = jSONObject.optBoolean("is_dp_opt");
        c0779a.aKF = jSONObject.optString("component_module");
        if (obj.toString().equals(c0779a.aKF)) {
            c0779a.aKF = "";
        }
        c0779a.aKH = jSONObject.optInt("is_carousel");
        c0779a.aKI = jSONObject.optInt("is_special_preload");
        c0779a.aKJ = jSONObject.optInt("card_type");
        c0779a.aKK = jSONObject.optInt("is_closure");
        c0779a.aKL = jSONObject.optInt("is_click_invoked");
        c0779a.aKM = jSONObject.optString("authorization_status");
        if (obj.toString().equals(c0779a.aKM)) {
            c0779a.aKM = "";
        }
        c0779a.aKN = jSONObject.optString("login_source");
        if (obj.toString().equals(c0779a.aKN)) {
            c0779a.aKN = "";
        }
        c0779a.aKO = jSONObject.optInt("is_login");
        c0779a.aKP = jSONObject.optInt("interception_time");
        c0779a.aKQ = jSONObject.optInt("interception_reason");
        c0779a.aKR = jSONObject.optInt("coupon_receive_status");
        c0779a.aKT = jSONObject.optInt("deeplink_evocation_source");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0779a c0779a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c0779a.aKu;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_retry_type", i);
        }
        String str = c0779a.templateId;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "template_id", c0779a.templateId);
        }
        String str2 = c0779a.aKv;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "template_sub_id", c0779a.aKv);
        }
        String str3 = c0779a.aKw;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "default_type", c0779a.aKw);
        }
        String str4 = c0779a.aKy;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "template_show_type", c0779a.aKy);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "network_download_status", c0779a.aKz);
        int i2 = c0779a.aKA;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "award_task_name", i2);
        }
        int i3 = c0779a.aKB;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "jumps_liveroom_type", i3);
        }
        int i4 = c0779a.aKC;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "universe_feature_freg", i4);
        }
        int i5 = c0779a.aKD;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "replace_url_succ", i5);
        }
        boolean z = c0779a.aKE;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "is_dp_opt", z);
        }
        String str5 = c0779a.aKF;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "component_module", c0779a.aKF);
        }
        int i6 = c0779a.aKH;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "is_carousel", i6);
        }
        int i7 = c0779a.aKI;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "is_special_preload", i7);
        }
        int i8 = c0779a.aKJ;
        if (i8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "card_type", i8);
        }
        int i9 = c0779a.aKK;
        if (i9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "is_closure", i9);
        }
        int i10 = c0779a.aKL;
        if (i10 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "is_click_invoked", i10);
        }
        String str6 = c0779a.aKM;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "authorization_status", c0779a.aKM);
        }
        String str7 = c0779a.aKN;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "login_source", c0779a.aKN);
        }
        int i11 = c0779a.aKO;
        if (i11 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "is_login", i11);
        }
        int i12 = c0779a.aKP;
        if (i12 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "interception_time", i12);
        }
        int i13 = c0779a.aKQ;
        if (i13 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "interception_reason", i13);
        }
        int i14 = c0779a.aKR;
        if (i14 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "coupon_receive_status", i14);
        }
        int i15 = c0779a.aKT;
        if (i15 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "deeplink_evocation_source", i15);
        }
        return jSONObject;
    }
}
