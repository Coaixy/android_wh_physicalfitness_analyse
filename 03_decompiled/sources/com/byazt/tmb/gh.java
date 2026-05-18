package com.byazt.tmb;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1839})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class gh {
    public boolean eb;
    public int ix;
    public String k;
    public String l;
    public JSONObject st;

    public gh(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.st = jSONObject;
            this.ix = jSONObject.optInt("dialog_type");
            this.l = jSONObject.optString("template_url");
            this.k = jSONObject.optString("template_md5");
        }
        com.byazt.rk.st stVar = new com.byazt.rk.st();
        stVar.ix(eb());
        stVar.l(k());
    }

    public String eb() {
        return this.k;
    }

    public JSONObject ix() {
        return this.st;
    }

    public String k() {
        return this.l;
    }

    public int l() {
        return this.ix;
    }

    public boolean re() {
        return this.eb;
    }

    public JSONObject st() {
        return this.st;
    }

    public void st(boolean z) {
        this.eb = z;
    }
}
