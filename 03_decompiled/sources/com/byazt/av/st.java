package com.byazt.av;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2371, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final JSONObject eb = new JSONObject();
    public long ix;
    public String k;
    public String l;
    public int re;
    public String st;

    public void ix(String str) {
        this.l = str;
    }

    public void l(String str) {
        this.k = str;
    }

    public void st(String str) {
        this.st = str;
    }

    public String toString() {
        return "FingerInfo{name='" + this.st + "', duration=" + this.ix + ", data='" + this.l + "', error='" + this.k + "'}";
    }

    public JSONObject ix() {
        return this.eb;
    }

    public void l() {
        try {
            this.eb.putOpt("duration", Long.valueOf(this.ix));
            if (!"d_i0".equals(this.st) && !"d_a0".equals(this.st)) {
                this.eb.putOpt("data", this.l);
                this.eb.putOpt(MediationConstant.KEY_ERROR_MSG, this.k);
            }
            this.eb.putOpt("data", new JSONObject(this.l));
            this.eb.putOpt(MediationConstant.KEY_ERROR_MSG, this.k);
        } catch (JSONException e) {
            com.byazt.ae.st.st("__kite json error " + e.getMessage());
        }
    }

    public String st() {
        return this.st;
    }

    public void st(long j) {
        this.ix = j;
    }

    public void st(int i) {
        this.re = i;
    }
}
