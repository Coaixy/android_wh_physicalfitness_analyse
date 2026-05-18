package com.byazt.nn;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1550, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public JSONObject eb;
    public String ix;
    public int k;
    public boolean l;
    public int re;
    public String st;

    public k(String str, String str2, boolean z, int i, JSONObject jSONObject, int i2) {
        this.st = str;
        this.ix = str2;
        this.l = z;
        this.k = i;
        this.eb = jSONObject;
        this.re = i2;
    }

    public int eb() {
        return this.k;
    }

    public String ix() {
        return this.st;
    }

    public boolean k() {
        return this.l;
    }

    public String l() {
        return this.ix;
    }

    public JSONObject st() {
        if (this.eb == null) {
            this.eb = new JSONObject();
        }
        return this.eb;
    }

    public void st(int i) {
        this.k = i;
    }
}
