package com.byazt.tmb;

import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1199})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class px {
    public int eb;
    public int ix;
    public int k;
    public long l;
    public int st;

    public static px st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        px pxVar = new px();
        pxVar.st = jSONObject.optInt("auth_type");
        pxVar.ix = jSONObject.optInt("auth_time");
        pxVar.l = jSONObject.optLong("auth_out_time");
        pxVar.k = jSONObject.optInt("video_open_deeplink");
        pxVar.eb = jSONObject.optInt("reject_in");
        return pxVar;
    }

    public long eb() {
        return this.l;
    }

    public int ix() {
        return this.st;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.ix;
    }

    public int re() {
        return this.eb;
    }

    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auth_type", this.st);
            jSONObject.put("auth_time", this.ix);
            jSONObject.put("auth_out_time", this.l);
            jSONObject.put("video_open_deeplink", this.k);
            jSONObject.put("reject_in", this.eb);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }
}
