package com.kwad.sdk.core.b.a;

import com.kwad.sdk.m.a.b;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bh implements com.kwad.sdk.core.d<com.kwad.sdk.m.a.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.m.a.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.m.a.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.m.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.bmh = jSONObject.optString("nodeClassName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.bmh)) {
            bVar.bmh = "";
        }
        bVar.bmi = jSONObject.optString("childFieldName");
        if (obj.toString().equals(bVar.bmi)) {
            bVar.bmi = "";
        }
        bVar.bmj = jSONObject.optBoolean("childFieldIsStatic");
        bVar.bmk = jSONObject.optString("reportKey");
        if (obj.toString().equals(bVar.bmk)) {
            bVar.bmk = "";
        }
        b.C0808b c0808b = new b.C0808b();
        bVar.bml = c0808b;
        c0808b.parseJson(jSONObject.optJSONObject("childMethod"));
        com.kwad.sdk.m.a.b bVar2 = new com.kwad.sdk.m.a.b();
        bVar.bmm = bVar2;
        bVar2.parseJson(jSONObject.optJSONObject("deepNode"));
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.m.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.bmh;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "nodeClassName", bVar.bmh);
        }
        String str2 = bVar.bmi;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "childFieldName", bVar.bmi);
        }
        boolean z = bVar.bmj;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "childFieldIsStatic", z);
        }
        String str3 = bVar.bmk;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "reportKey", bVar.bmk);
        }
        com.kwad.sdk.utils.ac.a(jSONObject, "childMethod", bVar.bml);
        com.kwad.sdk.utils.ac.a(jSONObject, "deepNode", bVar.bmm);
        return jSONObject;
    }
}
