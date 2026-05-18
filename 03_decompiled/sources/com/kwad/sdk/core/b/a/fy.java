package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class fy implements com.kwad.sdk.core.d<com.kwad.sdk.f.a.a.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.f.a.a.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.f.a.a.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.f.a.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bfy = jSONObject.optInt("apiLevel");
        aVar.bfz = jSONObject.optInt("colorModeSupport");
        aVar.bfA = jSONObject.optInt("screenHdrAvailable");
        aVar.bfB = jSONObject.optInt("hdrSupport");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.f.a.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.bfy;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "apiLevel", i);
        }
        int i2 = aVar.bfz;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "colorModeSupport", i2);
        }
        int i3 = aVar.bfA;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "screenHdrAvailable", i3);
        }
        int i4 = aVar.bfB;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "hdrSupport", i4);
        }
        return jSONObject;
    }
}
