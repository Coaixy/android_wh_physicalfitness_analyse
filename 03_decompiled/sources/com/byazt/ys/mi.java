package com.byazt.ys;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 999, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static JSONObject st() {
        Map<String, com.byazt.sa.k> ix = com.byazt.de.ix.st().ix();
        if (ix == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, com.byazt.sa.k> entry : ix.entrySet()) {
            if (entry.getKey() != null) {
                String[] split = entry.getKey().split("\\.");
                if (split.length >= 5) {
                    try {
                        jSONObject.put(split[4] + "Adapter", entry.getValue().st());
                    } catch (JSONException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
            }
        }
        return jSONObject;
    }
}
