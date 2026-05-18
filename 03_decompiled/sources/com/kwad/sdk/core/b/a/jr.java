package com.kwad.sdk.core.b.a;

import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jr implements com.kwad.sdk.core.d<com.kwad.components.core.webview.tachikoma.c.p> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.tachikoma.c.p pVar, JSONObject jSONObject) {
        a2(pVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.tachikoma.c.p pVar, JSONObject jSONObject) {
        return b2(pVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.tachikoma.c.p pVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        pVar.scene = jSONObject.optInt(a.InterfaceC0463a.hnadsd);
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.tachikoma.c.p pVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = pVar.scene;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, a.InterfaceC0463a.hnadsd, i);
        }
        return jSONObject;
    }
}
