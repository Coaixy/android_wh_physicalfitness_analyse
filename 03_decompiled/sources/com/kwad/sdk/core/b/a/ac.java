package com.kwad.sdk.core.b.a;

import com.kwad.sdk.commercial.convert.AdLinkMonitorMsg;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ac implements com.kwad.sdk.core.d<AdLinkMonitorMsg> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(AdLinkMonitorMsg adLinkMonitorMsg, JSONObject jSONObject) {
        a2(adLinkMonitorMsg, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(AdLinkMonitorMsg adLinkMonitorMsg, JSONObject jSONObject) {
        return b2(adLinkMonitorMsg, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(AdLinkMonitorMsg adLinkMonitorMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        adLinkMonitorMsg.status = jSONObject.optInt("status");
        adLinkMonitorMsg.durationTime = jSONObject.optLong("duration_time");
        adLinkMonitorMsg.renderType = jSONObject.optInt(com.hihonor.adsdk.base.g.j.e.a.S0);
        adLinkMonitorMsg.adStyle = jSONObject.optInt("ad_style");
        adLinkMonitorMsg.materialLoadType = jSONObject.optInt("material_load_type");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(AdLinkMonitorMsg adLinkMonitorMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = adLinkMonitorMsg.status;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i);
        }
        long j = adLinkMonitorMsg.durationTime;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "duration_time", j);
        }
        int i2 = adLinkMonitorMsg.renderType;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.hihonor.adsdk.base.g.j.e.a.S0, i2);
        }
        int i3 = adLinkMonitorMsg.adStyle;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_style", i3);
        }
        int i4 = adLinkMonitorMsg.materialLoadType;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "material_load_type", i4);
        }
        return jSONObject;
    }
}
