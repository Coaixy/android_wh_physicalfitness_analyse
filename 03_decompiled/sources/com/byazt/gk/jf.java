package com.byazt.gk;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.umeng.analytics.pro.bm;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class jf extends l {
    public final Context eb;
    public final dm re;

    public jf(Context context, dm dmVar) {
        super(true, false);
        this.eb = context;
        this.re = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException, SecurityException {
        TelephonyManager telephonyManager = (TelephonyManager) this.eb.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                lg.st(jSONObject, bm.P, telephonyManager.getNetworkOperatorName());
                lg.st(jSONObject, "mcc_mnc", telephonyManager.getNetworkOperator());
                lg.st(jSONObject, "udid", this.re.zw() ? com.byazt.oeb.re.st(telephonyManager) : this.re.uh());
                return true;
            } catch (Exception e) {
                com.byazt.oeb.m.ix(e);
            }
        }
        return false;
    }
}
