package com.byazt.tmb;

import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 477})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class tp {
    public int ix;
    public String k;
    public String l;
    public int st;

    public static tp st(String str) {
        try {
            return st(new JSONObject(str));
        } catch (JSONException e) {
            com.byazt.hd.ax.ix("LiveSdkConfig", "parse failed:".concat(String.valueOf(e)));
            return new tp();
        }
    }

    public boolean eb() {
        return this.st == 1;
    }

    public int ix() {
        return this.ix;
    }

    public String k() {
        return this.k;
    }

    public String l() {
        return this.l;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ad_live_status", st());
            jSONObject.put("app_id", ix());
            jSONObject.put(com.alipay.sdk.app.statistic.b.ap, l());
            jSONObject.put("secure_key", k());
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject.toString();
    }

    public void ix(int i) {
        this.ix = i;
    }

    public void l(String str) {
        this.k = str;
    }

    public void ix(String str) {
        this.l = str;
    }

    public static tp st(JSONObject jSONObject) {
        tp tpVar = new tp();
        tpVar.st(jSONObject.optInt("ad_live_status"));
        tpVar.ix(jSONObject.optInt("app_id"));
        tpVar.ix(jSONObject.optString(com.alipay.sdk.app.statistic.b.ap));
        tpVar.l(jSONObject.optString("secure_key"));
        return tpVar;
    }

    public int st() {
        return this.st;
    }

    public void st(int i) {
        this.st = i;
    }
}
