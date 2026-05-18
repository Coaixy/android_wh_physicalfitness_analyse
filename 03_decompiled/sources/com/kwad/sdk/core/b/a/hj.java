package com.kwad.sdk.core.b.a;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kwad.components.core.webview.jsPublicBridge.a.a;
import com.tencent.connect.common.Constants;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class hj implements com.kwad.sdk.core.d<a.C0740a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0740a c0740a, JSONObject jSONObject) {
        a2(c0740a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0740a c0740a, JSONObject jSONObject) {
        return b2(c0740a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0740a c0740a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0740a.aow = jSONObject.optInt(Constants.PARAM_PLATFORM);
        c0740a.aox = jSONObject.optInt("flowSource");
        c0740a.aoy = jSONObject.optInt("clientId");
        c0740a.appVersion = jSONObject.optString("app_version");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c0740a.appVersion)) {
            c0740a.appVersion = "";
        }
        c0740a.netType = jSONObject.optInt(HiAnalyticsConstant.BI_KEY_NET_TYPE);
        c0740a.aoz = jSONObject.optString("publicKey");
        if (obj.toString().equals(c0740a.aoz)) {
            c0740a.aoz = "";
        }
        c0740a.aoA = jSONObject.optString("sdkgetNumberName");
        if (obj.toString().equals(c0740a.aoA)) {
            c0740a.aoA = "";
        }
        c0740a.aoB = jSONObject.optString("sdkoperJudgeName");
        if (obj.toString().equals(c0740a.aoB)) {
            c0740a.aoB = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0740a c0740a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c0740a.aow;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, Constants.PARAM_PLATFORM, i);
        }
        int i2 = c0740a.aox;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "flowSource", i2);
        }
        int i3 = c0740a.aoy;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "clientId", i3);
        }
        String str = c0740a.appVersion;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "app_version", c0740a.appVersion);
        }
        int i4 = c0740a.netType;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, HiAnalyticsConstant.BI_KEY_NET_TYPE, i4);
        }
        String str2 = c0740a.aoz;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "publicKey", c0740a.aoz);
        }
        String str3 = c0740a.aoA;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkgetNumberName", c0740a.aoA);
        }
        String str4 = c0740a.aoB;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkoperJudgeName", c0740a.aoB);
        }
        return jSONObject;
    }
}
