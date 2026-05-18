package com.jd.ad.sdk.jad_xk;

import com.jd.ad.sdk.fdt.utils.JsonUtils;
import com.jd.ad.sdk.logger.Logger;
import com.umeng.analytics.pro.f;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_jw implements Serializable {
    public Double jad_an;
    public Double jad_bo;

    public jad_jw(JSONObject jSONObject) {
        Double valueOf = Double.valueOf(-1.0d);
        this.jad_an = valueOf;
        this.jad_bo = valueOf;
        if (jSONObject == null) {
            return;
        }
        jad_an(jSONObject);
    }

    public final void jad_an(JSONObject jSONObject) {
        try {
            this.jad_an = Double.valueOf(jSONObject.optDouble("lon", -1.0d));
            this.jad_bo = Double.valueOf(jSONObject.optDouble(f.C, -1.0d));
        } catch (Exception e) {
            this.jad_an = Double.valueOf(-1.0d);
            this.jad_bo = Double.valueOf(-1.0d);
            Logger.w("parse geo from json ", e.getMessage());
        }
    }

    public String toString() {
        return jad_an().toString();
    }

    public JSONObject jad_an() {
        JSONObject jSONObject = new JSONObject();
        try {
            JsonUtils.put(jSONObject, "lon", this.jad_an);
            JsonUtils.put(jSONObject, f.C, this.jad_bo);
        } catch (Exception unused) {
            this.jad_an = Double.valueOf(-1.0d);
            this.jad_bo = Double.valueOf(-1.0d);
        }
        return jSONObject;
    }
}
