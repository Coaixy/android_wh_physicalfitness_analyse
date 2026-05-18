package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class kn implements com.kwad.sdk.core.d<com.kwad.components.core.pfmonitor.model.f> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.pfmonitor.model.f fVar, JSONObject jSONObject) {
        a2(fVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.pfmonitor.model.f fVar, JSONObject jSONObject) {
        return b2(fVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.pfmonitor.model.f fVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        fVar.ahI = jSONObject.optString("pathName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(fVar.ahI)) {
            fVar.ahI = "";
        }
        fVar.fileName = jSONObject.optString("fileName");
        if (obj.toString().equals(fVar.fileName)) {
            fVar.fileName = "";
        }
        fVar.ahV = jSONObject.optString("absPath");
        if (obj.toString().equals(fVar.ahV)) {
            fVar.ahV = "";
        }
        fVar.ahW = jSONObject.optLong("diskSize");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.pfmonitor.model.f fVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = fVar.ahI;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pathName", fVar.ahI);
        }
        String str2 = fVar.fileName;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "fileName", fVar.fileName);
        }
        String str3 = fVar.ahV;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "absPath", fVar.ahV);
        }
        long j = fVar.ahW;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "diskSize", j);
        }
        return jSONObject;
    }
}
