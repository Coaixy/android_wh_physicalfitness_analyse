package com.byazt.tmb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 187})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b {
    public int st;

    public b(JSONObject jSONObject) {
        this.st = 0;
        if (jSONObject == null) {
            return;
        }
        this.st = jSONObject.optInt("playable_reward_type", 0);
    }

    public static int ix(zw zwVar) {
        com.byazt.o.k ax = ez.ax(zwVar);
        String resolution = ax != null ? ax.getResolution() : null;
        if (TextUtils.isEmpty(resolution)) {
            return 0;
        }
        String[] split = resolution.split("x");
        if (split.length < 2) {
            return 0;
        }
        return Integer.parseInt(split[0]) > Integer.parseInt(split[1]) ? 1 : 0;
    }

    private static b l(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.an();
    }

    public void st(JSONObject jSONObject) {
        try {
            jSONObject.put("playable_reward_type", this.st);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static int st(zw zwVar) {
        int i;
        b l = l(zwVar);
        if (l == null || (i = l.st) < 0 || i > 1) {
            return 0;
        }
        if (!TextUtils.isEmpty(com.byazt.hv.jf.ix().a()) || q.t(zwVar)) {
            return l.st;
        }
        return 1;
    }
}
