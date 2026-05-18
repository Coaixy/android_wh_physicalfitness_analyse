package com.kwad.sdk.core.b.a;

import com.kwad.sdk.m.a.b;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class mw implements com.kwad.sdk.core.d<b.C0808b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(b.C0808b c0808b, JSONObject jSONObject) {
        a2(c0808b, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(b.C0808b c0808b, JSONObject jSONObject) {
        return b2(c0808b, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(b.C0808b c0808b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0808b.name = jSONObject.optString("name");
        if (JSONObject.NULL.toString().equals(c0808b.name)) {
            c0808b.name = "";
        }
        c0808b.bmu = jSONObject.optBoolean("isStatic");
        c0808b.bmv = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("paramList");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                b.a aVar = new b.a();
                aVar.parseJson(optJSONArray.optJSONObject(i));
                c0808b.bmv.add(aVar);
            }
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(b.C0808b c0808b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c0808b.name;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "name", c0808b.name);
        }
        boolean z = c0808b.bmu;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isStatic", z);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "paramList", c0808b.bmv);
        return jSONObject;
    }
}
