package com.byazt.np;

import com.byazt.hd.ax;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1457, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public int eb;
    public double ix;
    public String k;
    public int l;
    public JSONObject mi;
    public String re;
    public double st;

    private k(double d, double d2, int i, String str, int i2, String str2, JSONObject jSONObject) {
        this.st = d;
        this.ix = d2;
        this.l = i;
        this.k = str;
        this.eb = i2;
        this.re = str2;
        this.mi = jSONObject;
    }

    public static void st(JSONObject jSONObject, Map<String, k> map) {
        JSONArray optJSONArray;
        String optString;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("prime_rits")) == null) {
            return;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            try {
                optString = optJSONArray.optString(i);
            } catch (Exception e) {
                e = e;
            }
            try {
                map.put(optString, new k(jSONObject.optDouble("upper", 0.0d), jSONObject.optDouble("lower", 0.0d), jSONObject.optInt("type"), optString, jSONObject.optInt("js_mode"), jSONObject.optString("rule_id"), jSONObject.optJSONObject("refresh_time")));
            } catch (Exception e2) {
                e = e2;
                ax.st(e);
            }
        }
    }

    public boolean eb() {
        return this.st <= 0.0d && this.ix <= 0.0d;
    }

    public int getType() {
        return this.l;
    }

    public double ix() {
        return this.ix;
    }

    public String k() {
        return this.re;
    }

    public int l() {
        return this.eb;
    }

    public double st() {
        return this.st;
    }

    public int st(String str) {
        JSONObject jSONObject = this.mi;
        if (jSONObject != null) {
            return jSONObject.optInt(str);
        }
        return 0;
    }
}
