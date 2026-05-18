package com.byazt.yg;

import com.byazt.hv.jf;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1293, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public static boolean k(int i) {
        return (st(jf.ix().ca(), i) ^ true) || (st(jf.ix().rh(), i) ^ true);
    }

    private boolean re(int i) {
        return st(k(), i);
    }

    public void eb(int i) {
        int st = st();
        if (st == 0 || ix() || l() || re(i)) {
            return;
        }
        ix(st);
    }

    public abstract void ix(int i);

    public abstract boolean ix();

    public abstract JSONObject k();

    public abstract boolean l();

    public boolean l(int i) {
        int st = st();
        if (st == 0 || ix() || l() || re(i)) {
            return false;
        }
        return st(st);
    }

    public int st() {
        JSONObject k = k();
        if (k == null) {
            return 0;
        }
        double optDouble = k.optDouble("value", 0.0d);
        int optInt = k.optInt("plan");
        return optInt == 1 ? optDouble == 0.0d ? 0 : 1 : optInt;
    }

    public abstract boolean st(int i);

    private static boolean st(JSONObject jSONObject, int i) {
        JSONArray optJSONArray;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("valid_type")) == null || optJSONArray.length() == 0) {
            return true;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            if (i == optJSONArray.optInt(i2)) {
                return false;
            }
        }
        return true;
    }

    public static double st(double d, JSONObject jSONObject) {
        double optDouble = jSONObject.optDouble("min_value", -1.0d);
        double optDouble2 = jSONObject.optDouble("max_value", 1.0d);
        return d > optDouble2 ? optDouble2 : d < optDouble ? optDouble : d;
    }
}
