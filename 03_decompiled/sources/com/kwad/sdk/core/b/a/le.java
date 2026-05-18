package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class le implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.base.e> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.base.e eVar, JSONObject jSONObject) {
        a2(eVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.base.e eVar, JSONObject jSONObject) {
        return b2(eVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.base.e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        eVar.Tb = jSONObject.optBoolean("showYellowCart");
        eVar.Tc = jSONObject.optInt("onSaleCount");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.base.e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = eVar.Tb;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "showYellowCart", z);
        }
        int i = eVar.Tc;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "onSaleCount", i);
        }
        return jSONObject;
    }
}
