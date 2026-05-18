package com.byazt.kn;

import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1208, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile ix st;

    private ix() {
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        com.byazt.nt.ix.ix(com.byazt.cm.ix.getContext(), "tt_sdk_test_tool_data_" + com.byazt.cm.st.v().sl(), 0).edit().putString("rit_conf", jSONArray.toString()).apply();
    }

    public void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.byazt.nt.ix.ix(com.byazt.cm.ix.getContext(), "tt_sdk_test_tool_data_" + com.byazt.cm.st.v().sl(), 0).edit().putString("adn_init_conf", jSONObject.toString()).apply();
    }
}
