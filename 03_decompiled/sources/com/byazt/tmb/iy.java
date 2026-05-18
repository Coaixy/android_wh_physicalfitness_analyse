package com.byazt.tmb;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy {
    public static volatile String st;
    public String dm;
    public JSONObject eb;
    public String ix;
    public int k;
    public String l;
    public boolean lg;
    public String mi;
    public int re;

    public iy() {
        this.mi = "";
        this.dm = "";
    }

    private String k(String str) {
        if (this.eb != null && !TextUtils.isEmpty(str) && this.ix != null) {
            String optString = this.eb.optString(str);
            if (!TextUtils.isEmpty(optString)) {
                return this.ix + (this.ix.contains("?") ? "&" : "?") + optString;
            }
        }
        return this.ix;
    }

    public static void st(String str) {
        st = str;
    }

    public int eb() {
        return this.k;
    }

    public String ix() {
        return k(st);
    }

    public int l() {
        return this.re;
    }

    public String mi() {
        return this.dm;
    }

    public String re() {
        return this.mi;
    }

    public void ix(String str) {
        this.ix = str;
    }

    public void l(String str) {
        this.l = str;
    }

    public void st(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("deeplink_url", ix());
            jSONObject2.put("fallback_url", k());
            jSONObject2.put("fallback_type", eb());
            jSONObject2.put("addon_params", this.eb);
            jSONObject2.put("fallback_landing", this.re);
            jSONObject2.put("fallback_landing_ugen_url", this.mi);
            jSONObject2.put("fallback_landing_ugen_md5", this.dm);
            jSONObject.put("deep_link", jSONObject2);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public iy(JSONObject jSONObject) {
        this.mi = "";
        this.dm = "";
        if (jSONObject == null) {
            return;
        }
        ix(jSONObject.optString("deeplink_url"));
        l(jSONObject.optString("fallback_url"));
        st(jSONObject.optInt("fallback_type"));
        this.eb = jSONObject.optJSONObject("addon_params");
        this.re = jSONObject.optInt("fallback_landing");
        this.mi = jSONObject.optString("fallback_landing_ugen_url");
        this.dm = jSONObject.optString("fallback_landing_ugen_md5");
    }

    public String k() {
        return this.l;
    }

    public boolean st() {
        return this.lg;
    }

    public void st(boolean z) {
        this.lg = z;
    }

    public void st(int i) {
        this.k = i;
    }

    public void st(iy iyVar) {
        if (iyVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(iyVar.ix())) {
            ix(iyVar.ix());
        }
        if (!TextUtils.isEmpty(iyVar.k())) {
            l(iyVar.k());
        }
        if (iyVar.eb() != 0) {
            st(iyVar.eb());
        }
    }
}
