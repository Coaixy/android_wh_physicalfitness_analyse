package com.byazt.ad;

import androidx.annotation.NonNull;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public JSONObject st;

    public mi(JSONObject jSONObject) {
        this.st = jSONObject;
    }

    public int st() {
        JSONObject jSONObject = this.st;
        if (jSONObject != null) {
            return jSONObject.optInt("code", -1);
        }
        return -1;
    }

    @NonNull
    public String toString() {
        JSONObject jSONObject = this.st;
        return jSONObject != null ? jSONObject.toString() : "pitaya error is null";
    }
}
