package com.byazt.qkd;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements k {
    public com.byazt.o.re st;

    public void st(com.byazt.o.re reVar) {
        this.st = reVar;
    }

    public com.byazt.o.re st() {
        return this.st;
    }

    public void st(JSONObject jSONObject) {
        try {
            com.byazt.o.re reVar = this.st;
            if (reVar == null || jSONObject == null) {
                return;
            }
            JSONObject passThroughJson = reVar.getPassThroughJson();
            jSONObject.put("pitaya_cache_size", this.st.getPitayaCacheSize());
            jSONObject.put("pitaya_code", this.st.getPitayaCode());
            jSONObject.put("pitaya_msg", this.st.getPitayaErrorMsg());
            jSONObject.put("ext_plugin_code", passThroughJson.optInt("ext_plugin_code"));
            jSONObject.put("package", passThroughJson.optJSONObject("package"));
        } catch (Exception unused) {
        }
    }
}
