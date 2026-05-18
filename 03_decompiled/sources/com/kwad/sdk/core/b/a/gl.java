package com.kwad.sdk.core.b.a;

import com.kwad.components.core.innerEc.logger.InnerEcEvent;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class gl implements com.kwad.sdk.core.d<InnerEcEvent> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(InnerEcEvent innerEcEvent, JSONObject jSONObject) {
        a2(innerEcEvent, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(InnerEcEvent innerEcEvent, JSONObject jSONObject) {
        return b2(innerEcEvent, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(InnerEcEvent innerEcEvent, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        innerEcEvent.clickCancelTime = jSONObject.optInt("click_cancel_time", new Integer("0").intValue());
        innerEcEvent.clickLiveCheckEnv = jSONObject.optBoolean("click_live_check_env", new Boolean("false").booleanValue());
        innerEcEvent.clickUserNowCancel = jSONObject.optBoolean("click_user_now_cancel", new Boolean("false").booleanValue());
        innerEcEvent.clickHasInnerecFailed = jSONObject.optBoolean("click_has_innerec_failed", new Boolean("false").booleanValue());
        innerEcEvent.authType = jSONObject.optString("auth_type");
        if (JSONObject.NULL.toString().equals(innerEcEvent.authType)) {
            innerEcEvent.authType = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(InnerEcEvent innerEcEvent, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "click_cancel_time", innerEcEvent.clickCancelTime);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "click_live_check_env", innerEcEvent.clickLiveCheckEnv);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "click_user_now_cancel", innerEcEvent.clickUserNowCancel);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "click_has_innerec_failed", innerEcEvent.clickHasInnerecFailed);
        String str = innerEcEvent.authType;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "auth_type", innerEcEvent.authType);
        }
        return jSONObject;
    }
}
