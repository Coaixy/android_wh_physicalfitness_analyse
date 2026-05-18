package com.kwad.sdk.core.b.a;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cd implements com.kwad.sdk.core.d<com.kwad.sdk.crash.online.monitor.a.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.crash.online.monitor.a.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.crash.online.monitor.a.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.crash.online.monitor.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bep = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("systemFilterList");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                aVar.bep.add((String) optJSONArray.opt(i));
            }
        }
        aVar.beq = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("sdkFilterList");
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                aVar.beq.add((String) optJSONArray2.opt(i2));
            }
        }
        aVar.ber = new ArrayList();
        JSONArray optJSONArray3 = jSONObject.optJSONArray("matrixPrinterNameList");
        if (optJSONArray3 != null) {
            for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                aVar.ber.add((String) optJSONArray3.opt(i3));
            }
        }
        aVar.bes = new ArrayList();
        JSONArray optJSONArray4 = jSONObject.optJSONArray("commonPrinterNameList");
        if (optJSONArray4 != null) {
            for (int i4 = 0; i4 < optJSONArray4.length(); i4++) {
                aVar.bes.add((String) optJSONArray4.opt(i4));
            }
        }
        aVar.bet = new ArrayList();
        JSONArray optJSONArray5 = jSONObject.optJSONArray("featureConfigList");
        if (optJSONArray5 != null) {
            for (int i5 = 0; i5 < optJSONArray5.length(); i5++) {
                com.kwad.sdk.crash.online.monitor.a.b bVar = new com.kwad.sdk.crash.online.monitor.a.b();
                bVar.parseJson(optJSONArray5.optJSONObject(i5));
                aVar.bet.add(bVar);
            }
        }
        aVar.bev = jSONObject.optInt("afterFilterSystemCheckNum", new Integer("5").intValue());
        aVar.bew = jSONObject.optInt("batchNum", new Integer("10").intValue());
        aVar.aJk = jSONObject.optDouble("ratio", new Double("0.01").doubleValue());
        aVar.bex = jSONObject.optInt("monitorSwitch");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.crash.online.monitor.a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "systemFilterList", aVar.bep);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "sdkFilterList", aVar.beq);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "matrixPrinterNameList", aVar.ber);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "commonPrinterNameList", aVar.bes);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "featureConfigList", aVar.bet);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "afterFilterSystemCheckNum", aVar.bev);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "batchNum", aVar.bew);
        com.kwad.sdk.utils.ac.putValue(jSONObject, "ratio", aVar.aJk);
        int i = aVar.bex;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "monitorSwitch", i);
        }
        return jSONObject;
    }
}
