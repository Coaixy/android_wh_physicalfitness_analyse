package com.byazt.yz;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1783, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public String ix;
    public JSONObject l;
    public final int st;

    public re(int i) {
        this.st = i;
    }

    public boolean st() {
        return this.st == 0;
    }

    public re(int i, Throwable th) {
        this.st = i;
        if (th != null) {
            this.ix = th.getMessage();
        }
    }

    public re(int i, String str) {
        this.st = i;
        this.ix = str;
    }

    public re(int i, JSONObject jSONObject) {
        this.st = i;
        this.l = jSONObject;
    }
}
