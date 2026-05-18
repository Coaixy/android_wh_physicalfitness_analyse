package com.byazt.tmb;

import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 209})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ut {
    public int ix;
    public boolean st;

    public ut(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("landing_page_conf");
        if (optJSONObject != null) {
            this.st = optJSONObject.optInt("swipe_back_type", 0) == 1;
            this.ix = optJSONObject.optInt("filter_track", 0);
        }
    }

    public static boolean ix(zw zwVar) {
        ut l = l(zwVar);
        return l != null && l.ix == 1;
    }

    private static ut l(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.bv();
    }

    public void st(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("swipe_back_type", this.st ? 1 : 0);
            jSONObject2.put("filter_track", this.ix);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        try {
            jSONObject.put("landing_page_conf", jSONObject2);
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
    }

    public static boolean st(zw zwVar) {
        ut l = l(zwVar);
        if (l == null) {
            return false;
        }
        return l.st;
    }
}
