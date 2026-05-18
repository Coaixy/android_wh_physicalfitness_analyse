package com.byazt.tmb;

import com.byazt.pw.BaseConstants;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.common.SocializeConstants;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    public String ax;
    public long dm;
    public String e;
    public boolean eb;
    public String ek;
    public String f;
    public String ix;
    public String iy;
    public long k;
    public String l;
    public String lg;
    public long m;
    public int mi;
    public int re;
    public int sl;
    public long st;
    public long t;
    public long v;

    public static ax st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ax axVar = new ax();
        axVar.st = jSONObject.optLong(SocializeConstants.TENCENT_UID);
        axVar.ix = jSONObject.optString("coupon_meta_id");
        axVar.l = jSONObject.optString("unique_id");
        axVar.k = jSONObject.optLong("device_id");
        axVar.eb = jSONObject.optBoolean("has_coupon");
        axVar.re = jSONObject.optInt("coupon_scene");
        axVar.mi = jSONObject.optInt("type");
        axVar.dm = jSONObject.optLong("threshold");
        axVar.lg = jSONObject.optString("scene_key");
        axVar.m = jSONObject.optLong(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID);
        axVar.v = jSONObject.optLong("amount");
        axVar.sl = jSONObject.optInt("action");
        axVar.t = jSONObject.optLong("style");
        axVar.ax = jSONObject.optString(com.umeng.analytics.pro.f.p);
        axVar.ek = jSONObject.optString(PushConstants.REGISTER_STATUS_EXPIRE_TIME);
        axVar.e = jSONObject.optString("button_text");
        axVar.iy = jSONObject.optString(BaseConstants.EVENT_LABEL_EXTRA);
        axVar.f = jSONObject.optString("toast");
        return axVar;
    }

    public int getType() {
        return this.mi;
    }

    public JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SocializeConstants.TENCENT_UID, this.st);
            jSONObject.put("coupon_meta_id", this.ix);
            jSONObject.put("unique_id", this.l);
            jSONObject.put("device_id", this.k);
            jSONObject.put("type", this.mi);
            jSONObject.put("scene_key", this.lg);
            jSONObject.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, this.m);
            jSONObject.put("value", this.v);
            jSONObject.put("threshold", this.dm);
            jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, this.iy);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    public String k() {
        return this.f;
    }

    public int l() {
        return this.re;
    }

    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SocializeConstants.TENCENT_UID, this.st);
            jSONObject.put("coupon_meta_id", this.ix);
            jSONObject.put("unique_id", this.l);
            jSONObject.put("device_id", this.k);
            jSONObject.put("has_coupon", this.eb);
            jSONObject.put("coupon_scene", this.re);
            jSONObject.put("type", this.mi);
            jSONObject.put("threshold", this.dm);
            jSONObject.put("scene_key", this.lg);
            jSONObject.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, this.m);
            jSONObject.put("amount", this.v);
            jSONObject.put("action", this.sl);
            jSONObject.put("style", this.t);
            jSONObject.put(com.umeng.analytics.pro.f.p, this.ax);
            jSONObject.put(PushConstants.REGISTER_STATUS_EXPIRE_TIME, this.ek);
            jSONObject.put("button_text", this.e);
            jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, this.iy);
            jSONObject.put("toast", this.f);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    public boolean st(boolean z) {
        boolean z2 = this.eb && this.v > 0;
        if (z) {
            if (!z2) {
                return false;
            }
            int i = this.re;
            if (i != 0 && i != 5) {
                return false;
            }
        } else if (!z2 || this.re != 5) {
            return false;
        }
        return true;
    }
}
