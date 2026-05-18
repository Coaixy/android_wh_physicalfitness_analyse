package com.kwad.sdk.core.b.a;

import com.kwad.components.core.innerEc.live.a.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class iq implements com.kwad.sdk.core.d<a.C0712a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0712a c0712a, JSONObject jSONObject) {
        a2(c0712a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0712a c0712a, JSONObject jSONObject) {
        return b2(c0712a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0712a c0712a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0712a.Td = jSONObject.optString("mCookieJson");
        if (JSONObject.NULL.toString().equals(c0712a.Td)) {
            c0712a.Td = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0712a c0712a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c0712a.Td;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "mCookieJson", c0712a.Td);
        }
        return jSONObject;
    }
}
