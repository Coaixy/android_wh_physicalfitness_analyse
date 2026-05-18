package com.byazt.we;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public enum ix {
    INSTANCE;

    public Map<String, l> ix = new HashMap();

    ix() {
    }

    public l st(String str) {
        return this.ix.get(str);
    }

    public void st(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                String next = keys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
                l lVar = new l(jSONObject2);
                this.ix.put(lVar.ix(), lVar);
            } catch (JSONException unused) {
            }
        }
    }
}
