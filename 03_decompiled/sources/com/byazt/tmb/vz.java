package com.byazt.tmb;

import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1912})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class vz {
    public String dm;
    public JSONObject eb;
    public String ix;
    public String k;
    public String l;
    public String mi;
    public int re;
    public String st;

    public String dm() {
        return this.dm;
    }

    public JSONObject eb() {
        return this.eb;
    }

    public String ix() {
        return this.ix;
    }

    public String k() {
        return this.k;
    }

    public String l() {
        return this.l;
    }

    public JSONObject lg() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.st);
            jSONObject.put("md5", this.ix);
            jSONObject.put("url", this.l);
            jSONObject.put("data", this.k);
            jSONObject.put("material_type", this.re);
            jSONObject.put("custom_components", this.eb);
            jSONObject.put("express_gesture_priority", this.mi);
            jSONObject.put("rule_id", this.dm);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    public int mi() {
        return this.re;
    }

    public String re() {
        return this.mi;
    }

    public String st() {
        return this.st;
    }

    public static vz st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        vz vzVar = new vz();
        vzVar.st = jSONObject.optString("id");
        vzVar.k = jSONObject.optString("data");
        vzVar.l = jSONObject.optString("url");
        vzVar.ix = jSONObject.optString("md5");
        vzVar.mi = jSONObject.optString("express_gesture_priority");
        vzVar.re = jSONObject.optInt("material_type");
        vzVar.eb = jSONObject.optJSONObject("custom_components");
        vzVar.dm = jSONObject.optString("rule_id");
        return vzVar;
    }
}
