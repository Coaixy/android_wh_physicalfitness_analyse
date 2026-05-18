package com.kwad.sdk.core.b.a;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class hy implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.config.net.e> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.config.net.e eVar, JSONObject jSONObject) {
        a2(eVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.config.net.e eVar, JSONObject jSONObject) {
        return b2(eVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.config.net.e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        eVar.TR = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("playUrls");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                com.kwad.components.core.innerEc.live.config.net.f fVar = new com.kwad.components.core.innerEc.live.config.net.f();
                fVar.parseJson(optJSONArray.optJSONObject(i));
                eVar.TR.add(fVar);
            }
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.config.net.e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "playUrls", eVar.TR);
        return jSONObject;
    }
}
