package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ny implements com.kwad.sdk.core.d<com.kwad.components.core.webview.tachikoma.c.z> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.tachikoma.c.z zVar, JSONObject jSONObject) {
        a2(zVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.tachikoma.c.z zVar, JSONObject jSONObject) {
        return b2(zVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.tachikoma.c.z zVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        zVar.qT = jSONObject.optInt("currentTime");
        zVar.atW = jSONObject.optBoolean(com.alipay.sdk.util.e.f2397a);
        zVar.aiB = jSONObject.optBoolean("finished");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.tachikoma.c.z zVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = zVar.qT;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "currentTime", i);
        }
        boolean z = zVar.atW;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.alipay.sdk.util.e.f2397a, z);
        }
        boolean z2 = zVar.aiB;
        if (z2) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "finished", z2);
        }
        return jSONObject;
    }
}
