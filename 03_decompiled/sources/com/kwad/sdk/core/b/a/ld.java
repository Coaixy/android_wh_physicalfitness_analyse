package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ld implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.base.d> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.base.d dVar, JSONObject jSONObject) {
        a2(dVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.base.d dVar, JSONObject jSONObject) {
        return b2(dVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.base.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.SZ = jSONObject.optString("displayLikeCount");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(dVar.SZ)) {
            dVar.SZ = "";
        }
        dVar.Ta = jSONObject.optString("displayWatchingCount");
        if (obj.toString().equals(dVar.Ta)) {
            dVar.Ta = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.base.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = dVar.SZ;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "displayLikeCount", dVar.SZ);
        }
        String str2 = dVar.Ta;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "displayWatchingCount", dVar.Ta);
        }
        return jSONObject;
    }
}
