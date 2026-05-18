package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class hz implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.config.net.f> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.config.net.f fVar, JSONObject jSONObject) {
        a2(fVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.config.net.f fVar, JSONObject jSONObject) {
        return b2(fVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.config.net.f fVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        fVar.TS = jSONObject.optBoolean("freeTrafficCdn");
        fVar.cdn = jSONObject.optString("cdn");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(fVar.cdn)) {
            fVar.cdn = "";
        }
        fVar.url = jSONObject.optString("url");
        if (obj.toString().equals(fVar.url)) {
            fVar.url = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.config.net.f fVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = fVar.TS;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "freeTrafficCdn", z);
        }
        String str = fVar.cdn;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "cdn", fVar.cdn);
        }
        String str2 = fVar.url;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "url", fVar.url);
        }
        return jSONObject;
    }
}
