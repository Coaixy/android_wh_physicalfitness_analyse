package com.byazt.cr;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 420})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class by extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.tmb.zw st;

    public by(com.byazt.tmb.zw zwVar) {
        this.st = zwVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.tmb.zw zwVar) {
        iyVar.st("sendEventCode", (com.byazt.se.eb<?, ?>) new by(zwVar));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        com.byazt.pll.ix ixVar;
        JSONObject jSONObject2 = new JSONObject();
        com.byazt.tmb.zw zwVar = this.st;
        if (zwVar != null && (ixVar = (com.byazt.pll.ix) com.byazt.hv.i.st(zwVar.db(), com.byazt.pll.ix.class)) != null) {
            HashMap hashMap = new HashMap();
            int optInt = jSONObject.optInt("event_code", -1);
            if (optInt >= 200) {
                JSONObject optJSONObject = jSONObject.optJSONObject("info");
                if (optJSONObject != null) {
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        hashMap.put(next, optJSONObject.opt(next));
                    }
                }
                ixVar.st(optInt, hashMap);
            }
        }
        return jSONObject2;
    }
}
