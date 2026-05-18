package com.byazt.qkd;

import com.byazt.qkd.k;
import com.byazt.tmb.zw;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix<T extends k> {
    public boolean eb = false;
    public String ix;
    public T k;
    public JSONObject l;
    public zw st;

    public ix(zw zwVar, String str, JSONObject jSONObject, T t) {
        this.st = zwVar;
        this.ix = str;
        this.l = jSONObject;
        this.k = t;
    }

    public boolean eb() {
        return this.eb;
    }

    public String ix() {
        return this.ix;
    }

    public T k() {
        return this.k;
    }

    public JSONObject l() {
        if (this.l == null) {
            this.l = new JSONObject();
        }
        return this.l;
    }

    public zw st() {
        return this.st;
    }

    public void st(boolean z) {
        this.eb = z;
    }
}
