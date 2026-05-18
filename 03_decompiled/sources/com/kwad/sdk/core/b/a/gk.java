package com.kwad.sdk.core.b.a;

import com.kwad.components.core.innerEc.logger.InnerEcError;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class gk implements com.kwad.sdk.core.d<InnerEcError> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(InnerEcError innerEcError, JSONObject jSONObject) {
        a2(innerEcError, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(InnerEcError innerEcError, JSONObject jSONObject) {
        return b2(innerEcError, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(InnerEcError innerEcError, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        innerEcError.errorUrl = jSONObject.optString("errorUrl");
        if (JSONObject.NULL.toString().equals(innerEcError.errorUrl)) {
            innerEcError.errorUrl = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(InnerEcError innerEcError, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = innerEcError.errorUrl;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "errorUrl", innerEcError.errorUrl);
        }
        return jSONObject;
    }
}
