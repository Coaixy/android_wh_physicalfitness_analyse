package com.byazt.hx;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 108, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String eb;
    public int ix = -1;
    public String k;
    public String l;
    public String st;

    public JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        st(jSONObject);
        return jSONObject;
    }

    public String st() {
        return ix().toString();
    }

    public void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ah_plan_type", this.st);
            jSONObject.put("error_code", String.valueOf(this.ix));
            jSONObject.put(a.hnadst, this.l);
            jSONObject.put("real_device_plan", this.k);
            jSONObject.put("device_plans", this.eb);
        } catch (Throwable unused) {
        }
    }

    public static st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        st stVar = new st();
        try {
            JSONObject jSONObject = new JSONObject(str);
            stVar.eb = jSONObject.optString("device_plans", null);
            stVar.k = jSONObject.optString("real_device_plan", null);
            stVar.l = jSONObject.optString(a.hnadst, null);
            stVar.st = jSONObject.optString("ah_plan_type", null);
            String optString = jSONObject.optString("error_code");
            if (TextUtils.isEmpty(optString)) {
                stVar.ix = -1;
            } else {
                stVar.ix = Integer.parseInt(optString);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return stVar;
    }
}
