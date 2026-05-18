package com.kwad.sdk.core.b.a;

import com.kwad.sdk.monitor.b;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class lg implements com.kwad.sdk.core.d<b.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(b.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(b.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bih = jSONObject.optInt("ds");
        aVar.sdkVersion = jSONObject.optString(com.alipay.sdk.sys.a.h);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.sdkVersion)) {
            aVar.sdkVersion = "";
        }
        aVar.bcN = jSONObject.optString("spv");
        if (obj.toString().equals(aVar.bcN)) {
            aVar.bcN = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.bih;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ds", i);
        }
        String str = aVar.sdkVersion;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.alipay.sdk.sys.a.h, aVar.sdkVersion);
        }
        String str2 = aVar.bcN;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "spv", aVar.bcN);
        }
        return jSONObject;
    }
}
