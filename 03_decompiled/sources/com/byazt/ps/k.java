package com.byazt.ps;

import android.app.Activity;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ps.ix;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.umeng.analytics.pro.f;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    public int f;
    public String g;
    public int iy;
    public String q;

    public k(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
        JSONObject optJSONObject;
        JSONObject ix = ghVar.ix();
        if (ix == null || (optJSONObject = ix.optJSONObject("coupon")) == null) {
            return;
        }
        this.iy = optJSONObject.optInt("amount");
        this.f = optJSONObject.optInt("threshold");
        this.q = optJSONObject.optString(f.p);
        this.g = optJSONObject.optString(PushConstants.REGISTER_STATUS_EXPIRE_TIME);
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(m mVar) {
        return l(mVar);
    }

    @Override // com.byazt.ps.ix
    public int mi() {
        return 6;
    }

    @Override // com.byazt.ps.ix
    public boolean re() {
        return (this.iy == 0 || this.f == 0) ? false : true;
    }

    @Override // com.byazt.ps.ix
    public String st() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("amount", this.iy);
            jSONObject.put("threshold", "满" + this.f + "元可用");
            if (TextUtils.isEmpty(this.q)) {
                if (TextUtils.isEmpty(this.g)) {
                    str = "领取当日起30分钟内有效";
                } else {
                    str = "有效期至" + this.g;
                }
            } else if (TextUtils.isEmpty(this.g)) {
                str = "有效期至" + this.q;
            } else {
                str = "有效期" + this.q + "至" + this.g;
            }
            jSONObject.put(f.p, this.q);
            jSONObject.put("expire_text", str);
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }
}
