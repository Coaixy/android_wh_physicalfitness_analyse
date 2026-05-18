package com.byazt.cr;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dw extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp ix;
    public com.byazt.tmb.zw l;
    public String st;

    public dw(String str, com.byazt.hv.mp mpVar, com.byazt.tmb.zw zwVar) {
        this.st = str;
        this.ix = mpVar;
        this.l = zwVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar, com.byazt.tmb.zw zwVar) {
        iyVar.st("openNewAdPage", (com.byazt.se.eb<?, ?>) new dw("openNewAdPage", mpVar, zwVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        String str = this.st;
        str.hashCode();
        if (str.equals("openNewAdPage")) {
            if (this.ix != null) {
                int optInt = jSONObject.optInt("second_page_type", 0);
                this.ix.eb(optInt);
                jSONObject2.put("code", 0);
                com.byazt.dnq.k.st(this.l, true, optInt);
            } else {
                jSONObject2.put("code", 1);
                jSONObject2.put("msg", "jsObject is null");
                com.byazt.dnq.k.st(this.l, false, 0);
            }
        }
        return jSONObject2;
    }
}
