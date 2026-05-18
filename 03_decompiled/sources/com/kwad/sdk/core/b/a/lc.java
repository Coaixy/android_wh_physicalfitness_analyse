package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class lc implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.base.c> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.base.c cVar, JSONObject jSONObject) {
        a2(cVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.base.c cVar, JSONObject jSONObject) {
        return b2(cVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.base.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.SX = jSONObject.optString("accumulatedWatchCount");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(cVar.SX)) {
            cVar.SX = "";
        }
        cVar.SY = jSONObject.optString("liteAccumulatedWatchCount");
        if (obj.toString().equals(cVar.SY)) {
            cVar.SY = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.base.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = cVar.SX;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "accumulatedWatchCount", cVar.SX);
        }
        String str2 = cVar.SY;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "liteAccumulatedWatchCount", cVar.SY);
        }
        return jSONObject;
    }
}
