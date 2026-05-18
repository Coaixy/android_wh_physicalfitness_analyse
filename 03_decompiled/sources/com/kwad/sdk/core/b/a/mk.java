package com.kwad.sdk.core.b.a;

import com.kwad.sdk.wrapper.l;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class mk implements com.kwad.sdk.core.d<l.a.C0818a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(l.a.C0818a c0818a, JSONObject jSONObject) {
        a2(c0818a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(l.a.C0818a c0818a, JSONObject jSONObject) {
        return b2(c0818a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(l.a.C0818a c0818a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0818a.bsY = jSONObject.optString("s_cn");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c0818a.bsY)) {
            c0818a.bsY = "";
        }
        c0818a.bsZ = jSONObject.optString("s_mn");
        if (obj.toString().equals(c0818a.bsZ)) {
            c0818a.bsZ = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(l.a.C0818a c0818a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c0818a.bsY;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "s_cn", c0818a.bsY);
        }
        String str2 = c0818a.bsZ;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "s_mn", c0818a.bsZ);
        }
        return jSONObject;
    }
}
