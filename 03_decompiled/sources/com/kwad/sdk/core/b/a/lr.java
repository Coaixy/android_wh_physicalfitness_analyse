package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class lr implements com.kwad.sdk.core.d<com.kwad.components.core.webview.tachikoma.c.u> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.tachikoma.c.u uVar, JSONObject jSONObject) {
        a2(uVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.tachikoma.c.u uVar, JSONObject jSONObject) {
        return b2(uVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.tachikoma.c.u uVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        uVar.atS = jSONObject.optBoolean("needPromopt");
        uVar.Qi = jSONObject.optBoolean("needReport");
        uVar.showTime = jSONObject.optInt("showTime");
        uVar.aoQ = jSONObject.optLong("playDuration");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.tachikoma.c.u uVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = uVar.atS;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "needPromopt", z);
        }
        boolean z2 = uVar.Qi;
        if (z2) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "needReport", z2);
        }
        int i = uVar.showTime;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "showTime", i);
        }
        long j = uVar.aoQ;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playDuration", j);
        }
        return jSONObject;
    }
}
