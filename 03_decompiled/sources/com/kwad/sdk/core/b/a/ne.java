package com.kwad.sdk.core.b.a;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.kwad.components.ad.h.a.a.b;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ne implements com.kwad.sdk.core.d<b.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(b.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(b.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.qQ = jSONObject.optInt("timerName");
        aVar.qR = jSONObject.optInt(CrashHianalyticsData.TIME);
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.qQ;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "timerName", i);
        }
        int i2 = aVar.qR;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, CrashHianalyticsData.TIME, i2);
        }
        return jSONObject;
    }
}
