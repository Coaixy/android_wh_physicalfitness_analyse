package com.byazt.uo;

import com.byazt.pw.BaseConstants;
import com.byazt.tmb.zw;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 253, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public String ix;
    public JSONObject k;
    public String l;
    public zw st;

    public static ix st() {
        return new ix();
    }

    public ix ix(String str) {
        this.l = str;
        return this;
    }

    public static ix st(JSONObject jSONObject) {
        String str;
        String str2;
        JSONObject jSONObject2;
        zw zwVar = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            str = jSONObject.optString("tag", null);
        } catch (Exception unused) {
            str = null;
            str2 = null;
        }
        try {
            str2 = jSONObject.optString("label", null);
            try {
                jSONObject2 = jSONObject.optJSONObject(BaseConstants.EVENT_LABEL_EXTRA);
                try {
                    zwVar = com.byazt.hv.st.st(jSONObject.optJSONObject("material_meta"));
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                jSONObject2 = null;
            }
        } catch (Exception unused4) {
            str2 = null;
            jSONObject2 = str2;
            return st().st(str).ix(str2).ix(jSONObject2).st(zwVar);
        }
        return st().st(str).ix(str2).ix(jSONObject2).st(zwVar);
    }

    public ix ix(JSONObject jSONObject) {
        this.k = jSONObject;
        return this;
    }

    public JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tag", this.ix);
            jSONObject.put("label", this.l);
            JSONObject jSONObject2 = this.k;
            if (jSONObject2 != null) {
                jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, jSONObject2);
            }
            zw zwVar = this.st;
            if (zwVar != null) {
                jSONObject.put("material_meta", zwVar.cb());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public ix st(zw zwVar) {
        this.st = zwVar;
        return this;
    }

    public ix st(String str) {
        this.ix = str;
        return this;
    }
}
