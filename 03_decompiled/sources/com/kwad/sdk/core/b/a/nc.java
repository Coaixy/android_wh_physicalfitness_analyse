package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class nc implements com.kwad.sdk.core.d<com.kwad.sdk.core.threads.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.threads.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.threads.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.threads.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.aXA = jSONObject.optString("pool_name");
        if (JSONObject.NULL.toString().equals(bVar.aXA)) {
            bVar.aXA = "";
        }
        bVar.aXB = jSONObject.optInt("core_pool_size");
        bVar.aXC = jSONObject.optInt("max_pool_size");
        bVar.aXD = jSONObject.optInt("current_pool_size");
        bVar.aXE = jSONObject.optInt("active_count");
        bVar.aXF = jSONObject.optLong("task_wait_avg_ms");
        bVar.aXG = jSONObject.optLong("task_succ_count");
        bVar.interval = jSONObject.optLong("interval_ms");
        bVar.aXH = jSONObject.optInt("queue_size");
        bVar.aXI = jSONObject.optLong("pass_timestamp");
        bVar.aXJ = jSONObject.optInt("func_ratio_count");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.threads.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = bVar.aXA;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pool_name", bVar.aXA);
        }
        int i = bVar.aXB;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "core_pool_size", i);
        }
        int i2 = bVar.aXC;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "max_pool_size", i2);
        }
        int i3 = bVar.aXD;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "current_pool_size", i3);
        }
        int i4 = bVar.aXE;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "active_count", i4);
        }
        long j = bVar.aXF;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "task_wait_avg_ms", j);
        }
        long j2 = bVar.aXG;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "task_succ_count", j2);
        }
        long j3 = bVar.interval;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "interval_ms", j3);
        }
        int i5 = bVar.aXH;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "queue_size", i5);
        }
        long j4 = bVar.aXI;
        if (j4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pass_timestamp", j4);
        }
        int i6 = bVar.aXJ;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "func_ratio_count", i6);
        }
        return jSONObject;
    }
}
