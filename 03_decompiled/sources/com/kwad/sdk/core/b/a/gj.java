package com.kwad.sdk.core.b.a;

import com.kwad.sdk.core.response.model.AdMatrixInfo;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class gj implements com.kwad.sdk.core.d<AdMatrixInfo.InnerEcAuthInfo> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(AdMatrixInfo.InnerEcAuthInfo innerEcAuthInfo, JSONObject jSONObject) {
        a2(innerEcAuthInfo, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(AdMatrixInfo.InnerEcAuthInfo innerEcAuthInfo, JSONObject jSONObject) {
        return b2(innerEcAuthInfo, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(AdMatrixInfo.InnerEcAuthInfo innerEcAuthInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        innerEcAuthInfo.closureAuthToastSwitch = jSONObject.optBoolean("closureAuthToastSwitch");
        innerEcAuthInfo.closureAuthToastText = jSONObject.optString("closureAuthToastText");
        if (JSONObject.NULL.toString().equals(innerEcAuthInfo.closureAuthToastText)) {
            innerEcAuthInfo.closureAuthToastText = "";
        }
        innerEcAuthInfo.cancelClosureAuthTime = jSONObject.optInt("cancelClosureAuthTime");
        innerEcAuthInfo.showAuthDialogSwitch = jSONObject.optBoolean("showAuthDialogSwitch", new Boolean("true").booleanValue());
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(AdMatrixInfo.InnerEcAuthInfo innerEcAuthInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = innerEcAuthInfo.closureAuthToastSwitch;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "closureAuthToastSwitch", z);
        }
        String str = innerEcAuthInfo.closureAuthToastText;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "closureAuthToastText", innerEcAuthInfo.closureAuthToastText);
        }
        int i = innerEcAuthInfo.cancelClosureAuthTime;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "cancelClosureAuthTime", i);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "showAuthDialogSwitch", innerEcAuthInfo.showAuthDialogSwitch);
        return jSONObject;
    }
}
