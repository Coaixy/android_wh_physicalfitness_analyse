package com.byazt.kl;

import com.byazt.hd.ax;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1300, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix {
    public String ix;
    public JSONObject k;
    public boolean st;
    public long l = 0;
    public boolean eb = k.ix;

    public static ix st(JSONObject jSONObject) {
        ix ixVar = new ix();
        if (jSONObject != null) {
            ixVar.st(jSONObject.optString("ec_mall_back_url"));
            ixVar.st = jSONObject.optBoolean("sub_process", false);
            ixVar.l = jSONObject.optLong("init_delay", k.st);
            ixVar.k = jSONObject.optJSONObject("live_tob_init_extra");
            ixVar.st(jSONObject.optString("ec_mall_back_url"));
            ixVar.eb = jSONObject.optBoolean("init_after_click", k.ix);
        }
        return ixVar;
    }

    public boolean eb() {
        return this.eb;
    }

    public long ix() {
        return this.l;
    }

    public String k() {
        return this.ix;
    }

    public JSONObject l() {
        return this.k;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ec_mall_back_url", this.ix);
            jSONObject.put("sub_process", this.st);
            jSONObject.put("init_delay", this.l);
            jSONObject.put("live_tob_init_extra", this.k);
            jSONObject.put("init_after_click", this.eb);
        } catch (Exception e) {
            ax.ix("AppLiveConfig", e);
        }
        return jSONObject.toString();
    }

    public boolean st() {
        return this.st;
    }

    public void st(String str) {
        this.ix = str;
    }
}
