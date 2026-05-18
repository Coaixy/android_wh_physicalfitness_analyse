package com.byazt.cr;

import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 1615})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class zw extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp st;

    public zw(com.byazt.hv.mp mpVar) {
        this.st = mpVar;
    }

    public JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        com.byazt.hv.mp mpVar = this.st;
        if (mpVar != null) {
            return mpVar.sl();
        }
        try {
            jSONObject.put("code", -1);
            jSONObject.put("codeMsg", "JsObject is null");
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("ShowUgenDownloadDialog", (com.byazt.se.eb<?, ?>) new zw(mpVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        return l();
    }
}
