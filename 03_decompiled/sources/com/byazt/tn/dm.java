package com.byazt.tn;

import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 290, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public String ix;
    public JSONObject k;
    public JSONObject l;
    public String st;

    public static dm st() {
        return new dm();
    }

    public JSONObject eb() {
        return this.k;
    }

    public dm ix(String str) {
        this.ix = str;
        return this;
    }

    public JSONObject k() {
        return this.l;
    }

    public String l() {
        return this.ix;
    }

    public dm ix(JSONObject jSONObject) {
        this.l = jSONObject;
        return this;
    }

    public dm st(JSONObject jSONObject) {
        this.k = jSONObject;
        return this;
    }

    public String ix() {
        return this.st;
    }

    public dm st(String str) {
        this.st = str;
        return this;
    }
}
