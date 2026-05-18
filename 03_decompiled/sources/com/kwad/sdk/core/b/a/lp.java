package com.kwad.sdk.core.b.a;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class lp implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.f.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.f.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.f.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.f.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.WU = jSONObject.optString("sellerId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.WU)) {
            aVar.WU = "";
        }
        aVar.liveStreamId = jSONObject.optString("liveStreamId");
        if (obj.toString().equals(aVar.liveStreamId)) {
            aVar.liveStreamId = "";
        }
        aVar.WV = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("pendantInfoList");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                com.kwad.components.core.innerEc.live.f.b bVar = new com.kwad.components.core.innerEc.live.f.b();
                bVar.parseJson(optJSONArray.optJSONObject(i));
                aVar.WV.add(bVar);
            }
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.f.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.WU;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "sellerId", aVar.WU);
        }
        String str2 = aVar.liveStreamId;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "liveStreamId", aVar.liveStreamId);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "pendantInfoList", aVar.WV);
        return jSONObject;
    }
}
