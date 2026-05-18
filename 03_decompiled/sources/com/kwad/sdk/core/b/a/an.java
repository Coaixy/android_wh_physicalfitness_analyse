package com.kwad.sdk.core.b.a;

import com.kwad.components.core.webview.jshandler.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class an implements com.kwad.sdk.core.d<a.C0741a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0741a c0741a, JSONObject jSONObject) {
        a2(c0741a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0741a c0741a, JSONObject jSONObject) {
        return b2(c0741a, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.C0741a c0741a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0741a.ON = jSONObject.optString("creativeId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c0741a.ON)) {
            c0741a.ON = "";
        }
        c0741a.aoN = jSONObject.optString("targetMethod");
        if (obj.toString().equals(c0741a.aoN)) {
            c0741a.aoN = "";
        }
        c0741a.aoO = jSONObject.optString("methodParams");
        if (obj.toString().equals(c0741a.aoO)) {
            c0741a.aoO = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0741a c0741a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c0741a.ON;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", c0741a.ON);
        }
        String str2 = c0741a.aoN;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "targetMethod", c0741a.aoN);
        }
        String str3 = c0741a.aoO;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "methodParams", c0741a.aoO);
        }
        return jSONObject;
    }
}
