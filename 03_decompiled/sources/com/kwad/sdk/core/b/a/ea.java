package com.kwad.sdk.core.b.a;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.components.core.webview.a.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ea implements com.kwad.sdk.core.d<a.C0738a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0738a c0738a, JSONObject jSONObject) {
        a2(c0738a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0738a c0738a, JSONObject jSONObject) {
        return b2(c0738a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0738a c0738a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0738a.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c0738a.url)) {
            c0738a.url = "";
        }
        c0738a.packageName = jSONObject.optString(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME);
        if (obj.toString().equals(c0738a.packageName)) {
            c0738a.packageName = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0738a c0738a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c0738a.url;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "url", c0738a.url);
        }
        String str2 = c0738a.packageName;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, c0738a.packageName);
        }
        return jSONObject;
    }
}
