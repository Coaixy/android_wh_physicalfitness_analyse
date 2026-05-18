package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ht implements com.kwad.sdk.core.d<com.kwad.components.core.innerEc.live.config.net.d> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.innerEc.live.config.net.d dVar, JSONObject jSONObject) {
        a2(dVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.innerEc.live.config.net.d dVar, JSONObject jSONObject) {
        return b2(dVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.innerEc.live.config.net.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.TM = jSONObject.optString("serverExpTag");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(dVar.TM)) {
            dVar.TM = "";
        }
        dVar.streamType = jSONObject.optInt("streamType");
        dVar.liveStreamId = jSONObject.optString("liveStreamId");
        if (obj.toString().equals(dVar.liveStreamId)) {
            dVar.liveStreamId = "";
        }
        dVar.TN = jSONObject.optBoolean("multiTabLive");
        dVar.TO = jSONObject.optString("attach");
        if (obj.toString().equals(dVar.TO)) {
            dVar.TO = "";
        }
        dVar.TP = jSONObject.optString("locale");
        if (obj.toString().equals(dVar.TP)) {
            dVar.TP = "";
        }
        dVar.TQ = jSONObject.optBoolean("isAnonymousLive");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.innerEc.live.config.net.d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = dVar.TM;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "serverExpTag", dVar.TM);
        }
        int i = dVar.streamType;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "streamType", i);
        }
        String str2 = dVar.liveStreamId;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "liveStreamId", dVar.liveStreamId);
        }
        boolean z = dVar.TN;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "multiTabLive", z);
        }
        String str3 = dVar.TO;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "attach", dVar.TO);
        }
        String str4 = dVar.TP;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "locale", dVar.TP);
        }
        boolean z2 = dVar.TQ;
        if (z2) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isAnonymousLive", z2);
        }
        return jSONObject;
    }
}
