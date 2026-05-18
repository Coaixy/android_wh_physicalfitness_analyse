package com.byazt.np;

import android.text.TextUtils;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1457, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public String eb;
    public String ix;
    public int k;
    public String l;
    public double mi;
    public double re;
    public String st;

    public l(String str, String str2, String str3, int i, String str4, double d, double d2) {
        this.st = str;
        this.ix = str2;
        this.l = str3;
        this.k = i;
        this.eb = str4;
        this.re = d;
        this.mi = d2;
    }

    public double eb() {
        return this.re;
    }

    public String ix() {
        return this.l;
    }

    public String k() {
        return this.eb;
    }

    public int l() {
        return this.k;
    }

    public double re() {
        return this.mi;
    }

    public String st() {
        return this.ix;
    }

    public static l st(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return null;
        }
        return new l(str, jSONObject.optString("label_name"), jSONObject.optString("timestamp"), jSONObject.optInt("label_id"), jSONObject.optString("label_version"), jSONObject.optDouble("upper_bound"), jSONObject.optDouble("lower_bound"));
    }
}
