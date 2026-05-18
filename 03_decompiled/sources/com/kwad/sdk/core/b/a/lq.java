package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class lq implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.f.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.f.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.f.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.f.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.WW = jSONObject.optString("areaCode");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.WW)) {
            bVar.WW = "";
        }
        bVar.WX = jSONObject.optLong("pendantResourceId");
        bVar.WY = jSONObject.optString("pendantCode");
        if (obj.toString().equals(bVar.WY)) {
            bVar.WY = "";
        }
        bVar.action = jSONObject.optInt("action");
        bVar.WZ = jSONObject.optString("eventData");
        if (obj.toString().equals(bVar.WZ)) {
            bVar.WZ = "";
        }
        bVar.Xb = jSONObject.optBoolean("needServerProcess");
        bVar.Xc = jSONObject.optBoolean("needBusinessHandle");
        bVar.Xd = jSONObject.optString("callbackApi");
        if (obj.toString().equals(bVar.Xd)) {
            bVar.Xd = "";
        }
        bVar.Xe = jSONObject.optBoolean("needRandomCall");
        bVar.Xf = jSONObject.optLong("randomRangeMillis");
        bVar.Xg = jSONObject.optBoolean("needSignalFallback");
        bVar.Xh = jSONObject.optString("callbackPath");
        if (obj.toString().equals(bVar.Xh)) {
            bVar.Xh = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.f.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.WW;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "areaCode", bVar.WW);
        }
        long j = bVar.WX;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pendantResourceId", j);
        }
        String str2 = bVar.WY;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pendantCode", bVar.WY);
        }
        int i = bVar.action;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "action", i);
        }
        String str3 = bVar.WZ;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "eventData", bVar.WZ);
        }
        boolean z = bVar.Xb;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "needServerProcess", z);
        }
        boolean z2 = bVar.Xc;
        if (z2) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "needBusinessHandle", z2);
        }
        String str4 = bVar.Xd;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "callbackApi", bVar.Xd);
        }
        boolean z3 = bVar.Xe;
        if (z3) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "needRandomCall", z3);
        }
        long j2 = bVar.Xf;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "randomRangeMillis", j2);
        }
        boolean z4 = bVar.Xg;
        if (z4) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "needSignalFallback", z4);
        }
        String str5 = bVar.Xh;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "callbackPath", bVar.Xh);
        }
        return jSONObject;
    }
}
