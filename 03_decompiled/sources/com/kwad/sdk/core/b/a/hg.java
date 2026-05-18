package com.kwad.sdk.core.b.a;

import com.kwad.components.core.webview.jshandler.bj;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class hg implements com.kwad.sdk.core.d<bj.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(bj.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(bj.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(bj.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.mO = jSONObject.optInt("itemClickType");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(bj.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.mO;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "itemClickType", i);
        }
        return jSONObject;
    }
}
