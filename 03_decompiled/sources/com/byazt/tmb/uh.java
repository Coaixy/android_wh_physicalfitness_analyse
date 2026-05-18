package com.byazt.tmb;

import com.cdo.oaps.ad.OapsKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 220})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class uh {
    public int dm;
    public String eb;
    public boolean ix;
    public String k;
    public boolean l;
    public ix lg;
    public st m;
    public JSONArray mi;
    public String re;
    public String st;

    public static uh st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        uh uhVar = new uh();
        uhVar.st = jSONObject.optString("promotion_id");
        uhVar.ix = jSONObject.optBoolean("is_silent_auth", false);
        uhVar.l = jSONObject.optBoolean("enable_playable_auth", false);
        uhVar.k = jSONObject.optString("aweme_agreements");
        uhVar.eb = jSONObject.optString("aweme_privacy");
        uhVar.re = jSONObject.optString("live_csj_libra_param");
        uhVar.mi = jSONObject.optJSONArray("tasks");
        uhVar.dm = jSONObject.optInt("live_playable");
        uhVar.m = st.st(jSONObject.optJSONObject("product"));
        uhVar.lg = ix.st(jSONObject.optJSONObject("coupon"));
        return uhVar;
    }

    public JSONArray dm() {
        return this.mi;
    }

    public String eb() {
        return this.k;
    }

    public String ix() {
        return this.st;
    }

    public boolean k() {
        return this.l;
    }

    public boolean l() {
        return this.ix;
    }

    public boolean lg() {
        return this.dm == 2 && this.l;
    }

    public ix m() {
        return this.lg;
    }

    public String mi() {
        return this.re;
    }

    public String re() {
        return this.eb;
    }

    public st v() {
        return this.m;
    }

    @com.byazt.od.st(st = {0, 1, 167, 2396})
    public static class ix {
        public int ix;
        public int st;

        public static ix st(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            ix ixVar = new ix();
            ixVar.st = jSONObject.optInt("amount");
            ixVar.ix = jSONObject.optInt("threshold");
            return ixVar;
        }

        public int ix() {
            return this.ix;
        }

        public JSONObject l() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("amount", this.st);
                jSONObject.put("threshold", this.ix);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public int st() {
            return this.st;
        }
    }

    @com.byazt.od.st(st = {0, 1, 167, 2431})
    public static class st {
        public String ix;
        public double k;
        public double l;
        public String st;

        public static st st(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            st stVar = new st();
            stVar.st = jSONObject.optString("title");
            stVar.ix = jSONObject.optString("image");
            stVar.k = jSONObject.optDouble(OapsKey.KEY_PRICE);
            stVar.l = jSONObject.optDouble("origin_price");
            return stVar;
        }

        public JSONObject eb() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("title", this.st);
                jSONObject.put("image", this.ix);
                jSONObject.put(OapsKey.KEY_PRICE, this.k);
                jSONObject.put("origin_price", this.l);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public String ix() {
            return this.ix;
        }

        public double k() {
            return this.k;
        }

        public double l() {
            return this.l;
        }

        public String st() {
            return this.st;
        }
    }

    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("promotion_id", this.st);
            jSONObject.put("is_silent_auth", this.ix);
            jSONObject.put("enable_playable_auth", this.l);
            jSONObject.put("aweme_agreements", this.k);
            jSONObject.put("aweme_privacy", this.eb);
            jSONObject.put("live_csj_libra_param", this.re);
            jSONObject.put("tasks", this.mi);
            jSONObject.put("live_playable", this.dm);
            st stVar = this.m;
            if (stVar != null) {
                jSONObject.put("product", stVar.eb());
            }
            ix ixVar = this.lg;
            if (ixVar != null) {
                jSONObject.put("coupon", ixVar.l());
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }
}
