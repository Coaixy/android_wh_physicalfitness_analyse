package com.byazt.ao;

import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1721, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements ix {
    public ix st;

    @Override // com.byazt.ao.ix
    public void st(JSONObject jSONObject) throws JSONException {
        ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(jSONObject);
        }
        jSONObject.put("event_ts", System.currentTimeMillis());
    }
}
