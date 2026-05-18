package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class hl implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.config.net.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.config.net.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.config.net.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.config.net.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.kwad.components.core.innerEc.live.config.net.i iVar = new com.kwad.components.core.innerEc.live.config.net.i();
        bVar.TH = iVar;
        iVar.parseJson(jSONObject.optJSONObject("webSocketLiveServer"));
        com.kwad.components.core.innerEc.live.config.net.d dVar = new com.kwad.components.core.innerEc.live.config.net.d();
        bVar.TI = dVar;
        dVar.parseJson(jSONObject.optJSONObject("commonData"));
        com.kwad.components.core.innerEc.live.config.net.e eVar = new com.kwad.components.core.innerEc.live.config.net.e();
        bVar.TJ = eVar;
        eVar.parseJson(jSONObject.optJSONObject("livePlayData"));
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.config.net.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.a(jSONObject, "webSocketLiveServer", bVar.TH);
        com.kwad.sdk.utils.ac.a(jSONObject, "commonData", bVar.TI);
        com.kwad.sdk.utils.ac.a(jSONObject, "livePlayData", bVar.TJ);
        return jSONObject;
    }
}
