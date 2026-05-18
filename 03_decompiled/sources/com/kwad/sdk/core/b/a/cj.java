package com.kwad.sdk.core.b.a;

import com.kwad.components.core.webview.jshandler.a.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cj implements com.kwad.sdk.core.d<a.C0742a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0742a c0742a, JSONObject jSONObject) {
        a2(c0742a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0742a c0742a, JSONObject jSONObject) {
        return b2(c0742a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0742a c0742a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0742a.ars = jSONObject.optString("android");
        if (JSONObject.NULL.toString().equals(c0742a.ars)) {
            c0742a.ars = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0742a c0742a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c0742a.ars;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "android", c0742a.ars);
        }
        return jSONObject;
    }
}
