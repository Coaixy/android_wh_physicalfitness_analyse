package com.kwad.sdk.core.b.a;

import com.kwad.sdk.crash.online.monitor.block.BlockEvent;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class nf implements com.kwad.sdk.core.d<BlockEvent.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(BlockEvent.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(BlockEvent.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(BlockEvent.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bdZ = jSONObject.optLong("endTimestamp");
        aVar.repeatCount = jSONObject.optInt("repeatCount", new Integer("1").intValue());
        aVar.bea = jSONObject.optBoolean("runIdle");
        aVar.beb = jSONObject.optString("stackTraceDetail");
        if (JSONObject.NULL.toString().equals(aVar.beb)) {
            aVar.beb = "";
        }
        aVar.bec = jSONObject.optLong("startTimestamp");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(BlockEvent.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = aVar.bdZ;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "endTimestamp", j);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "repeatCount", aVar.repeatCount);
        boolean z = aVar.bea;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "runIdle", z);
        }
        String str = aVar.beb;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "stackTraceDetail", aVar.beb);
        }
        long j2 = aVar.bec;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "startTimestamp", j2);
        }
        return jSONObject;
    }
}
