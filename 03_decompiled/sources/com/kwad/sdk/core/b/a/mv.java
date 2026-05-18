package com.kwad.sdk.core.b.a;

import com.kwad.sdk.core.h.a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class mv implements com.kwad.sdk.core.d<a.C0791a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0791a c0791a, JSONObject jSONObject) {
        a2(c0791a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0791a c0791a, JSONObject jSONObject) {
        return b2(c0791a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0791a c0791a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0791a.aXZ = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sdk_version");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                c0791a.aXZ.add((String) optJSONArray.opt(i));
            }
        }
        c0791a.aYa = jSONObject.optInt("os_version");
        c0791a.aYb = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("abi");
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                c0791a.aYb.add((String) optJSONArray2.opt(i2));
            }
        }
        c0791a.aYc = new ArrayList();
        JSONArray optJSONArray3 = jSONObject.optJSONArray("brand");
        if (optJSONArray3 != null) {
            for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                c0791a.aYc.add((String) optJSONArray3.opt(i3));
            }
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0791a c0791a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "sdk_version", c0791a.aXZ);
        int i = c0791a.aYa;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "os_version", i);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "abi", c0791a.aYb);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "brand", c0791a.aYc);
        return jSONObject;
    }
}
