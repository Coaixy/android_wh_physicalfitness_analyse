package com.kwad.sdk.core.b.a;

import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jh implements com.kwad.sdk.core.d<com.kwad.sdk.core.request.model.d> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.request.model.d dVar, JSONObject jSONObject) {
        a2(dVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.request.model.d dVar, JSONObject jSONObject) {
        return b2(dVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.request.model.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.aWA = jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_MAC);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(dVar.aWA)) {
            dVar.aWA = "";
        }
        dVar.aWB = jSONObject.optString("kMac");
        if (obj.toString().equals(dVar.aWB)) {
            dVar.aWB = "";
        }
        dVar.aWC = jSONObject.optInt("connectionType");
        dVar.operatorType = jSONObject.optInt("operatorType");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.request.model.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = dVar.aWA;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, SocializeProtocolConstants.PROTOCOL_KEY_MAC, dVar.aWA);
        }
        String str2 = dVar.aWB;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "kMac", dVar.aWB);
        }
        int i = dVar.aWC;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "connectionType", i);
        }
        int i2 = dVar.operatorType;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "operatorType", i2);
        }
        return jSONObject;
    }
}
