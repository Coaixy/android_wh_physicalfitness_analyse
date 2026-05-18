package com.byazt.tmb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1330})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sp {
    public boolean ix;
    public int k;
    public int l;
    public boolean st;

    public sp(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("window_landing");
        if (optJSONObject == null) {
            return;
        }
        this.st = optJSONObject.optBoolean("can_jump_to_landing", false);
        this.ix = optJSONObject.optBoolean("can_click_to_landing", false);
        this.l = optJSONObject.optInt("auto_to_landing_type", 0);
        this.k = optJSONObject.optInt("auto_to_landing_time", 0);
    }

    public static String eb(zw zwVar) {
        return zwVar == null ? "" : zwVar.oc();
    }

    public static boolean ix(zw zwVar) {
        sp i = s.i(zwVar);
        if (i == null) {
            return false;
        }
        return i.ix;
    }

    public static int k(zw zwVar) {
        sp i = s.i(zwVar);
        if (i == null) {
            return 0;
        }
        return i.k;
    }

    public static int l(zw zwVar) {
        sp i = s.i(zwVar);
        if (i == null) {
            return 0;
        }
        return i.l;
    }

    public void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("can_jump_to_landing", this.st);
            jSONObject2.put("can_click_to_landing", this.ix);
            jSONObject2.put("auto_to_landing_type", this.l);
            jSONObject2.put("auto_to_landing_time", this.k);
            jSONObject.put("window_landing", jSONObject2);
        } catch (JSONException e) {
            com.byazt.hd.ax.l("parse json:" + e.getMessage());
        }
    }

    public static boolean st(zw zwVar) {
        sp i = s.i(zwVar);
        if (i == null || !i.st || a.st(zwVar) == 1) {
            return false;
        }
        if (a.st(zwVar) == 2 && a.ix(zwVar) == 3) {
            return false;
        }
        if (a.st(zwVar) == 2 && a.ix(zwVar) == 7) {
            return false;
        }
        return (zwVar.lx() == 5 || zwVar.lx() == 15) && !TextUtils.isEmpty(eb(zwVar));
    }
}
