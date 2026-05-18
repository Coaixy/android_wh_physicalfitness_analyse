package com.byazt.cr;

import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class q extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.tmb.zw st;

    public q(com.byazt.tmb.zw zwVar) {
        this.st = zwVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.tmb.zw zwVar) {
        iyVar.st("getRestMetas", (com.byazt.se.eb<?, ?>) new q(zwVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            if (this.st != null) {
                jSONArray = new JSONArray(this.st.mn());
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("creatives", jSONArray);
            jSONObject2.put("data", jSONObject3);
            jSONObject2.put("code", 0);
            jSONObject2.put("msg", "success");
        } catch (Exception e) {
            com.byazt.hd.ax.k("GetRestMetasMethod", "getRestMetas error: " + e.getMessage());
            jSONObject2.put("code", -1);
            jSONObject2.put("msg", e.getMessage());
        }
        return jSONObject2;
    }
}
