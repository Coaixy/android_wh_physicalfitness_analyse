package com.byazt.bsy;

import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1465, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public String eb;
    public JSONObject ix;
    public String k;
    public int l;
    public int mi;
    public String re;
    public List<Integer> st;

    public ix(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("behavior_state");
        if (optJSONArray != null) {
            this.st = new LinkedList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                try {
                    this.st.add(Integer.valueOf(optJSONArray.getInt(i)));
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("rule_excs");
        if (optJSONObject != null) {
            this.mi = optJSONObject.optInt("condition");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("perform");
            this.ix = optJSONObject2;
            if (optJSONObject2 != null) {
                this.l = optJSONObject2.optInt("condition");
                this.k = this.ix.optString("opt");
                this.eb = this.ix.optString("rule_id");
                this.re = this.ix.optString("rule_timestamp");
            }
        }
    }

    public JSONObject eb() {
        return this.ix;
    }

    public int ix() {
        return this.mi;
    }

    public String k() {
        return this.re;
    }

    public String l() {
        return this.eb;
    }

    public boolean mi() {
        return "1".equals(this.k) || "2".equals(this.k) || "3".equals(this.k) || "4".equals(this.k) || "5".equals(this.k);
    }

    public String re() {
        return this.k;
    }

    public int st() {
        return this.l;
    }

    public double ix(String str, String str2) {
        JSONObject jSONObject;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (jSONObject = this.ix) == null || (optJSONObject = jSONObject.optJSONObject("prime_rits")) == null || (optJSONObject2 = optJSONObject.optJSONObject(str2)) == null || (optJSONObject3 = optJSONObject2.optJSONObject("srr")) == null) {
            return 0.0d;
        }
        return optJSONObject3.optDouble(str, 0.0d);
    }

    public boolean st(int i) {
        List<Integer> list = this.st;
        if (list != null) {
            return list.contains(Integer.valueOf(i));
        }
        return false;
    }

    public boolean st(String str) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = this.ix.optJSONObject("prime_rits");
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject(str)) == null) {
            return false;
        }
        return (optJSONObject.optJSONObject("ssr") == null && optJSONObject.optJSONObject("srr") == null) ? false : true;
    }

    public double st(String str, String str2) {
        JSONObject jSONObject;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (jSONObject = this.ix) == null || (optJSONObject = jSONObject.optJSONObject("prime_rits")) == null || (optJSONObject2 = optJSONObject.optJSONObject(str2)) == null || (optJSONObject3 = optJSONObject2.optJSONObject("ssr")) == null) {
            return 0.0d;
        }
        return optJSONObject3.optDouble(str, 0.0d);
    }
}
