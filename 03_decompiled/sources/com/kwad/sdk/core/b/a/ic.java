package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ic implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.config.net.g> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.config.net.g gVar, JSONObject jSONObject) {
        a2(gVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.config.net.g gVar, JSONObject jSONObject) {
        return b2(gVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.config.net.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.kwad.components.core.innerEc.live.config.net.b bVar = new com.kwad.components.core.innerEc.live.config.net.b();
        gVar.TT = bVar;
        bVar.parseJson(jSONObject.optJSONObject("startPlayInfoFromLive"));
        com.kwad.components.core.innerEc.live.config.net.a aVar = new com.kwad.components.core.innerEc.live.config.net.a();
        gVar.TU = aVar;
        aVar.parseJson(jSONObject.optJSONObject("startPlayInfoFromLiveExt"));
        gVar.TV = jSONObject.optInt("liveErrorCode");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.config.net.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.a(jSONObject, "startPlayInfoFromLive", gVar.TT);
        com.kwad.sdk.utils.ac.a(jSONObject, "startPlayInfoFromLiveExt", gVar.TU);
        int i = gVar.TV;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "liveErrorCode", i);
        }
        return jSONObject;
    }
}
