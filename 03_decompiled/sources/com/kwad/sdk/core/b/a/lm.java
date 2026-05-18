package com.kwad.sdk.core.b.a;

import com.kwad.components.ad.reward.k.t;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class lm implements com.kwad.sdk.core.d<t.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(t.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(t.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(t.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.BJ = jSONObject.optBoolean("needCloseNeo");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(t.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = aVar.BJ;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "needCloseNeo", z);
        }
        return jSONObject;
    }
}
