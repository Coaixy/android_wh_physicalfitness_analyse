package com.kwad.sdk.core.b.a;

import com.byazt.pw.BaseConstants;
import com.kwad.components.core.webview.jshandler.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jd implements com.kwad.sdk.core.d<a.c> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.c cVar, JSONObject jSONObject) {
        a2(cVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.c cVar, JSONObject jSONObject) {
        return b2(cVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.errorCode = jSONObject.optInt("errorCode");
        cVar.aoP = jSONObject.optInt(BaseConstants.EVENT_LABEL_EXTRA);
        cVar.aoQ = jSONObject.optLong("playDuration");
        cVar.aoR = jSONObject.optBoolean("clickRewardDialog");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = cVar.errorCode;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "errorCode", i);
        }
        int i2 = cVar.aoP;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, BaseConstants.EVENT_LABEL_EXTRA, i2);
        }
        long j = cVar.aoQ;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playDuration", j);
        }
        boolean z = cVar.aoR;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "clickRewardDialog", z);
        }
        return jSONObject;
    }
}
