package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class oe implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.config.net.i> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.config.net.i iVar, JSONObject jSONObject) {
        a2(iVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.config.net.i iVar, JSONObject jSONObject) {
        return b2(iVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.config.net.i iVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        iVar.TY = jSONObject.optString("serverGroupPath");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(iVar.TY)) {
            iVar.TY = "";
        }
        iVar.TZ = jSONObject.optString("enableWss");
        if (obj.toString().equals(iVar.TZ)) {
            iVar.TZ = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.config.net.i iVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = iVar.TY;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "serverGroupPath", iVar.TY);
        }
        String str2 = iVar.TZ;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "enableWss", iVar.TZ);
        }
        return jSONObject;
    }
}
