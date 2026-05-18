package com.kwad.sdk.core.b.a;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bf implements com.kwad.sdk.core.d<com.kwad.sdk.m.a.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.m.a.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.m.a.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.m.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bmb = jSONObject.optInt("aggregationType");
        aVar.bmc = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sdkCheckList");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                aVar.bmc.add((String) optJSONArray.opt(i));
            }
        }
        com.kwad.sdk.m.a.b bVar = new com.kwad.sdk.m.a.b();
        aVar.bmd = bVar;
        bVar.parseJson(jSONObject.optJSONObject("anchorNode"));
        aVar.bme = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("stackCheckList");
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                aVar.bme.add((String) optJSONArray2.opt(i2));
            }
        }
        aVar.bmf = new ArrayList();
        JSONArray optJSONArray3 = jSONObject.optJSONArray("callStackList");
        if (optJSONArray3 != null) {
            for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                aVar.bmf.add((String) optJSONArray3.opt(i3));
            }
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.m.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.bmb;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "aggregationType", i);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkCheckList", aVar.bmc);
        com.kwad.sdk.utils.ac.a(jSONObject, "anchorNode", aVar.bmd);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "stackCheckList", aVar.bme);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "callStackList", aVar.bmf);
        return jSONObject;
    }
}
