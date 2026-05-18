package com.kwad.sdk.core.b.a;

import com.kwad.components.core.request.model.b;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bq implements com.kwad.sdk.core.d<b.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(b.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(b.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.streamType = jSONObject.optInt("streamType");
        aVar.ajJ = jSONObject.optInt("maxVolume");
        aVar.ajK = jSONObject.optInt("minVolume");
        aVar.ajL = jSONObject.optInt("currentVolume");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.streamType;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "streamType", i);
        }
        int i2 = aVar.ajJ;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "maxVolume", i2);
        }
        int i3 = aVar.ajK;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "minVolume", i3);
        }
        int i4 = aVar.ajL;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "currentVolume", i4);
        }
        return jSONObject;
    }
}
