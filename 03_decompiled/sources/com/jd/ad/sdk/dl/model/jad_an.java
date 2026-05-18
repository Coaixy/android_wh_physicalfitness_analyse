package com.jd.ad.sdk.dl.model;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an implements Serializable {
    public int jad_an;
    public int jad_bo;
    public int jad_cp;
    public int jad_dq;
    public int jad_er;

    public jad_an(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.jad_an = jSONObject.optInt("visible_area");
        this.jad_bo = jSONObject.optInt("width");
        this.jad_cp = jSONObject.optInt("height");
        this.jad_dq = jSONObject.optInt("visible_width");
        this.jad_er = jSONObject.optInt("visible_height");
    }

    public JSONObject jad_an() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visible_area", this.jad_an);
            jSONObject.put("width", this.jad_bo);
            jSONObject.put("height", this.jad_cp);
            jSONObject.put("visible_width", this.jad_dq);
            jSONObject.put("visible_height", this.jad_er);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
